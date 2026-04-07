package clases;

import java.io.Serializable;

 /**
 * La clase 'Especialidades' que representa diferentes especialidades médicas, donde ya se encuentra cada una como una constante dentro del enumerado
 * Conjunto de opciones predefinidas para representar distintas especialidades médicas: OFTALMOLOGO, NEUROLOGO, DERMATOLOGO, TRAUMATOLOGO, GINECOLOGO, UROLOGO, CARDIOLOGO, GENERAL  
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 03 de Agosto del 2023 a las 20:00 p.m.
 */
public enum Especialidades implements Serializable{
    OFTALMOLOGO("Oftalmologo"),
    NEUROLOGO("Neurologo"),
    DERMATOLOGO("Dermatologo"),
    TRAUMATOLOGO("Traumatologo"),
    GINECOLOGO("Ginecologo"),
    UROLOGO("Urologo"),
    CARDIOLOGO("Cardiologo"),
    GENERAL("General");

    private String especialidad;

    Especialidades(String especialidad) {
        this.especialidad = especialidad;
    }

    // Getter para obtener el nombre del día
    public String getEspecialidad() {
        return especialidad;
    }

    // Método estático para obtener el nombre del día por su nombre en mayúsculas
    public static String getTipoEspecialidad(String tipoEspecialidad) {
        for (Especialidades especialidad : Especialidades.values()) {
            if (especialidad.name().equalsIgnoreCase(tipoEspecialidad)) {
                return especialidad.getEspecialidad();
            }
        }
        return "No existe esa especialidad";
    }

    // Método para cambiar el tipo de especialidad
    public void cambiarEspecialidad(String nuevaEspecialidad) {
        for (Especialidades Especialidad : Especialidades.values()) {
            if (Especialidad.getEspecialidad().equalsIgnoreCase(nuevaEspecialidad)) {
                this.especialidad = nuevaEspecialidad;
                return; // Se encontró una coincidencia, se cambia la especialidad y se termina el método.
            }
        }
        System.out.println("No existe esa especialidad"); // No se encontró la especialidad, se muestra el mensaje.
    }
    
}
    