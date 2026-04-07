    package clases;

import java.io.Serializable;

/**
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 03 de Agosto del 2023 a las 20:15 p.m.
 */
/*
* Enumeracion que contien las clases a alas que puede pertenecer un telefono
* se le piensa agregar un constructor  
* se le piensa agregar un metodor getter 
* se le piensa agregarun metodo para obtener el nombre
*/
public enum Operadora implements Serializable{
    NINGUNO(null),
    CLARO("Claro"),
    CNT("CNT"),
    MOVISTAR("Movistar"),
    TUENTI("Tuenti"),
    CONVENCIONAL("Convencional");

    private final String label;

    Operadora(String label) {
        this.label = label;
    }

    // Getter para obtener el nombre de la operadora
    public String getOperadora() {
        return label;
    }

    // Método estático para obtener el nombre de la operadora por su nombre en mayúsculas
    public static String getTipoOperadora(String tipoOperadora) {
        for (Operadora operadora : Operadora.values()) {
            if (operadora.getOperadora().equalsIgnoreCase(tipoOperadora)) {
                return operadora.getOperadora();
            }
        }
        return "No existe dicha operadora";
    }
    
    // Método para cambiar el tipo de Operadora
    public Operadora cambiarOperadora(String nuevaOperadora) {
        for (Operadora Operadora : Operadora.values()) {
            if (Operadora.getOperadora().equalsIgnoreCase(nuevaOperadora)) {
                return Operadora;
            }
        }
        System.out.println("No existe esa operadora"); // No se encontró la operadora, se muestra el mensaje.
        return this; // Si no se encontró la operadora, se retorna la instancia actual sin cambios.
    }
}

