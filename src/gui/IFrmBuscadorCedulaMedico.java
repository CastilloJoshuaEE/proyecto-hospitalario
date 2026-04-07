package gui;
import Recursos.ListasObjetos;
import clases.Medico;
import java.awt.event.ActionEvent;
import javax.swing.JButton; 
import javax.swing.JTextField;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * Clase que define una interfaz para buscar médicos por su número de cédula.
 */
public class IFrmBuscadorCedulaMedico extends JInternalFrame{
    private ListasObjetos gestor = new ListasObjetos();
    private IFrmEditarMedico IFrmEM;
    private FrmSistema frm;
    private IFrmListaTelefonosMedicos lstTelefonosM;
    private IFrmeTelefonoMedico IFrmATM;
    private int opcion;
    
    private JPanel contentPane;
    private JLabel lblCedula;
    private JTextField txtCedula;
    private JButton btnBuscar;
    
    /**
     * Constructor que inicializa la interfaz para buscar médicos por cédula.
     * @param gestor El gestor de listas de objetos.
     * @param frm La instancia de FrmSistema.
     * @param opcion La opción seleccionada (1 para editar, 2 para ver la lista de teléfonos, 3 para agregar un teléfono).
     */ 
    public IFrmBuscadorCedulaMedico(ListasObjetos gestor,FrmSistema frm ,int opcion){
        super("Buscador por Cedula de Medico");
        this.gestor = gestor; 
        this.frm = frm;
        this.opcion = opcion;
        initComponets(frm, opcion);
    }
    
    /**
     * Inicializa los componentes de la interfaz de búsqueda por cédula de médico.
     * @param frm La instancia de FrmSistema.
     * @param opcion La opción seleccionada (1 para editar, 2 para ver la lista de teléfonos, 3 para agregar un teléfono).
     */    
    private void initComponets(FrmSistema frm ,int opcion){
        this.frm = frm;
        this.opcion = opcion;
        setSize(350,100);
        setLocation(80,40);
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
            Medico medico = gestor.obtenerMedicoPorCedula(cedula);
 
            switch (opcion) {
                case 1:
                    if (medico != null) {
                        int option = JOptionPane.showConfirmDialog(
                        this,
                        "Cédula encontrada. ¿Desea editar el Medico?",
                        "Confirmación",
                        JOptionPane.YES_NO_OPTION);

                    if (option == JOptionPane.YES_OPTION) {
                        IFrmEM = new IFrmEditarMedico(medico);
                        frm.getDesktop().add(IFrmEM);
                        IFrmEM.setVisible(true);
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
                    if (medico != null) {
                        int option = JOptionPane.showConfirmDialog(
                            this,
                            "Cédula encontrada. ¿Desea ver la lista de Medico?",
                            "Confirmación",
                            JOptionPane.YES_NO_OPTION);

                    if (option == JOptionPane.YES_OPTION) {
                        lstTelefonosM = new IFrmListaTelefonosMedicos(medico);
                        frm.getDesktop().add(lstTelefonosM);
                        lstTelefonosM.setVisible(true);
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
                    if (medico != null) {
                        int option = JOptionPane.showConfirmDialog(
                            this,
                            "Cédula encontrada. ¿Desea agregar un telefono al Medico?",
                            "Confirmación",
                            JOptionPane.YES_NO_OPTION);

                    if (option == JOptionPane.YES_OPTION) {
                        IFrmATM = new IFrmeTelefonoMedico(medico);
                        frm.getDesktop().add(IFrmATM);
                        IFrmATM.setVisible(true);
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
