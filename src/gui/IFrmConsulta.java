package gui;
import Recursos.ListasObjetos;
import clases.Consulta;
import clases.Medico;
import clases.Paciente;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalTime;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase que representa el formulario para agregar una nueva consulta.
 * Extiende JInternalFrame para ser utilizado como una ventana interna en un JDesktopPane.
 */
public class IFrmConsulta extends JInternalFrame{
    private ListasObjetos gestor; 

    private JPanel contentPane;
    private JPanel pnlBotones;
    private JPanel pnlDatos;
    private JPanel pnlTextos;
    private JLabel lblV1;
    private JLabel lblV2;
    private JLabel lblV3;
    private JLabel lblDia;
    private JLabel lblMes;
    private JLabel lblAnio;
    private JLabel lblHoras;
    private JLabel lblMinutos;
    private JLabel lblCedulaPaciente;
    private JLabel lblCedulaMedico;
    private JLabel lblConsultorio;
    protected JTextField txtDia;
    protected JTextField txtMes;
    protected JTextField txtAnio;
    protected JTextField txtHoras;
    protected JTextField txtMinutos;
    protected JTextField txtCedulaPaciente;
    protected JTextField txtCedulaMedico;
    protected JTextField txtConsultorio;
    
    protected JTextArea txtDiagnostico;
    protected JTextArea txtReceta;
    
    protected JButton btnGuardar;
    protected JButton btnCancelar;
    
    /**
     * Constructor para crear una instancia de IFrmConsulta.
     * @param gestor El objeto ListasObjetos que contiene las listas de datos.
     */
    public IFrmConsulta(ListasObjetos gestor){
        super("Declaracion de consulta");
        this.gestor = gestor;
        initComponets();
    }
    
    /**
     * Inicializa los componentes del formulario de consulta.
     */
    private void initComponets(){

        setSize(480,360);
        setLocation(40,40);
        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        try {
        setMaximum(true);
        } catch (java.beans.PropertyVetoException e) {
            // Manejar la excepción si es necesario
            
        }
   
        pnlDatos = new JPanel(new GridLayout(12,2));
        
             // Agrega este código en el método initComponets()
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"); // Formato de fecha y hora

        LocalDateTime fechaCreacion = LocalDateTime.now(); // Obtener la fecha y hora de creación actual

        JLabel lblFechaCreacion = new JLabel("\n Fecha y Hora de Creación:    \n" + fechaCreacion.format(formatter));
        pnlDatos.add(lblFechaCreacion);

        pnlBotones = new JPanel();
        pnlTextos = new JPanel(new GridLayout(4,1));
        contentPane.add(pnlTextos);
        contentPane.add(pnlDatos,BorderLayout.NORTH);
        contentPane.add(pnlBotones,BorderLayout.SOUTH);
        lblV1 = new JLabel("   ") ;
        lblV2 = new JLabel("   ") ;
        lblV3 = new JLabel("   ") ;
        //Fecha
        pnlDatos.add(labelCentrado(""));
        pnlDatos.add(labelCentrado("Fecha")); 
        pnlDatos.add(lblV1);
        lblDia = new JLabel("Dia") ;
        txtDia = new JTextField() ;
        pnlDatos.add(lblDia);
        pnlDatos.add(txtDia);
        lblMes = new JLabel("Mes") ;
        txtMes = new JTextField() ;
        pnlDatos.add(lblMes);
        pnlDatos.add(txtMes);
        lblAnio = new JLabel("Año") ;
        txtAnio = new JTextField() ;
        pnlDatos.add(lblAnio);
        pnlDatos.add(txtAnio);
        //Hora
        pnlDatos.add(labelCentrado("Hora"));
        pnlDatos.add(lblV2); 
        lblHoras = new JLabel("Horas") ;
        txtHoras = new JTextField() ;
        pnlDatos.add(lblHoras);
        pnlDatos.add(txtHoras);
        lblMinutos = new JLabel("Minutos") ;
        txtMinutos = new JTextField() ;
        pnlDatos.add(lblMinutos);
        pnlDatos.add(txtMinutos);
        //elementos
        pnlDatos.add(labelCentrado("Personas"));
        pnlDatos.add(lblV3); 
        lblCedulaPaciente = new JLabel("Cedula Paciente") ;
        txtCedulaPaciente = new JTextField() ;
        pnlDatos.add(lblCedulaPaciente);
        pnlDatos.add(txtCedulaPaciente);
        lblCedulaMedico = new JLabel("Cedula Medico") ;
        txtCedulaMedico = new JTextField() ;
        pnlDatos.add(lblCedulaMedico);
        pnlDatos.add(txtCedulaMedico);
        lblConsultorio = new JLabel("Consultorio") ;
        txtConsultorio = new JTextField() ;
        pnlDatos.add(lblConsultorio);
        pnlDatos.add(txtConsultorio);
        //Textos
        pnlTextos.add(labelCentrado("Diagnostico"));
        txtDiagnostico = new JTextArea() ;
        txtDiagnostico.setEditable(true);
        txtDiagnostico.setLineWrap(true);  // Activa el ajuste automático de línea
        txtDiagnostico.setWrapStyleWord(true); 
        JScrollPane scrollDiagnostico = new JScrollPane(txtDiagnostico);
        pnlTextos.add(scrollDiagnostico);
        pnlTextos.add(labelCentrado("Receta"));
        txtReceta = new JTextArea() ;
        txtReceta.setEditable(true);
        txtReceta.setLineWrap(true);
        txtReceta.setWrapStyleWord(true);
        JScrollPane scrollReceta = new JScrollPane(txtReceta);
        pnlTextos.add(scrollReceta);
        //Botones
        btnGuardar = new JButton ("Guardar");
        btnCancelar = new JButton ("Cancelar");
        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnCancelar  );
        
        
        btnCancelar.addActionListener((ActionEvent e) -> {
            dispose(); 
        });
        
