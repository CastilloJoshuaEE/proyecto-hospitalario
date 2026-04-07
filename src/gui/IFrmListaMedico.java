package gui;
import Recursos.ListasObjetos;
import clases.Direccion;
import clases.Medico;
import clases.Telefono;
import java.awt.BorderLayout;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

/**
 * Clase que representa un formulario interno para mostrar una lista paginada de médicos.
 */
public class IFrmListaMedico extends JInternalFrame {
    private ListasObjetos gestor; 
    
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
     * Constructor de la clase IFrmListaMedico que crea el formulario de la lista de médicos.
     * @param gestor El objeto ListasObjetos que contiene los datos y operaciones relacionadas con los médicos.
     */
    public IFrmListaMedico(ListasObjetos gestor) {
        
        super("Lista de Medicos", true, true, true, true);
        this.gestor = gestor;
        initComponents();
        updateTable();
    }

    /**
     * Inicializa los componentes del formulario de lista de médicos.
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

        String[] columnas = { "Nombre Completo", "Cedula", "Telefono", "D. Principal", "D. Secundario", "Carnet", "Especialidad" };
        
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
                List<Medico> listaMedico = gestor.getLstMedico();
                int maxPage = (int) Math.ceil((double) listaMedico.size() / pageSize);
                if (currentPage < maxPage) {
                    currentPage++;
                    updateTable();
                }
            }
        });

        btnUltimaPagina.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Medico> listaMedico = gestor.getLstMedico();
                currentPage = (int) Math.ceil((double) listaMedico.size() / pageSize);
                updateTable();
            }
        });
    }

    /**
     * Actualiza la tabla de médicos con los datos de la página actual.
     */
    private void updateTable() {
        List<Medico> listaMedico = gestor.getLstMedico();

        DefaultTableModel model = (DefaultTableModel) tbTabla.getModel();
        model.setRowCount(0); // Limpiar el contenido actual de la tabla

        int startIndex = (currentPage - 1) * pageSize;
        int endIndex = Math.min(startIndex + pageSize, listaMedico.size());

        for (int i = startIndex; i < endIndex; i++) {
            Medico medico = listaMedico.get(i);
            String nombreCompleto = medico.getNombreCompleto();
            String cedula = medico.getCedula();
            String telefono = medico.getTelefono(0).getNumero();
            String direccionPrincipal = medico.getLstDirecciones().get(0).getDireccionCompleta();
            String carnet = medico.getCarnet();
            String especialidad = medico.getEspecialidad().name();
            String direcionSecundaria = "";
            Direccion direcionSecundariaObj = medico.getLstDirecciones().get(1);
                if (direcionSecundariaObj != null) {
                direcionSecundaria = direcionSecundariaObj.getDireccionCompleta();
            }
            
            model.addRow(new Object[] { nombreCompleto, cedula, telefono ,direccionPrincipal, direcionSecundaria, carnet, especialidad });
        }

        // Habilitar o deshabilitar botones de navegación según corresponda
        btnPrimeraPagina.setEnabled(currentPage > 1);
        btnAnterior.setEnabled(currentPage > 1);
        btnSiguiente.setEnabled(endIndex < listaMedico.size());
        btnUltimaPagina.setEnabled(endIndex < listaMedico.size());
    }

}

