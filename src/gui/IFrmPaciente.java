package gui;
import Recursos.ListasObjetos;
import clases.Direccion;
import clases.Operadora;
import clases.Paciente;
import clases.Telefono;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Clase que representa el formulario de registro de pacientes.
 * Esta clase extiende IFrmPersona para reutilizar la funcionalidad básica de la interfaz de formulario.
 */
public class IFrmPaciente extends IFrmPersona {
    
    private ListasObjetos gestor = new ListasObjetos();  
    
    /**
     * Constructor de la clase IFrmPaciente que crea el formulario de registro de pacientes.
     * @param gestor El objeto ListasObjetos que gestiona las listas de objetos.
     */
    public IFrmPaciente(ListasObjetos gestor) {
        super();
        this.gestor = gestor; // Asignar el listener
        
        setTitle("Declaracion Pacientes"); // Cambia el título del formulario a "Mantenimiento Pacientes"
        initPacienteComponents();
    }
    
    /**
     * Inicializa los componentes específicos del formulario de registro de pacientes.
     */
    private void initPacienteComponents() {
            btnGuardar.addActionListener((ActionEvent e) -> {
            if (txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty() || txtNumeroTelefono.getText().isEmpty() 
                    || txtCiudad.getText().isEmpty() || txtCalle.getText().isEmpty()|| txtNumeroDirecion.getText().isEmpty()) {
                JOptionPane.showMessageDialog(IFrmPaciente.this,
                    "Por favor, llene todos los campos antes de guardar el paciente.",
                    "Campos Vacíos",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!validar10Digitos(txtNumeroTelefono.getText())) {
                    JOptionPane.showMessageDialog(IFrmPaciente.this,
                            "Número de celular inválido. El numero celular debe tener 10 digitos.",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            if (!validar10Digitos(txtCedula.getText())) {
                    JOptionPane.showMessageDialog(IFrmPaciente.this,
                            "Número de cédula inválido. La cédula debe tener 10 digitos.",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
                String cedula = txtCedula.getText();
                // Verificar si la cédula ya está registrada en médicos
                boolean cedulaExistente = false;
                for (Paciente pacientepv : gestor.getLstPaciente()) {
                    if (pacientepv.getCedula().equals(cedula)) {
                        cedulaExistente = true;
                        break;
                    }
                }
                
                if (cedulaExistente) {
                    JOptionPane.showMessageDialog(IFrmPaciente.this, "Ya existe un paciente con la misma cédula.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Salir para evitar el resto del proceso si la cédula ya existe
                }
            guardarPaciente();
            
            dispose();
        });  
    }
    
    /**
     * Método privado para realizar el proceso de guardar un paciente en las listas de objetos.
     */
    private void guardarPaciente() {
        List<Telefono> lstTelefono = new ArrayList<>();
        Operadora operadora = (Operadora) cbOperadoras.getSelectedItem();
        String numeroTP =  txtNumeroTelefono.getText();
        Telefono telefono = new Telefono(numeroTP,operadora);
        lstTelefono.add(telefono);


        // Obtener los datos del formulario
        String nombre = txtNombre.getText();
        String apellidos = txtApellido.getText();
        String cedula = txtCedula.getText();
        
        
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

        // Crear un nuevo objeto Medico
        Paciente paciente = new Paciente( nombre, apellidos, cedula, lstTelefono, lstDirecion);
        JOptionPane.showMessageDialog(this, "Paciente guardado exitosamente.");
        
        gestor.agregarPaciente(paciente);
        //gestor.agregarPaciente(paciente); // Agregar el médico al listener
    }
     
}
