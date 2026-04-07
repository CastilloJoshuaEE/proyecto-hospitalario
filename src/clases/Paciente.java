package clases;
/**
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 03 de Agosto del 2023  01:00 a.m.
 */
import java.io.Serializable;
import java.util.Random;
import java.util.List;

/*
*Case Paciente herencia de Persona que agrega el atributo idHistorial
*/
public class Paciente extends Persona implements Serializable{
    private String idHistorial; 
        
    /**
     * Constructor por defecto de la clase Paciente.
     */
    public Paciente() {
    }

    /**
     * Constructor que crea un objeto Paciente con el nombre, apellidos, cédula, lista de teléfonos y lista de direcciones especificados.
     * Además, genera el identificador único para el paciente.
     *
     * @param nombre    El nombre del paciente.
     * @param apellidos Los apellidos del paciente.
     * @param cedula    La cédula del paciente.
     * @param telefono  La lista de teléfonos asociados al paciente.
     * @param direccion La lista de direcciones asociadas al paciente.
     */
    public Paciente(String nombre, String apellidos, String cedula, List<Telefono> telefono, List<Direccion> direccion) {
        super(nombre, apellidos, cedula, telefono, direccion);
        generarId();
        
    }

    /**
     * Metodo que genera el id del paciente y lo guarda en el atributo idHistorial 
     */
    private void generarId() {
        String primerosDigitos = cedula.substring(0, 2);
        String ultimosDigitos = cedula.substring(cedula.length() - 2);

        String dosLetrasPrimeras = obtenerDosPrimerasLetras(nombre).toUpperCase();
        String dosLetrasUltimas = obtenerDosUltimasLetras(apellidos).toUpperCase();

        Random rand = new Random();
        int numAleatorio = rand.nextInt(900) + 100;

        idHistorial = primerosDigitos + ultimosDigitos + dosLetrasPrimeras + dosLetrasUltimas + numAleatorio;
    }

    /**
     * Obtiene las dos primeras letras del nombre proporcionado.
     * Si el nombre consta de una sola letra, se duplica esa letra para completar las dos letras.
     * Si no se proporciona un nombre o está vacío, se devuelve "XX".
     *
     * @param nombre El nombre de la persona.
     * @return Las dos primeras letras del nombre o "XX" si no se pueden obtener.
     */
    private String obtenerDosPrimerasLetras(String nombre) {
        if (nombre.length() >= 2) {
            return nombre.substring(0, 2);
        } else if (nombre.length() == 1) {
            return nombre + nombre;
        } else {
            return "XX";
        }
    }

    /**
     * Obtiene las dos últimas letras de los apellidos proporcionados.
     * Si los apellidos constan de una sola palabra, se obtienen las dos últimas letras de esa palabra.
     * Si hay más de un apellido, se toman las dos últimas letras del último apellido.
     * Si no se proporcionan apellidos o están vacíos, se devuelve "XX".
     *
     * @param apellidos Los apellidos de la persona.
     * @return Las dos últimas letras de los apellidos o "XX" si no se pueden obtener.
     */
    private String obtenerDosUltimasLetras(String apellidos) {
        String[] apellidosArray = apellidos.split(" ");
        if (apellidosArray.length > 1) {
            String apellido = apellidosArray[apellidosArray.length - 1];
            if (apellido.length() >= 2) {
                return apellido.substring(apellido.length() - 2);
            } else if (apellido.length() == 1) {
                return apellido + apellido;
            } else {
                // Si el apellido está vacío, completar con "XX"
                return "XX";
            }
        } else if (apellidosArray.length == 1) {
            String apellido = apellidosArray[0];
            if (apellido.length() >= 2) {
                return apellido.substring(apellido.length() - 2);
            } else if (apellido.length() == 1) {
                return apellido + apellido;
            } else {
                // Si el apellido está vacío, completar con "XX"
                return "XX";
            }
        } else {
            // Si el apellido está vacío, completar con "XX"
            return "XX";
        }
    }
    
    /**
     *Metodo Getter del atributo idHistorial
     *@return idHistorial numero de historial del paciente
     */
    public String getIdHistorial() {
        return idHistorial;
    }
    
    /**
     *Metodo abstarcto sbreescrito de la clase Persona que devuelve el tipo de persona
     *@return paciente tipo de persona
     */
    @Override
    public String getTipoPersona() {
        return "Paciente";
    }
    
    /**
     *Metodo tioString refinado que agega el idHistorial 
     */
    @Override
     public String toString() {
         return super.toString() + '[' + "IdHistorial = " + idHistorial + ']';
     }

}
