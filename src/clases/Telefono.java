package clases;

import java.io.Serializable;

 /**
 * La clase 'Telefono' representa información sobre un número de teléfono, incluyendo el número mismo, la operadora a la que pertenece, y la persona asociada al teléfono
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 04 de Agosto del 2023 a las 11:10 a.m.
 */

public class Telefono implements Serializable{
    private String numero;
    private Operadora operadora; 
    private Persona persona;
    
    /**
     * Constructor que crea un objeto Telefono con el número y la operadora especificados.
     *
     * @param numero    El número de teléfono a asociar con el objeto Telefono.
     * @param operadora La operadora a la que pertenece el número de teléfono.
     */
    public Telefono(String numero, Operadora operadora) {
        this.numero = numero;
        this.operadora = operadora;
    }

    /**
     * Constructor que crea un objeto Telefono con el número especificado.
     * @param numero El número de teléfono a asociar con el objeto Telefono.
     */
    public Telefono(String numero) {
        this.numero = numero;
    }

    /**
     * Método getter para obtener el número de teléfono
     * @return numero regresa un número como cadena de texto
     */
    public String getNumero() {
        return numero;
    }
    /**
     * Método para establecer el número de teléfono
     * @param numero Es un dato de tipo String que almacena el número telefónico. 
     */
    public void setNumero(String numero) {
        this.numero = numero;
    }
    /**
     * Método para obtener la operadora del teléfono
     * @return operadora Representa la operadora del teléfono. 
     */
    public Operadora getOperadora() {
        return operadora;
    }
    /**
     * Método para establecer la operadora del teléfono
     * @param operadora Es un dato de tipo OperadorasTelefono, que es un enum que define las diferentes operadoras posibles.
     */
    public void setOperadora(Operadora operadora) {
        this.operadora = operadora;
    }
    /**
     * Método getter para obtener la persona(paciente o médico) asociada al teléfono
     * @return persona
     */
    public Persona getPersona() {
        return persona;
    }
    /**
     * Método para establecer la persona (paciente o médico) asociada al teléfono
     * @param persona Representa la persona asociada al teléfono.
     */    
    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    /**
     * Verifica si el número de teléfono está vacío (nulo o cadena vacía).
     *
     * @return {@code true} si el número de teléfono es nulo o una cadena vacía, {@code false} de lo contrario.
     */
    public boolean isEmpty() {
        return numero == null || numero.isEmpty();
    }
    
}
