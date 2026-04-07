package clases;

/**
 *
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 03 de Agosto del 2023 a las 03:30 a.m.
 */
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
*Case Medico herencia de Persona que agrega atributos carnet y especialidad
*/
public class Medico extends Persona implements Serializable {
    /*
    * Atributos del medico 
    * se piensa eliminar algunos devido a su existenci en la clase Persona
    */
    private List<Consulta> lstConsultas;
    private String carnet;
    private Especialidades especialidad;

    /**
     * Constructor por defecto de la clase Medico.
     */
    public Medico() {}

    /**
     * Constructor que crea un objeto Medico con la especialidad, nombre, apellidos, cédula, lista de teléfonos y lista de direcciones especificados.
     * Además, genera el carnet para el médico.
     *
     * @param especialidad La especialidad del médico.
     * @param nombre       El nombre del médico.
     * @param apellidos    Los apellidos del médico.
     * @param cedula       La cédula del médico.
     * @param telefono     La lista de teléfonos asociados al médico.
     * @param direccion    La lista de direcciones asociadas al médico.
     */
    public Medico(Especialidades especialidad, String nombre, String apellidos, String cedula, List<Telefono> telefono, List<Direccion> direccion) {
        super(nombre, apellidos, cedula, telefono, direccion);
        
        this.especialidad = especialidad;
        generarCarnet();
    }
  
    /* 
    *  Método para obtener la profesión del médico en función de la especialidad
    * @return String dependiendo el caso
    */
    public String getProfesion() {
        switch (especialidad) {
            case OFTALMOLOGO:
                return "Médico Oftalmólogo";
            case NEUROLOGO:
                return "Médico Neurólogo";
            case DERMATOLOGO:
                return "Médico Dermatólogo";
            case TRAUMATOLOGO:
                return "Médico Traumatólogo";
            case GINECOLOGO:
                return "Médico Ginecólogo";
            case UROLOGO:
                return "Médico Urólogo";
            case CARDIOLOGO:
                return "Médico Cardiólogo";
            default:
                return "Médico General";
        }
    }
    
    /*
    *Metodo para generar el carnet en base a la cedula
    */
    private void generarCarnet() {
        StringBuilder cadena = new StringBuilder();

        // Obtener los dos últimos dígitos de la cédula
        int ultimosDigitos = Integer.parseInt(cedula.substring(cedula.length() - 2));

        // Generar dos primeras letras para el nombre
        if (nombre.length() >= 2) {
            cadena.append(nombre.charAt(0));
            cadena.append(nombre.charAt(1));
        } else if (nombre.length() == 1) {
            // Si el nombre tiene una sola letra, duplicarla
            cadena.append(nombre.charAt(0));
            cadena.append(nombre.charAt(0));
        } else {
            // Si el nombre está vacío, agregar "XX"
            cadena.append("XX");
        }

        // Generar dos últimas letras para el apellido
        String[] arrayApellidos = apellidos.split(" ");
        String apellido = arrayApellidos[arrayApellidos.length - 1];

        if (apellido.length() >= 2) {
            cadena.append(apellido.charAt(apellido.length() - 2));
            cadena.append(apellido.charAt(apellido.length() - 1));
        } else if (apellido.length() == 1) {
            // Si el apellido tiene una sola letra, duplicarla
            cadena.append(apellido.charAt(0));
            cadena.append(apellido.charAt(0));
        } else {
            // Si el apellido está vacío, agregar "XX"
            cadena.append("XX");
        }

        Random rand = new Random();
        int numAleatorio = rand.nextInt(900) + 100;

        // Combinar los elementos en el carnet final
        cadena.append(ultimosDigitos);
        cadena.append(numAleatorio);

        carnet = cadena.toString();
    }
    
    /*
    *Metodo que agrga consultas al medico
    *@param consulta la consulta a la que el medico va a atender
    */
    public void addConsulta(Consulta Consulta){
        if(lstConsultas == null){
            lstConsultas = new ArrayList<>();
        }
        lstConsultas.add(Consulta);
    }
    
    /*
    *Metodo que lista las consultas que atendera el medico
    */
    public void listarConsultas(){
        //for-each
        for(Consulta c : lstConsultas){
            System.out.println(c);
        }
    }

    /*
    * Métodos getter para la especialidad
    * @return especialida una especialidad del medico
    */
    public Especialidades getEspecialidad() {
        return especialidad;
    }
   
    /*
    * Métodos setter para la especialidad
    * @param especialida una especialidad del medico
    */
    public void setEspecialidad(Especialidades especialidad) {
        this.especialidad = especialidad;
    }
    
    /*
    *Métodos getter para el carnet
    *@return carnet carnet del medico
    */
    public String getCarnet() {
        return carnet;
    }
     
    /*
    *Metodo abstarcto sbreescrito de la clase Persona que devuelve el tipo de persona
    */
    @Override
    public String getTipoPersona() {
        return "Medico";
    }
    /*
    *Metodo toString refinado que agrega el carnet y la especialidad
    */
    @Override
    public String toString() {
        return super.toString() + '[' + " Carnet = " + carnet + ", Especialidad = " + especialidad +']';
    }
}