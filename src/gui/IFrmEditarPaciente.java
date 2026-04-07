package gui;
import Recursos.ListasObjetos;
import clases.Direccion;
import clases.Operadora;
import javax.swing.JOptionPane;
import clases.Paciente;
import clases.Telefono;
import static gui.IFrmPersona.validar10Digitos;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que extiende IFrmPersona para permitir la edición de información de un paciente.
 */
public class IFrmEditarPaciente extends IFrmPersona{
    private Paciente paciente = new Paciente(); 
    
    /**
     * Constructor de la clase IFrmEditarPaciente que recibe un paciente existente a editar.
     * @param paciente El paciente a ser editado.
     */
    public IFrmEditarPaciente(Paciente paciente){
        super();
        this.paciente = paciente; // Asignar el listener
        setTitle("Declaracion Médicos");
        initPacienteComponents(paciente);
        
    }
    
    /**
     * Inicializa los componentes específicos para la edición de pacientes.
     * @param paciente El paciente a ser editado.
     */
    private void initPacienteComponents(Paciente paciente) {
        this.paciente = paciente;
        txtNombre.setText(paciente.getNombre());
        txtApellido.setText(paciente.getApellidos());
        txtCedula.setText(paciente.getCedula());
        txtCedula.setEnabled(false);
        txtNumeroTelefono.setText(paciente.getLstTelefonos().get(0).getNumero());
        cbOperadoras.setSelectedItem(paciente.getLstTelefonos().get(0).getOperadora());             
        txtCiudad.setText(paciente.getLstDirecciones().get(0).getCalle());
        txtCalle.setText(paciente.getLstDirecciones().get(0).getCiudad());
        txtCiudadS.setText(paciente.getLstDirecciones().get(1).getCalle());
        txtCalleS.setText(paciente.getLstDirecciones().get(1).getCiudad());
        txtNumeroDirecionS.setText(paciente.getLstDirecciones().get(1).getNumero());
        txtNumeroDirecion.setText(paciente.getLstDirecciones().get(0).getNumero());

        btnGuardar.addActionListener((ActionEvent e) -> {
            if (!validar10Digitos(txtNumeroTelefono.getText())) {
                    JOptionPane.showMessageDialog(IFrmEditarPaciente.this,
                            "Número de celular inválido. El numero celular debe tener 10 digitos.",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }  
            actualizarPaciente(paciente);
            
            dispose();
        });
        
       
    }
    
    /**
     * Actualiza la información del paciente con los datos ingresados en el formulario.
     * @param paciente El paciente a ser actualizado.
     */
    private void actualizarPaciente(Paciente paciente) {
        this.paciente = paciente;
        
        List<Telefono> lstTelefono = new ArrayList<>();
        Operadora operadora = (Operadora) cbOperadoras.getSelectedItem();
        String numero =  txtNumeroTelefono.getText();
        Telefono telefono = new Telefono(numero,operadora); 
        lstTelefono.add(telefono);
        if (!lstTelefono.isEmpty()) {
            lstTelefono.set(0, telefono); // Reemplazar el primer elemento con la nueva dirección
        } else {
            lstTelefono.add(telefono);
        }

        // Obtener los datos del formulario
        String nombre = txtNombre.getText();
        String apellidos = txtApellido.getText();
        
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
        
        // modificando un Paciente
        paciente.setNombre(nombre);
        paciente.setApellidos(apellidos);
        paciente.setLstDirecciones(lstDirecion);
        paciente.setLstTelefonos(lstTelefono);
        JOptionPane.showMessageDialog(this, "Paciente guardado exitosamente.");
        
    }
    
}