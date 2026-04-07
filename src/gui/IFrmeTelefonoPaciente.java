package gui;

import clases.Operadora;
import clases.Paciente;
import clases.Telefono;
import java.awt.event.ActionEvent;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Esta clase extiende IFrmAgregarTelefono y proporciona una interfaz para agregar teléfonos a un paciente.
 * Permite validar y guardar números de teléfono junto con su operadora asociada.
 */
public class IFrmeTelefonoPaciente extends IFrmAgregarTelefono{
    Paciente paciente;
    
    /**
     * Constructor que crea una instancia de IFrmeTelefonoPaciente para un paciente específico.
     * @param paciente El paciente al que se agregarán los teléfonos.
     */
    public IFrmeTelefonoPaciente(Paciente paciente) {
        super();
        this.paciente = paciente; // Asignar el listener
        
        setTitle("Declaracion Pacientes"); // Cambia el título del formulario a "Mantenimiento Pacientes"
        initPacienteComponents(paciente);
    }
    
    /**
     * Inicializa los componentes y define el comportamiento del botón de guardar.
     * @param paciente El paciente asociado.
     */
    private void initPacienteComponents(Paciente paciente) {
            this.paciente = paciente; 
            btnGuardar.addActionListener((ActionEvent e) -> {
            if ( txtNumeroTelefono.getText().isEmpty() ) {
                JOptionPane.showMessageDialog(IFrmeTelefonoPaciente.this,
                    "Por favor, llene todos los campos antes de guardar el paciente.",
                    "Campos Vacíos",
                    JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!validar10Digitos(txtNumeroTelefono.getText())) {
                    JOptionPane.showMessageDialog(IFrmeTelefonoPaciente.this,
                            "Número de celular inválido. El numero celular debe tener 10 digitos.",
                            "Error de Validación",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }
            
                String numero = txtNumeroTelefono.getText();
                Operadora operadora = (Operadora) cbOperadoras.getSelectedItem();
                // Verificar si la cédula ya está registrada en médicos
                boolean telefonoExite = false;
                for (Telefono telefonoa : paciente.getLstTelefonos()) {
                    if (telefonoa.getNumero().equals(numero) && telefonoa.getOperadora().equals(operadora)) {
                        telefonoExite = true;
                        break;
                    }
                }
                
                if (telefonoExite) {
                    JOptionPane.showMessageDialog(IFrmeTelefonoPaciente.this, "Ya esta registrdo el telefono.", "Error", JOptionPane.ERROR_MESSAGE);
                    return; // Salir para evitar el resto del proceso si la cédula ya existe
                }
            
            guardarTelefono(paciente);
            dispose();
        });
    }
    
    /**
     * Guarda el teléfono en la lista de teléfonos del paciente.
     * @param paciente El paciente asociado.
     */
    private void guardarTelefono(Paciente paciente) {
        List<Telefono> lstTelefono = paciente.getLstTelefonos();
        Operadora operadora = (Operadora) cbOperadoras.getSelectedItem();
        String numeroTP =  txtNumeroTelefono.getText();
        Telefono telefono = new Telefono(numeroTP,operadora);
        lstTelefono.add(telefono);

        JOptionPane.showMessageDialog(this, "Telefono guardado exitosamente.");
        
    }
}
