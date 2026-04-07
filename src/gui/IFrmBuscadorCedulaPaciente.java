package gui;
import Recursos.ListasObjetos;
import clases.Paciente;
import java.awt.event.ActionEvent;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JOptionPane; // Importa la clase JOptionPane

/**
 * Clase para el buscador de pacientes por cédula.
 */
public class IFrmBuscadorCedulaPaciente extends JInternalFrame {
    private ListasObjetos gestor = new ListasObjetos();
    private IFrmEditarPaciente IFrmEP;
    private FrmSistema frm;
    private IFrmListaTelefonosPacientes lstTelefonosP;
    private IFrmeTelefonoPaciente IFrmATP;
    private int opcion;

    private JPanel contentPane;
    private JLabel lblCedula;
    private JTextField txtCedula;
    private JButton btnBuscar;
    
    /**
     * Constructor que inicializa la interfaz para buscar pacientes por cédula.
     * @param gestor El gestor de listas de objetos.
     * @param frm La instancia de FrmSistema.
     * @param opcion La opción seleccionada (1 para editar, 2 para ver la lista de teléfonos, 3 para agregar un teléfono).
     */ 
    public IFrmBuscadorCedulaPaciente(ListasObjetos gestor, FrmSistema frm, int opcion) {
        super("Buscador por Cedula de Paciente");
        this.gestor = gestor;
        this.frm = frm;
        this.opcion = opcion;
        initComponets(frm, opcion);
    }

    /**
     * Inicializa los componentes de la interfaz de búsqueda por cédula de paciente.
     * @param frm La instancia de FrmSistema.
     * @param opcion La opción seleccionada (1 para editar, 2 para ver la lista de teléfonos, 3 para agregar un teléfono).
     */   
    private void initComponets(FrmSistema frm, int opcion) {
        this.frm = frm;
        this.opcion = opcion;
        setSize(350, 100);
        setLocation(80, 40);
        contentPane = new JPanel();
        setContentPane(contentPane);
        setClosable(true);
        setIconifiable(true);
        setMaximizable(true);
        setResizable(true);
        lblCedula = new JLabel("Cedula");
        txtCedula = new JTextField(7);
        btnBuscar = new JButton("Buscar");
        contentPane.add(lblCedula);
        contentPane.add(txtCedula);
        contentPane.add(btnBuscar);

        btnBuscar.addActionListener((ActionEvent e) -> {
            String cedula = txtCedula.getText();
            Paciente paciente = gestor.obtenerPacientePorCedula(cedula);
            
            switch (opcion) {
                case 1:
                    if (paciente != null) {
                        int option = JOptionPane.showConfirmDialog(
                        this,
                        "Cédula encontrada. ¿Desea editar el paciente?",
                        "Confirmación",
                        JOptionPane.YES_NO_OPTION);
                        
                    if (option == JOptionPane.YES_OPTION) {
                        IFrmEP = new IFrmEditarPaciente(paciente);
                        frm.getDesktop().add(IFrmEP);
                        IFrmEP.setVisible(true);
                    }
                    } else {
                        JOptionPane.showMessageDialog(
                        this,
                        "Cédula no encontrada.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                    case 2:
                    if (paciente != null) {
                        int option = JOptionPane.showConfirmDialog(
                            this,
                            "Cédula encontrada. ¿Desea editar el Medico?",
                            "Confirmación",
                            JOptionPane.YES_NO_OPTION);

                    if (option == JOptionPane.YES_OPTION) {
                        lstTelefonosP = new IFrmListaTelefonosPacientes(paciente);
                        frm.getDesktop().add(lstTelefonosP);
                        lstTelefonosP.setVisible(true);
                    }
                    } else {
                        JOptionPane.showMessageDialog(
                            this,
                            "Cédula no encontrada.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    }

                    break;
                    case 3:
                    if (paciente != null) {
                        int option = JOptionPane.showConfirmDialog(
                            this,
                            "Cédula encontrada. ¿Desea agregar un telefono al Medico?",
                            "Confirmación",
                            JOptionPane.YES_NO_OPTION);

                    if (option == JOptionPane.YES_OPTION) {
                        IFrmATP = new IFrmeTelefonoPaciente(paciente);
                        frm.getDesktop().add(IFrmATP);
                        IFrmATP.setVisible(true);
                    }
                    } else {
                        JOptionPane.showMessageDialog(
                            this,
                            "Cédula no encontrada.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    }
                break;
            }
        });
    } 
} 

