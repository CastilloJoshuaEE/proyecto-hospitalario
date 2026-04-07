package gui;
import clases.Operadora;
import clases.Medico;
import clases.Telefono;
import static gui.IFrmAgregarTelefono.validar10Digitos;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Esta clase extiende IFrmAgregarTelefono y proporciona una interfaz para agregar teléfonos a un médico.
 * Permite validar y guardar números de teléfono junto con su operadora asociada.
 */
public class IFrmeTelefonoMedico extends IFrmAgregarTelefono{
    Medico medico;
    
    /**
     * Constructor que crea una instancia de IFrmeTelefonoMedico para un médico específico.
     * @param medico El médico al que se agregarán los teléfonos.
     */ 
    public IFrmeTelefonoMedico(Medico medico) {
        super();
        this.medico = medico; // Asignar el listener
        
        setTitle("Declaracion Pacientes"); // Cambia el título del formulario a "Mantenimiento Pacientes"
        initPacienteComponents(medico);
    }
    
    /**
     * Inicializa los componentes y define el comportamiento del botón de guardar.
     * @param medico El médico asociado.
     */
    private void initPacienteComponents(Medico medico) {
            this.medico = medico; 
            btnGuardar.addActionListener((ActionEvent e) -> {
            if ( txtNumeroTelefono.getText().isEmpty() ) {
                JOptionPane.showMessageDialog(IFrmeTelefonoMedico.this,
                    "Por favor, llene todos los campos antes de guardar el paciente.",
                    "Campos Vacíos",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!validar10Digitos(txtNumeroTelefono.getText())) {
                    JOptionPane.showMessageDialog(IFrmeTelefonoMedico.this,
                            "Número de celular inválido. El numero celular debe tener 10 digitos.",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            
                String numero = txtNumeroTelefono.getText();
                Operadora operadora = (Operadora) cbOperadoras.getSelectedItem();
                // Verificar si la cédula ya está registrada en médicos
                boolean telefonoExite = false;
                for (Telefono telefonoa : medico.getLstTelefonos()) {
                    if (telefonoa.getNumero().equals(numero) && telefonoa.getOperadora().equals(operadora)) {
                        telefonoExite = true;
                        break;
                    }
                }
                
                if (telefonoExite) {
                    JOptionPane.showMessageDialog(IFrmeTelefonoMedico.this, "Ya esta registrdo el telefono.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Salir para evitar el resto del proceso si la cédula ya existe
                }
            
            guardarTelefono(medico);
            dispose();
        });
    }
    
    /**
     * Guarda el teléfono en la lista de teléfonos del médico.
     * @param medico El médico asociado.
     */
    private void guardarTelefono(Medico medico) {
        List<Telefono> lstTelefono = medico.getLstTelefonos();
        Operadora operadora = (Operadora) cbOperadoras.getSelectedItem();
        String numeroTP =  txtNumeroTelefono.getText();
        Telefono telefono = new Telefono(numeroTP,operadora);
        lstTelefono.add(telefono);

        JOptionPane.showMessageDialog(this, "Telefono guardado exitosamente.");
        
    }
}
