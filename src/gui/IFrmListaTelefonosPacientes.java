package gui;

import clases.Paciente;
import clases.Telefono;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;

/**
 * Clase que representa un formulario interno para mostrar una lista paginada de teléfonos de un paciente.
 */
public class IFrmListaTelefonosPacientes  extends JInternalFrame{
    private Paciente paciente; 
    
    private JPanel contentPane;
    private JTable tbTabla;
    private JScrollPane spTabla;
    private JPanel pnlBotones;
    private JButton btnPrimeraPagina;
    private JButton btnAnterior;
    private JButton btnSiguiente;
    private JButton btnUltimaPagina;
    private DefaultTableModel modelTabla;
    
    private int currentPage = 1;
    private final int pageSize = 15; // Número de filas por página
    
    /**
     * Constructor de la clase IFrmListaTelefonosPacientes que crea el formulario de la lista de teléfonos de un paciente.
     * @param paciente El objeto Paciente del cual se mostrarán los teléfonos.
     */
    public IFrmListaTelefonosPacientes(Paciente paciente) {
        
        super("Lista de Telefonos", true, true, true, true);
        this.paciente = paciente;
        initComponents();
        updateTable();
    }

    /**
     * Inicializa los componentes del formulario de lista de teléfonos.
     */
    private void initComponents() {
        setSize(500, 550);
        setLocation(40, 40);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        try {
        setMaximum(true);
        } catch (java.beans.PropertyVetoException e) { 
        }
        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);

        String[] columnas = { "Codigo", "Telefono", "Operadora" };
        
        modelTabla = new DefaultTableModel(columnas, 0); // Crear modelo de tabla sin datos iniciales
        tbTabla = new JTable(modelTabla);

        // Ajustar el ancho de las columnas para Nombre y Apellidos
        TableColumn columnaNombreCompleto = tbTabla.getColumnModel().getColumn(0);
        columnaNombreCompleto.setPreferredWidth(150);

        spTabla = new JScrollPane(tbTabla);
        contentPane.add(spTabla, BorderLayout.CENTER);

        btnPrimeraPagina = new JButton("<<");
        btnAnterior = new JButton("<");
        btnSiguiente = new JButton(">");
        btnUltimaPagina = new JButton(">>");

        pnlBotones = new JPanel();
        pnlBotones.add(btnPrimeraPagina);
        pnlBotones.add(btnAnterior);
        pnlBotones.add(btnSiguiente);
        pnlBotones.add(btnUltimaPagina);

        contentPane.add(pnlBotones, BorderLayout.SOUTH);

        
        // Agregar eventos de acción a los botones de navegación
        btnPrimeraPagina.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentPage = 1;
                updateTable();
            }
        });

        btnAnterior.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentPage > 1) {
                    currentPage--;
                    updateTable();
                }
            }
        });

        btnSiguiente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Telefono> listaTelefonos = paciente.getLstTelefonos();
                int maxPage = (int) Math.ceil((double) listaTelefonos.size() / pageSize);
                if (currentPage < maxPage) {
                    currentPage++;
                    updateTable();
                }
            }
        });

        btnUltimaPagina.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Telefono> listaTelefonos = paciente.getLstTelefonos();
                currentPage = (int) Math.ceil((double) listaTelefonos.size() / pageSize);
                updateTable();
            }
        });
    }

    /**
     * Actualiza la tabla de teléfonos con los datos de la página actual.
     */
    private void updateTable() {
        List<Telefono> listaTelefonos = paciente.getLstTelefonos();

        DefaultTableModel model = (DefaultTableModel) tbTabla.getModel();
        model.setRowCount(0); // Limpiar el contenido actual de la tabla

        int startIndex = (currentPage - 1) * pageSize;
        int endIndex = Math.min(startIndex + pageSize, listaTelefonos.size());

        for (int i = startIndex; i < endIndex; i++) {
            Telefono telefono = listaTelefonos.get(i);
            String numero = telefono.getNumero();
            
            String operadora = telefono.getOperadora().name();
            String codigo = String.format("%03d", i + 1);
            
            
            model.addRow(new Object[] { codigo, numero, operadora });
        }

        // Habilitar o deshabilitar botones de navegación según corresponda
        btnPrimeraPagina.setEnabled(currentPage > 1);
        btnAnterior.setEnabled(currentPage > 1);
        btnSiguiente.setEnabled(endIndex < listaTelefonos.size());
        btnUltimaPagina.setEnabled(endIndex < listaTelefonos.size());
    }
}
