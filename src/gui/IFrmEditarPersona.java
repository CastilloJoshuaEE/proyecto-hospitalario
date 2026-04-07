package gui;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Clase que extiende JInternalFrame para permitir la edición de información de una persona genérica.
 */
public class IFrmEditarPersona extends JInternalFrame{
    private JPanel contentPane;
    private JPanel pnlBotones;
    protected JPanel pnlDatos;
    private JLabel lblV1;
    private JLabel lblNombre;
    private JLabel lblApellido;
    private JLabel lblCedula;
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtCedula;
    
    private JButton btnGuardar;
    private JButton btnCancelar;
    
    /**
     * Constructor de la clase IFrmEditarPersona que crea el formulario de edición.
     */
    public IFrmEditarPersona(){
        super("Mantenimiento Personas");
        
        initComponets();
    }
    
    /**
     * Inicializa los componentes del formulario de edición de persona.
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
        pnlDatos = new JPanel(new GridLayout(12,2));
        pnlBotones = new JPanel();
        contentPane.add(pnlDatos);
        contentPane.add(pnlBotones,BorderLayout.SOUTH);
        lblV1 = new JLabel("   ") ;
        
        //Datos
        pnlDatos.add(createCenteredLabel("Datos"));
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
        

        btnGuardar = new JButton ("Guardar");
        btnCancelar = new JButton ("Cacelar");
        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnCancelar  );
        
    }
    
    /**
     * Crea una etiqueta centrada con el texto especificado.
     * @param text El texto de la etiqueta.
     * @return La etiqueta creada con alineación centrada.
     */
    private JLabel createCenteredLabel(String text) {
    JLabel label = new JLabel(text);
    label.setHorizontalAlignment(JLabel.CENTER);
    return label;
}
}