        btnGuardar.addActionListener((ActionEvent e) -> {
           guardarConsulta();
            dispose();
        }); 
    }
    
    /**
     * Crea una etiqueta centrada con el texto especificado.
     * @param text El texto para la etiqueta centrada.
     * @return La etiqueta JLabel centrada.
     */
    protected JLabel labelCentrado(String text) {
    JLabel label = new JLabel(text);
    label.setHorizontalAlignment(JLabel.CENTER);
    return label;
    }
    
    /**
     * Valida si una cadena de caracteres representa una cédula válida (10 dígitos numéricos).
     * @param cedula La cadena a validar.
     * @return `true` si la cadena es una cédula válida, de lo contrario `false`.
     */
    protected static boolean validarCedula(String cedula) {
        if (cedula.length() != 10) {
            return false;
        }

        for (char c : cedula.toCharArray()) {
            if (!Character.isDigit(c)) {
                JOptionPane.showMessageDialog(null,
                        "Número de cédula inválido. La cédula debe contener solo números.","Error de Validación",  JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }
        return true;
    }
    
    /**
     * Guarda una nueva consulta en las listas de objetos.
     */
    private void guardarConsulta() {
        try {
            
            
            String dia = txtDia.getText();
            String mes = txtMes.getText();
            String anio = txtAnio.getText();
            String horas = txtHoras.getText();
            String minutos = txtMinutos.getText();

            // Verificar que los campos obligatorios no estén vacíos
            if (dia.isEmpty() || mes.isEmpty() || anio.isEmpty() ||
                horas.isEmpty() || minutos.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos obligatorios.");
                return;
            }

            int diaNum = Integer.parseInt(dia);
            int mesNum = Integer.parseInt(mes);
            int anioNum = Integer.parseInt(anio);
            int horasNum = Integer.parseInt(horas);
            int minutosNum = Integer.parseInt(minutos);

            // Verificar valores válidos para día, mes, año, horas y minutos
          

            LocalDate fecha = LocalDate.of(anioNum, mesNum, diaNum);
            LocalTime hora = LocalTime.of(horasNum, minutosNum, 0);

            // Resto del código después de la conversión
            String diagnostico = txtDiagnostico.getText();
            String receta = txtReceta.getText();
            String consultorio = txtConsultorio.getText();
            String cedulaMedico = txtCedulaMedico.getText();
            String cedulaPaciente = txtCedulaPaciente.getText();

            // Verificar que las cédulas tengan un formato válido
            if (!validarCedula(cedulaMedico) || !validarCedula(cedulaPaciente)) {
                return;
            }

            // Resto del código para obtener Medico y Paciente
            //Medico medico = listaMedicos.obtenerMedicoPorCedula(cedulaMedico);
            
            Medico medico = gestor.obtenerMedicoPorCedula(cedulaMedico);
            Paciente paciente = gestor.obtenerPacientePorCedula(cedulaPaciente);

            if (medico == null) {
                JOptionPane.showMessageDialog(this, "No se encontró el médico con la cédula proporcionada.");
                return;
            }

            if (paciente == null) {
                JOptionPane.showMessageDialog(this, "No se encontró el paciente con la cédula proporcionada.");
                return;
            }

            // Crear un nuevo objeto Consulta
            Consulta consulta = new Consulta(paciente, medico, fecha, hora, diagnostico, receta, consultorio);
            JOptionPane.showMessageDialog(this, "Consulta guardada exitosamente.");
            gestor.agregarConsulta(consulta);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos para fecha y hora.");
        } catch (DateTimeException e) {
            JOptionPane.showMessageDialog(this, "Fecha u hora inválida. Por favor ingrese valores válidos.");
        }
    }
 
}


