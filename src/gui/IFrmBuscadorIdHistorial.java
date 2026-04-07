    
package gui;

import clases.Direccion;
import clases.Paciente;
import clases.Telefono;
import Recursos.ListasObjetos;
import clases.Consulta;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class IFrmBuscadorIdHistorial extends JInternalFrame {
    private JTextField idHistorialField;
    private JButton buscarButton;
    private JTextArea resultadoTextArea;
    private List<Paciente> pacientes;
    private FrmSistema ventanaPrincipal;
    private JButton agregarPacienteButton;
    private JButton agregarConsultaButton;
    private Paciente pacienteEncontrado; // Agregar una referencia al paciente encontrado
    private Telefono telefono;
    private Direccion direccion;
    private Paciente pacienteSeleccionado; // Agregar una referencia al paciente seleccionado
    private List<Consulta> consultas;

    
public IFrmBuscadorIdHistorial(List<Paciente> pacientes,  List<Consulta> consultas,FrmSistema ventanaPrincipal) {
    setTitle("Buscador de ID de Historial Clínico");
    this.pacientes = pacientes;
    this.ventanaPrincipal = ventanaPrincipal;
        this.consultas = consultas;

    initComponents();
}

    private void initComponents() {
        setSize(400, 300);
        setClosable(true);
        setResizable(false);

        idHistorialField = new JTextField(15);
        buscarButton = new JButton("Buscar");
        resultadoTextArea = new JTextArea(10, 30);
        resultadoTextArea.setEditable(false);

        JPanel panel = new JPanel();
        panel.add(new JLabel("ID del Historial Clínico:"));
        panel.add(idHistorialField);
        panel.add(buscarButton);

        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panel, BorderLayout.NORTH);
        getContentPane().add(new JScrollPane(resultadoTextArea), BorderLayout.CENTER);

        buscarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarIdHistorial();
            }
        });

        JPanel panelSur = new JPanel();
        agregarConsultaButton = new JButton("Agregar Consulta");
        agregarConsultaButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanaAgregarConsulta();
            }
        });
        panelSur.add(agregarConsultaButton);

        agregarPacienteButton = new JButton("Agregar Paciente");
        agregarPacienteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirVentanaAgregarPaciente();
            }
        });
        panelSur.add(agregarPacienteButton);
        agregarPacienteButton.setVisible(false);

        getContentPane().add(panelSur, BorderLayout.SOUTH);
    }
    private void buscarIdHistorial() {
        String idHistorial = idHistorialField.getText();
        pacienteEncontrado = buscarPacienteId(idHistorial);

        if (pacienteEncontrado != null) {
            mostrarDetallesPaciente(pacienteEncontrado);
            agregarPacienteButton.setVisible(false);
            agregarConsultaButton.setVisible(true);
        
        } else {
            resultadoTextArea.setText("No se encontró un paciente con el ID de Historial proporcionado.");
            agregarPacienteButton.setVisible(true);
            agregarConsultaButton.setVisible(false);
        }
    }

    private Paciente buscarPacienteId(String idHistorial) {
        for (Paciente paciente : pacientes) {
            if (paciente.getIdHistorial().equals(idHistorial)) {
                return paciente;
            }
        }
        return null;
    }


private void mostrarDetallesPaciente(Paciente paciente) {
    StringBuilder detalles = new StringBuilder();
    detalles.append("Detalles del Paciente:\n");
    detalles.append("Nombre: ").append(paciente.getNombre()).append("\n");
    detalles.append("Apellidos: ").append(paciente.getApellidos()).append("\n");
    detalles.append("ID de Historial: ").append(paciente.getIdHistorial()).append("\n");
    detalles.append("Número de cédula: ").append(paciente.getCedula()).append("\n");

    // Obtener las consultas del paciente
    detalles.append("Consultas:\n");
    for (Consulta consulta : consultas) {
        if (consulta.getPaciente().getIdHistorial().equals(paciente.getIdHistorial())) {
            detalles.append("- Fecha: ").append(consulta.getFecha()).append(", Hora: ").append(consulta.getHora()).append("\n");
            detalles.append("  Diagnóstico: ").append(consulta.getDiagnostico()).append("\n");
            detalles.append("  Receta: ").append(consulta.getReceta()).append("\n");
        }
    }
    // Obtener el primer teléfono del paciente (si existe)
    if (!paciente.getLstTelefonos().isEmpty()) {
        Telefono telefono = paciente.getLstTelefonos().get(0);
        detalles.append("- Número: ").append(telefono.getNumero()).append(", Operadora: ").append(telefono.getOperadora().name()).append("\n");
    } else {
        detalles.append("No se encontró información de teléfono para este paciente.\n");
    }

    // Obtener la primera dirección del paciente (si existe)
    if (!paciente.getLstDirecciones().isEmpty()) {
        Direccion direccion = paciente.getLstDirecciones().get(0);
        detalles.append("Direcciones:\n");
        detalles.append("Ciudad: ").append(direccion.getCiudad()).append("\n");
        detalles.append("Calle: ").append(direccion.getCalle()).append("\n");
        detalles.append("Número: ").append(direccion.getNumero()).append("\n");
    } else {
        detalles.append("No se encontró información de dirección para este paciente.\n");
    }

    resultadoTextArea.setText(detalles.toString());
}

    private void abrirVentanaAgregarPaciente() {
        if (ventanaPrincipal != null) {
            IFrmPaciente ifrmPaciente = new IFrmPaciente(ventanaPrincipal.getGestor());
            ventanaPrincipal.getDesktop().add(ifrmPaciente);
            ifrmPaciente.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Error: No se han proporcionado las referencias necesarias.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirVentanaAgregarConsulta() {
        if (ventanaPrincipal != null) {
            // Implementa la lógica para abrir la ventana de agregar consulta.
            // Por ejemplo:
            IFrmConsulta ifrmConsulta = new IFrmConsulta(ventanaPrincipal.getGestor());
            ventanaPrincipal.getDesktop().add(ifrmConsulta);
            ifrmConsulta.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Error: No se ha proporcionado la referencia a FrmSistema.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

}

