package clases;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Superclase abstracta Persona que representa a una persona genérica con atributos como nombre, apellidos, cédula,
 * lista de direcciones y lista de teléfonos.
 * Define métodos para agregar teléfonos y direcciones, obtener información y más.
 * 
 * Esta clase es la base para la creación de subclases que representan diferentes tipos de personas, como Médico y Paciente.
 * 
 * @author Morejón Salavarria
 * @version POO 2023
 * @since 3 de Agosto del 2023 a las 00:30 a.m.
 */
public abstract class Persona implements Serializable{
 
    protected String nombre;
    protected String apellidos;
    protected String cedula;
    protected List<Direccion> lstDirecciones = new ArrayList<>();
    protected List<Telefono> lstTelefono = new ArrayList<>();
    private List<Consulta> lstConsultas = new ArrayList<>();
    
    /**
     * Constructor por defecto de la clase Persona.
     */
    public Persona() {}

    /**
     * Constructor que permite inicializar los atributos de la persona.
     *
     * @param nombre     El nombre de la persona.
     * @param apellidos  Los apellidos de la persona.
     * @param cedula     La cédula de la persona.
     * @param lstTelefono La lista de teléfonos asociados a la persona.
     * @param lstDireccion La lista de direcciones asociadas a la persona.
     */
    public Persona(String nombre, String apellidos, String cedula, List<Telefono> lstTelefono, List<Direccion> lstDireccion) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cedula = cedula;
        this.lstTelefono = lstTelefono;
        this.lstDirecciones = lstDireccion;
    }
   
    /**
     * Agrega un teléfono a la lista de teléfonos de la persona y establece una relación inversa.
     *
     * @param numero    El número de teléfono a agregar.
     * @param operadora La operadora a la que pertenece el número.
     */
    public final void agregarTelefono(String numero, Operadora operadora) {
        Telefono telefono = new Telefono(numero, operadora);
        telefono.setPersona(this);
        lstTelefono.add(telefono);
    }
    
    /**
     * Elimina un teléfono de la lista de teléfonos de la persona.
     *
     * @param telefono El objeto Telefono a eliminar.
     */
    public void eliminarTelefono(Telefono telefono) {
        lstTelefono.remove(telefono);
    }

    /**
     * Agrega una dirección a la lista de direcciones de la persona y establece una relación inversa.
     *
     * @param ciudad  La ciudad de la dirección.
     * @param calle   La calle de la dirección.
     * @param numero  El número de residencia de la dirección.
     */
    public final void agregarDireccion(String ciudad, String calle, String numero) {
        Direccion direccion = new Direccion(ciudad, calle, numero);
        direccion.setPersona(this);
        lstDirecciones.add(direccion);
    }
    
    /**
     * Obtiene el nombre completo de la persona.
     *
     * @return El nombre completo de la persona.
     */
    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }

    /**
     * Obtiene el nombre de la persona.
     *
     * @return El nombre de la persona.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Establece el nombre de la persona.
     *
     * @param nombre El nuevo nombre de la persona.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Obtiene los apellidos de la persona.
     *
     * @return Los apellidos de la persona.
     */
    public String getApellidos() {
        return apellidos;
    }

    /**
     * Establece los apellidos de la persona.
     *
     * @param apellidos Los nuevos apellidos de la persona.
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    /**
     * Obtiene la cédula de la persona.
     *
     * @return La cédula de la persona.
     */
    public String getCedula() {
        return cedula;
    }
    
    /**
     * Establece la cédula de la persona.
     *
     * @param cedula La nueva cédula de la persona.
     */
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    /**
     * Obtiene la lista de teléfonos asociados a la persona.
     *
     * @return La lista de teléfonos asociados a la persona.
     */
    public List<Telefono> getLstTelefonos() {
        return lstTelefono;
    }
  
    /**
     * Establece la lista de teléfonos asociados a la persona.
     *
     * @param lsttTelefonos La nueva lista de teléfonos asociados a la persona.
     */
    public void setLstTelefonos(List<Telefono> lsttTelefonos) {
        this.lstTelefono = lsttTelefonos;
    }
    
    /**
     * Obtiene la lista de direcciones asociadas a la persona.
     *
     * @return La lista de direcciones asociadas a la persona.
     */
    public List<Direccion> getLstDirecciones() {    
        return lstDirecciones;
    }

    /**
     * Establece la lista de direcciones asociadas a la persona.
     *
     * @param lstDirecciones La nueva lista de direcciones asociadas a la persona.
     */
    public void setLstDirecciones(List<Direccion> lstDirecciones) {
        this.lstDirecciones = lstDirecciones;
    }
    
    /**
     * Obtiene el primer teléfono de la lista de teléfonos.
     *
     * @return El primer objeto Telefono en la lista de teléfonos, o null si no hay teléfonos.
     */
    public Telefono getTelefono() {
        if (!lstTelefono.isEmpty()) {
            return lstTelefono.get(0);
        } else {
            return null; // O lanza una excepción o retorna un valor que indique que no hay elementos
        }
    }
    
    /**
     * Obtiene el teléfono en una posición específica de la lista de teléfonos.
     *
     * @param index El índice del teléfono a obtener.
     * @return El objeto Telefono en la posición index, o null si el índice está fuera de rango.
     */
    public Telefono getTelefono(int index) {
        if (index >= 0 && index < lstTelefono.size()) {
            return lstTelefono.get(index);
        } else {
            return null; // O lanza una excepción o retorna un valor que indique que no hay elementos
        }
    }

   

    /**
     * Método abstracto para obtener el tipo de persona (Médico - Paciente.).
     *
     * @return Una cadena que representa el tipo de persona.
     */
    public abstract String getTipoPersona();

     /**
     * Devuelve una cadena de texto que representa la información de la persona.
     *
     * @return Una cadena de texto con la información de la persona.
     */
    @Override
    public String toString() {
        return "Persona Tipo = " + getTipoPersona() + " [ Nombre = " + nombre + ", Apellidos = " + apellidos + ", "
                + "Cedula = " + cedula + "Telefono = "+ lstTelefono +']';
    }
 
}
