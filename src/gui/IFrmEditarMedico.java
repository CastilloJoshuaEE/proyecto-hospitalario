package gui;

import clases.Direccion;
import clases.Especialidades;
import clases.Medico;
import clases.Operadora;
import clases.Telefono;
import static gui.IFrmPersona.validar10Digitos;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 * Clase que extiende IFrmPersona para permitir la edición de información de un médico.
 */
public class IFrmEditarMedico extends IFrmPersona{

    // Declaración de los componentes nuevos
    private Medico medico = new Medico();
    private JLabel lblEspecialidades;
    private JLabel lblV1;
    private JComboBox<Especialidades> cbEspecialidades;
    
    /**
     * Constructor de la clase IFrmEditarMedico que recibe un médico existente a editar.
     * @param medico El médico a ser editado.
     */
    public IFrmEditarMedico(Medico medico) {
        // Llama al constructor de la clase padre
        super();
        setTitle("Declaracion Médicos"); // Cambia el título del formulario
        this.medico = medico;
        initMedicoComponents(medico);
    }

    /**
     * Inicializa los componentes específicos para la edición de médicos.
     * @param medico El médico a ser editado.
     */
    private void initMedicoComponents(Medico medico) {
        lblEspecialidades = new JLabel("Especialidad");
        cbEspecialidades = new JComboBox<>(Especialidades.values());
        lblV1 = new JLabel("  ");
        pnlDatos.add(labelCentrado("Medico"));
        pnlDatos.add(lblV1);
        pnlDatos.add(lblEspecialidades);
        pnlDatos.add(cbEspecialidades);
        
        
        this.medico = medico;
        txtNombre.setText(medico.getNombre());
        txtApellido.setText(medico.getApellidos());
        txtCedula.setText(medico.getCedula());
        txtCedula.setEnabled(false);
        txtNumeroTelefono.setText(medico.getLstTelefonos().get(0).getNumero());
        cbOperadoras.setSelectedItem(medico.getLstTelefonos().get(0).getOperadora());
        txtCiudad.setText(medico.getLstDirecciones().get(0).getCalle());
        txtCalle.setText(medico.getLstDirecciones().get(0).getCiudad());
        txtNumeroDirecion.setText(medico.getLstDirecciones().get(0).getNumero());
        txtCiudadS.setText(medico.getLstDirecciones().get(1).getCalle());
        txtCalleS.setText(medico.getLstDirecciones().get(1).getCiudad());
        txtNumeroDirecionS.setText(medico.getLstDirecciones().get(1).getNumero());
        cbEspecialidades.setSelectedItem(medico.getEspecialidad());
        
        
        
        btnGuardar.addActionListener((ActionEvent e) -> {
            if (!validar10Digitos(txtNumeroTelefono.getText())) {
                    JOptionPane.showMessageDialog(IFrmEditarMedico.this,
                            "Número de celular inválido. El numero celular debe tener 10 digitos.",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }  
            actualizarPaciente(medico);
            
            dispose();
        });
        
    }
    
    /**
     * Actualiza la información del médico con los datos ingresados en el formulario.
     * @param medico El médico a ser actualizado.
     */
    private void actualizarPaciente(Medico medico) {
        this.medico = medico;
        
        List<Telefono> lstTelefono = new ArrayList<>();
        Operadora operadora = (Operadora) cbOperadoras.getSelectedItem();
        String numero =  txtNumeroTelefono.getText();
        Telefono telefono = new Telefono(numero,operadora);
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
        
        // modificando un Medico
        medico.setNombre(nombre);
        medico.setApellidos(apellidos);
        medico.setLstDirecciones(lstDirecion);
        medico.setLstTelefonos(lstTelefono);
        JOptionPane.showMessageDialog(this, "Paciente guardado exitosamente.");
        
    }
    
}
