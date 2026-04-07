package clases;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;

/*
* La clase 'Consulta' representa una consulta médica realizada a un paciente en un consultorio específico. Contiene atributos para almacenar la fecha de la consulta, el paciente asociado, el médico que la realizó
* el diagnostico y la receta médica, junto con un identificador único para cada consulta
*
* @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
* @version POO 2023
* @since 04 de Agosto del 2023 a las 10:00 p.m 
*/
public class Consulta implements Serializable {
    private static int i = 0; //i es el contador de las consultas del Paciente
    private String id;
    private LocalDate fecha;
    private LocalTime hora;
    private Paciente paciente;
    private Medico medico;
    private String diagnostico;
    private String receta;
    private String consultorio;
    
    /**
     * Constructor que crea un objeto Consulta con los datos especificados.
     *
     * @param paciente     El paciente asociado a la consulta.
     * @param medico       El médico que realizó la consulta.
     * @param fecha        La fecha de la consulta.
     * @param hora         La hora de la consulta.
     * @param diagnostico  El diagnóstico realizado en la consulta.
     * @param receta       La receta médica proporcionada en la consulta.
     * @param consultorio  El consultorio en el que se realizó la consulta.
     */
    public Consulta( Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora, String diagnostico, String receta, String consultorio) {
        i++;
        this.id = getFormattedId(i);
        
        this.fecha = fecha;
        this.hora = hora;
        this.paciente = paciente;
        this.medico = medico;
        this.diagnostico = diagnostico;
        this.receta = receta;
        this.consultorio = consultorio;
        
    }
    
   /*
    * Devuelve una cadena de texto que representa el identificador formateado.
    *
    * @param id El identificador numérico a formatear.
    * @return Una cadena de texto con el identificador formateado.
    */
    public final String getFormattedId(int id) {
        return String.format("%03d", id);
    }   
      
   /*
    * Métodos para actualizar el diagnóstico 
    * @param diagnostico establece el diagnostico de la consulta
    */
    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }
    
   /*
    * Método getter para actualizar la receta
    * @param receta Establece la receta médica de la consulta
    */
    public void setReceta(String receta){
        this.receta = receta;
    }
    
   /*
    * Método getter para obtener la informacion de la consulta
    * @return id  Devuelve el identificador único de la consulta
    */
    public String getId() {
        return id;
    }
    
   /*
    * Mtodo getter para obtener la información de la fecha actual
    * @return fecha Fecha de realización de la consulta médica
    */
    public LocalDate getFecha() {
        return fecha;
    }
    
   /*
    * Método getter obtener la información del paciente
    * @return paciente Devuelve el paciente asociado a la consulta
    */
    public Paciente getPaciente() {
        return paciente;
    }
    
   /*
    * Método getter para obtener la información del médico
    * @return medico Devuelve el medico asociado a la consulta
    */
    public Medico getMedico() {
        return medico;
    }
    
   /*
    * Método getter para obtener la información del Consultorio
    * @return consultorio Devuelve el consultorio asociado a la consulta 
    */
    public String getConsultorio() {
        return consultorio;
    }
    
   /*
    * Método getter para obtener la información de la receta
    * @return receta Devuelve la receta asociada a la consulta 
    */
     public String getReceta() {
        return receta;
    }
     
   /*
    * Método getter para obtener la información del Diagnostico
    * @return diagnostico Devuelve el diagnostico asociado a la consulta 
    */
    public String getDiagnostico() {
        return diagnostico;
    }
    
   /*
    * Obtiene el contador de las consultas.
    *
    * @return El valor del contador de consultas.
    */
    public static int getI() {
        return i;
    }   

   /*
    * Establece el valor del contador de consultas.
    *
    * @param i El nuevo valor del contador de consultas.
    */
    public static void setI(int i) {
        Consulta.i = i;
    }

   /*
    * Establece el identificador de la consulta.
    *
    * @param id El nuevo identificador de la consulta.
    */
    public void setId(String id) {
        this.id = id;
    }
    
   /*
    * Establece la fecha de la consulta.
    *
    * @param fecha La nueva fecha de la consulta.
    */
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

   /*
    * Establece la hora de la consulta.
    *
    * @param hora La nueva hora de la consulta.
    */
    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

   /*
    * Establece el paciente asociado a la consulta.
    *
    * @param paciente El nuevo paciente asociado a la consulta.
    */
    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

   /*
    * Establece el médico asociado a la consulta.
    *
    * @param medico El nuevo médico asociado a la consulta.
    */
    public void setMedico(Medico medico) {
        this.medico = medico;
    }

   /*
    * Establece el consultorio de la consulta.
    *
    * @param consultorio El nuevo consultorio de la consulta.
    */
    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;
    }

   /*
    * Obtiene la hora de la consulta.
    *
    * @return La hora de la consulta.
    */
    public LocalTime getHora() {
        return hora;
    }
    
   /*
    * Método 'ToString' para obtener la información de la consulta en formato de cadena de texto.
    *
    * @return Cadena de texto con la información de la consulta.
    */
    @Override
    public String toString() {
        return "Consulta{" +
                "id=" + id +
                ", fecha: " + fecha +
                ", consultorio='" + consultorio + '\'' +
                //", paciente=" + paciente.getNombreCompleto() +
                //", medico=" + medico.getNombreCompleto() +
                ", paciente=" + paciente.getCedula() +
                ", medico=" + medico.getCedula() +
                '}';
    }   
}
