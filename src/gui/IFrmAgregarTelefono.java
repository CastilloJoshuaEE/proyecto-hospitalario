
package gui;

import clases.Operadora;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Clase que define una interfaz para agregar un teléfono a un paciente o médico.
 */
public class IFrmAgregarTelefono extends JInternalFrame{
    private JPanel contentPane;
    private JPanel pnlBotones;
    private JLabel lblV1;
    protected JPanel pnlDatos;
    private JLabel lblNumero;
    private JLabel lblOperadora;
    protected JTextField txtNumeroTelefono;
    protected JComboBox<Operadora> cbOperadoras;
    protected JButton btnGuardar;
    protected JButton btnCancelar;
    
    /**
     * Constructor que inicializa la interfaz para agregar un teléfono.
     */
    public IFrmAgregarTelefono(){
        super("Declaracion de Telefono");
        
        initComponets();
    }
    private void initComponets(){
        setSize(480,160);
        setLocation(80,40);
        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        
        
        pnlDatos = new JPanel(new GridLayout(3,2));
        pnlBotones = new JPanel();
        contentPane.add(pnlDatos);
        contentPane.add(pnlBotones,BorderLayout.SOUTH);
        lblV1 = new JLabel("   ") ;
        pnlDatos.add(labelCentrado("Teléfono"));
        pnlDatos.add(lblV1);
        lblNumero = new JLabel("Numero de Telefono Principal") ;
        txtNumeroTelefono = new JTextField() ;
        pnlDatos.add(lblNumero);
        pnlDatos.add(txtNumeroTelefono);
        lblOperadora = new JLabel("Operadora") ;
        Operadora[] operadorasExcluyendoNinguno = Arrays.copyOfRange(Operadora.values(), 1, Operadora.values().length);
        cbOperadoras = new JComboBox<>(operadorasExcluyendoNinguno);
        pnlDatos.add(lblOperadora);
        pnlDatos.add(cbOperadoras);
        
        btnGuardar = new JButton ("Guardar");
        btnCancelar = new JButton ("Cacelar");
        pnlBotones.add(btnGuardar);
        pnlBotones.add(btnCancelar  );
        btnCancelar.addActionListener((ActionEvent e) -> {
            dispose(); 
        });
    }
    
    /**
     * Crea un JLabel centrado horizontalmente.
     * @param text El texto del JLabel.
     * @return JLabel centrado.
     */
    protected JLabel labelCentrado(String text) {
    JLabel label = new JLabel(text);
    label.setHorizontalAlignment(JLabel.CENTER);
    return label;
    }
    
    /**
     * Valida si un número tiene 10 dígitos y solo contiene números.
     * @param Numero El número a validar.
     * @return true si el número es válido, false en caso contrario.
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
