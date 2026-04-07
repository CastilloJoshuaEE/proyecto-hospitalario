package gui;
import Recursos.ListasObjetos;
import clases.Direccion;
import clases.Especialidades;
import clases.Medico;
import clases.Operadora;
import clases.Telefono;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


/**
 * Clase que representa el formulario de registro de médicos.
 * Esta clase extiende IFrmPersona para reutilizar la funcionalidad básica de la interfaz de formulario.
 */
public class IFrmMedico extends IFrmPersona {
    
    private ListasObjetos gestor = new ListasObjetos();  
   
    private JLabel lblEspecialidades;
    private JLabel lblV1;
    private JComboBox<Especialidades> cbEspecialidades;
    
    /**
     * Constructor de la clase IFrmMedico que crea el formulario de registro de médicos.
     * @param gestor El objeto ListasObjetos que gestiona las listas de objetos.
     */
    public IFrmMedico(ListasObjetos gestor) {
        super();
        this.gestor = gestor; // Asignar el listener
        setTitle("Declaracion Médicos");
        initMedicoComponents();
    }
    
    /**
     * Inicializa los componentes específicos del formulario de registro de médicos.
     */
    private void initMedicoComponents() {
        // Agrega un JLabel y un JTextField al panel pnlDatos
        lblEspecialidades = new JLabel("Especialidad");
        cbEspecialidades = new JComboBox<>(Especialidades.values());
        lblV1 = new JLabel("  ");
        pnlDatos.add(labelCentrado("Medico"));
        pnlDatos.add(lblV1);
        pnlDatos.add(lblEspecialidades);
        pnlDatos.add(cbEspecialidades);
      
        btnGuardar.addActionListener((ActionEvent e) -> {
            if (txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty() || txtNumeroTelefono.getText().isEmpty() 
                    || txtCiudad.getText().isEmpty() || txtCalle.getText().isEmpty()|| txtNumeroDirecion.getText().isEmpty()) {
                JOptionPane.showMessageDialog(IFrmMedico.this,
                    "Por favor, llene todos los campos antes de guardar el paciente.",
                    "Campos Vacíos",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!validar10Digitos(txtNumeroTelefono.getText())) {
                    JOptionPane.showMessageDialog(IFrmMedico.this,
                            "Número de celular inválido. El numero celular debe tener 10 digitos.",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            if (!validar10Digitos(txtCedula.getText())) {
                    JOptionPane.showMessageDialog(IFrmMedico.this,
                            "Número de cédula inválido. La cédula debe tener 10 números.",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String cedula = txtCedula.getText();
                // Verificar si la cédula ya está registrada en médicos
                boolean cedulaExistente = false;
                for (Medico medicopv : gestor.getLstMedico()) {
                    if (medicopv.getCedula().equals(cedula)) {
                        cedulaExistente = true;
                        break;
                    }
                }
                if (cedulaExistente) {
                    JOptionPane.showMessageDialog(IFrmMedico.this, "Ya existe un medico con la misma cédula.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Salir para evitar el resto del proceso si la cédula ya existe
                }
            guardarMedico();
            dispose(); 
            
        });
        
    }
    
    /**
     * Método privado para realizar el proceso de guardar un médico en las listas de objetos.
     */
    private void guardarMedico() {
        // Obtener los datos del formulario
        List<Telefono> lstTelefono = new ArrayList<>();
        Operadora operadora = (Operadora) cbOperadoras.getSelectedItem();
        String numeroTP =  txtNumeroTelefono.getText();
        Telefono telefono = new Telefono(numeroTP,operadora);
        lstTelefono.add(telefono);       
 
        
        String nombre = txtNombre.getText();
        String apellidos = txtApellido.getText();
        String cedula = txtCedula.getText();
        Especialidades especialidad = (Especialidades) cbEspecialidades.getSelectedItem();
        
        
        List<Direccion> lstDirecion = new ArrayList<>() ;
        String ciudad = txtCiudad.getText();
        String callle = txtCalle.getText();
        String numeroD =  txtNumeroDirecion.getText();
        Direccion direcion = new Direccion(ciudad,callle,numeroD);
        String ciudad2 = txtCiudadS.getText();
        String callle2 = txtCalleS.getText();
        String numeroD2 =  txtNumeroDirecionS.getText();
        Direccion direcion2 = new Direccion(ciudad2,callle2,numeroD2);
        lstDirecion.add(direcion);
        lstDirecion.add(direcion2);

        Medico medico = new Medico(especialidad, nombre, apellidos, cedula, lstTelefono, lstDirecion);
        JOptionPane.showMessageDialog(this, "Médico guardado exitosamente.");
        gestor.agregarMedico(medico); // Agregar el médico al listener

    }

}