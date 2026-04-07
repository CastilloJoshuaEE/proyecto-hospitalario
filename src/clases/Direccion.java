package clases;

import java.io.Serializable;

 /**
 * La clase 'Direccion' representa una dirección asociada a una persona
 * Atributos: ciudad, calle y número de la dirección
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 04/08/2023 11:20 a.m 
 */

public class Direccion implements Serializable{
    private String ciudad;
    private String calle;
    private String numero;
    private Persona persona;
    
    /**
     * Constructor de la clase Direccion que crea una instancia de dirección con los datos proporcionados.
     * @param ciudad La ciudad de la dirección.
     * @param calle  La calle de la dirección.
     * @param numero El número de la dirección.
     */
    public Direccion(String ciudad, String calle, String numero) {
        this.ciudad = ciudad;
        this.calle = calle;
        this.numero = numero;
    }
    
    /**
     * Método para actualizar la información de la dirección
     * @param ciudad 
     * @param calle
     * @param numero de la calle en la cual se encuentra su vivienda
     */
    public void agregarDireccion(String ciudad, String calle, String numero) {
        this.ciudad = ciudad;
        this.calle=calle;
        this.numero = numero;
    }
    
    /**
     * Método para obtener la información de la ciudad de la dirección
     * @return ciudad devuelve la ciudad
     */
    public String getCiudad() {
        return ciudad;
    }
  
    /**
     *  Método para obtener la información de la calle de la dirección
     * @return calle 
     */
    public String getCalle() {
        return calle;
    }
    /**
     *  Método para establecer la información de la ciudad de la dirección
     * @param ciudad 
     */
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    /**
     * Método para establecer la información de la calle de la dirección
     * @param calle 
     */
    public void setCalle(String calle) {
        this.calle = calle;
    }
    /**
     * Método para establecer la información del número de la dirección
     * @param numero 
     */
    public void setNumero(String numero) {
        this.numero = numero;
    }
    /**
     * El método getter Devuelve el número de la dirección
     * @return numero 
     */
    public String getNumero() {
        return numero;
    }
    /**
     *  Método para obtener la asociación con una Persona, Paciente o Médico
     * @return persona Devuelve la Persona asociada a esta direccion
     */
     public Persona getPersona() {
        return persona;
    }
     /**
      * Establece una Persona asociada a esta dirección
      * @param persona 
      */
    public void setPersona(Persona persona){
        this.persona = persona;
    }
    
    /**
     * Obtiene la representación completa de la dirección en formato de cadena.
     *
     * @return La dirección completa en formato de cadena, incluyendo ciudad, calle y número.
     */
    public String getDireccionCompleta() {
        return ciudad + ", " +  calle + ", " + numero + "." ;
    }
    
/**
 * Método 'toString()' para obtener una representación en forma de cadena de texto la dirección
 * @return una cadena de texto de los atributos de la clase Direccion
 */
    @Override
    public String toString() {
        return "Direccion{" + "ciudad=" + ciudad + ", calle=" + calle + ", numero=" + numero + ", persona=" + persona + '}';
    } 
}

