package Recursos;
import clases.Consulta;
import clases.Medico;
import clases.Paciente;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * La clase ListasObjetos es una clase que gestiona listas de objetos de tipo Medico, Paciente y Consulta.
 * Proporciona métodos para agregar objetos a las listas y para obtener objetos por medio de búsquedas.
 * Implementa la interfaz Serializable para permitir la serialización de sus instancias.
 * 
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 18 de Agosto del 2023 a las  : 30 a.m.
 */ 
public class ListasObjetos implements Serializable{
    private List<Medico> lstMedico = new ArrayList<>();
    private List<Paciente> lstPaciente = new ArrayList<>();
    private List<Consulta> lstConsulta = new ArrayList<>();
    
    /**
     * Obtiene la lista de consultas almacenadas en esta instancia.
     *
     * @return La lista de consultas.
     */
    public List<Consulta> getLstConsulta() {
        return lstConsulta;
    }

    /**
     * Obtiene la lista de médicos almacenados en esta instancia.
     *
     * @return La lista de médicos.
     */
    public List<Medico> getLstMedico() {
        return lstMedico;
    }

    /**
     * Obtiene la lista de pacientes almacenados en esta instancia.
     *
     * @return La lista de pacientes.
     */
    public List<Paciente> getLstPaciente() {
        return lstPaciente;
    }
    
    /**
     * Agrega un objeto de tipo Medico a la lista de médicos.
     *
     * @param medico El objeto Medico a agregar.
     */
    public void agregarMedico(Medico medico) {
        lstMedico.add(medico);
        System.out.println(lstMedico);
    }

    /**
     * Agrega un objeto de tipo Paciente a la lista de pacientes.
     *
     * @param paciente El objeto Paciente a agregar.
     */
    public void agregarPaciente(Paciente paciente) {
        lstPaciente.add(paciente);
        System.out.println(lstPaciente);
    }
    
    /**
     * Agrega un objeto de tipo Consulta a la lista de consultas.
     *
     * @param consulta El objeto Consulta a agregar.
     */
    public void agregarConsulta(Consulta consulta) {
        lstConsulta.add(consulta);
        System.out.println(lstConsulta);
    }

    /**
     * Busca un médico por su número de cédula.
     *
     * @param cedula El número de cédula del médico a buscar.
     * @return El médico encontrado, o null si no se encuentra en la lista.
     */
    public Medico obtenerMedicoPorCedula(String cedula) {
        for (Medico medico : lstMedico) {
            if (medico.getCedula().equals(cedula)) {
                return medico;
            }
        }
        return null; // Si no se encuentra, devuelve null
    }

    /**
     * Busca un paciente por su número de cédula.
     *
     * @param cedula El número de cédula del paciente a buscar.
     * @return El paciente encontrado, o null si no se encuentra en la lista.
     */
    public Paciente obtenerPacientePorCedula(String cedula) {
        for (Paciente paciente : lstPaciente) {
            if (paciente.getCedula().equals(cedula)) {
                return paciente;
            }
        }
        return null; // Si no se encuentra, devuelve null
    }
    
}
