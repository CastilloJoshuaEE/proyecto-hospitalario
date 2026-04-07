package gui;
import clases.Operadora;
import javax.swing.JInternalFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import javax.swing.JComboBox;
import javax.swing.JButton; 
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
/**
 * Clase base para los formularios de registro de personas.
 * Proporciona una interfaz común para la captura de datos personales y dirección.
 */
public class IFrmPersona extends JInternalFrame{
    private JPanel contentPane;
    private JPanel pnlBotones;
    protected JPanel pnlDatos;
    private JLabel lblV1;
    private JLabel lblNombre;
    private JLabel lblApellido;
    private JLabel lblCedula;
    private JLabel lblV2;
    private JLabel lblNumeroTelefonoPrincipal;
    private JLabel lblOperadoraPrincipal;
    private JLabel lblV3;
    private JLabel lblCiudad;
    private JLabel lblCalle;
    private JLabel lblNumeroDirecion;
    private JLabel lblCiudadS;
    private JLabel lblCalleS;
    private JLabel lblNumeroDirecionS;
    private JLabel lblV4;
    protected JTextField txtNombre;
    protected JTextField txtApellido;
    protected JTextField txtCedula;
    protected JTextField txtNumeroTelefono;
    protected JTextField txtCiudad;
    protected JTextField txtCalle;
    protected JTextField txtNumeroDirecion;
    protected JTextField txtCiudadS;
    protected JTextField txtCalleS;
    protected JTextField txtNumeroDirecionS;
    protected JComboBox<Operadora> cbOperadoras;
    protected JButton btnGuardar;
    protected JButton btnCancelar;
    
    /**
     * Constructor de la clase IFrmPersona que crea un formulario base para el registro de personas.
     */
    public IFrmPersona(){
        super("Mantenimiento Personas");
        
        initComponets();
    }
    
    /**
     * Inicializa los componentes del formulario base.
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
            e.printStackTrace();
        }
        pnlDatos = new JPanel(new GridLayout(17,2));
        pnlBotones = new JPanel();
        contentPane.add(pnlDatos);
        contentPane.add(pnlBotones,BorderLayout.SOUTH);
        lblV1 = new JLabel("   ") ;
        lblV2 = new JLabel("   ") ;
        lblV3 = new JLabel("   ") ;
        lblV4 = new JLabel("   ") ;
        //Datos
        pnlDatos.add(labelCentrado("Datos"));
        pnlDatos.add(lblV1);
        lblNombre = new JLabel("Nombre") ;
        txtNombre = new JTextField() ;
        pnlDatos.add(lblNombre);
        pnlDatos.add(txtNombre);
        lblApellido = new JLabel("Apellidos") ;
        txtApellido = new JTextField() ;
        pnlDatos.add(lblApellido);
        pnlDatos.add(txtApellido);
        lblCedula = new JLabel("Cedula") ;
        txtCedula = new JTextField() ;
        pnlDatos.add(lblCedula);
        pnlDatos.add(txtCedula);
        //Telefono
        //lblTelefono = new JLabel("Telefono") ;
        pnlDatos.add(labelCentrado("Teléfono"));
        pnlDatos.add(lblV2); 
        lblNumeroTelefonoPrincipal = new JLabel("Numero de Telefono Principal") ;
        txtNumeroTelefono = new JTextField() ;
        pnlDatos.add(lblNumeroTelefonoPrincipal);
        pnlDatos.add(txtNumeroTelefono);
        lblOperadoraPrincipal = new JLabel("Operadora") ;
        Operadora[] operadorasExcluyendoNinguno = Arrays.copyOfRange(Operadora.values(), 1, Operadora.values().length);
        cbOperadoras = new JComboBox<>(operadorasExcluyendoNinguno);
        pnlDatos.add(lblOperadoraPrincipal);
        pnlDatos.add(cbOperadoras);
        //Dierrecion
        //lblDireccion = new JLabel("Direccion");
        pnlDatos.add(labelCentrado("Direcion Principal"));
        pnlDatos.add(lblV3); 
        lblCiudad = new JLabel("Ciudad") ;
        txtCiudad = new JTextField() ;
        pnlDatos.add(lblCiudad);
        pnlDatos.add(txtCiudad);
        lblCalle = new JLabel("Calle") ;
        txtCalle = new JTextField();
        pnlDatos.add(lblCalle);
        pnlDatos.add(txtCalle);
        lblNumeroDirecion = new JLabel("Numero") ;
        txtNumeroDirecion = new JTextField() ;
        pnlDatos.add(lblNumeroDirecion);
        pnlDatos.add(txtNumeroDirecion);
        pnlDatos.add(labelCentrado("Direcion Secundaria"));
        pnlDatos.add(lblV4);
        lblCiudadS = new JLabel("Ciudad") ;
        txtCiudadS = new JTextField() ;
        pnlDatos.add(lblCiudadS);
        pnlDatos.add(txtCiudadS);
        lblCalleS = new JLabel("Calle") ;
        txtCalleS = new JTextField();
        pnlDatos.add(lblCalleS);
        pnlDatos.add(txtCalleS);
        lblNumeroDirecionS = new JLabel("Numero") ;
        txtNumeroDirecionS = new JTextField() ;
        pnlDatos.add(lblNumeroDirecionS);
        pnlDatos.add(txtNumeroDirecionS);
        
        btnGuardar = new JButton ("Guardar");
        btnCancelar = new JButton ("Cacelar");
        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnCancelar  );
        
        
        btnCancelar.addActionListener((ActionEvent e) -> {
            dispose(); 
        });
        
    }
    
    /**
     * Crea una etiqueta centrada utilizada en el formulario.
     * @param text El texto de la etiqueta.
     * @return Una JLabel centrada con el texto especificado.
     */
    protected JLabel labelCentrado(String text) {
    JLabel label = new JLabel(text);
    label.setHorizontalAlignment(JLabel.CENTER);
    return label;
    }
    
    /**
     * Valida si un número tiene exactamente 10 dígitos.
     * @param Numero El número a validar.
     * @return true si el número tiene 10 dígitos, false en caso contrario.
     */
    protected static boolean validar10Digitos(String Numero) {
        if (Numero.length() != 10) {
            return false;
        }

        for (char c : Numero.toCharArray()) {
            if (!Character.isDigit(c)) {
                JOptionPane.showMessageDialog(null,
                        "Número de cédula inválido. La cédula debe contener solo números.","Error de Validación",  JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }
        return true;
    }
    
}
