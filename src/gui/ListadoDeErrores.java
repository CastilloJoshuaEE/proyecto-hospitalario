///Para enlistar los errores o excepciones que se pueden presentar con sus posibles errores
package gui;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.BoxLayout;
import javax.swing.BorderFactory;


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.Box;
import javax.swing.JOptionPane;
/**
 * /**
 * La clase ListadoDeErrores representa una ventana de aplicación que muestra un listado de posibles errores o excepciones que pueden ocurrir.
 * Permite al usuario seleccionar un tipo de error relacionado con fechas y muestra información sobre el error seleccionado.
 * Además, proporciona la capacidad de manejar problemas relacionados con la búsqueda de cédulas de pacientes y médicos,
 * incluyendo la opción de agregar un paciente o médico si no se encuentra registrado en el sistema.
 *
 * @author Morejon y Castillo
 * @since 20 de Agosto del 2023  20:30 pm 
 */
public class ListadoDeErrores extends JFrame {
private IFrmPaciente ifrmPaciente;
private IFrmMedico ifrmMedico;
private FrmSistema frm;
    public ListadoDeErrores(FrmSistema frm) {
     
    this.frm = frm;
    initComponents();
        }
    public void initComponents(){
        setTitle("Listado de Errores");
        setSize(400, 200);
        setLocationRelativeTo(null);
        //etDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel mensajeLabel = new JLabel("");
        JLabel mensajeLabel2 = new JLabel("");
        JLabel mensajeLabel3 = new JLabel("");

        JComboBox<String> comboBox = new JComboBox<>();
        comboBox.addItem("Problema con el día");
        comboBox.addItem("Problema con el mes");
        comboBox.addItem("Problema con el año");

        comboBox.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String seleccion = (String) comboBox.getSelectedItem();
                if (seleccion != null) {
                    if (seleccion.equals("Problema con el mes")) {
                        mensajeLabel.setText("Si usted señor usuario ingresó un mes en números que no se encuentra en el rango de 1 a 12,");
                        mensajeLabel2.setText("le generará el siguiente problema de excepción en pantalla al ser ejecutado,");
                        mensajeLabel3.setText("así que necesita cerrar el programa para poder depurarlo y usarlo sin ningún problema por el error que se ocasionó.");
                    } else if (seleccion.equals("Problema con el día")) {
                        mensajeLabel.setText("Si usted señor usuario ingresó un día en números que no se encuentra en el rango de 1-31, correspondiente a los días de manera general para los días del año");
                        mensajeLabel2.setText("le generará el siguiente problema de excepción en pantalla al ser ejecutado,");
                        mensajeLabel3.setText("así que necesita cerrar el programa para poder depurarlo y usarlo sin ningún problema por el error que se ocasionó.");
                    } else if (seleccion.equals("Problema con el año")) {
                        mensajeLabel.setText("Si usted señor usuario ingresó un año en números menor a 1990 o superior a 2040,");
                        mensajeLabel2.setText("le generará el siguiente problema de excepción en pantalla al ser ejecutado,");
                        mensajeLabel3.setText("así que necesita cerrar el programa para poder depurarlo y usarlo sin ningún problema por el error que se ocasionó.");
                    }
                }
            }
        });

        JButton salirButton = new JButton("Desea Salir del Programa");
        salirButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        // Agregar el botón "problemas con la búsqueda de cedula"
JButton problemasCedulaButton = new JButton("Problemas con la búsqueda de cedula");
problemasCedulaButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent e) {
        String[] opciones = {"Problemas con el numero de cedula de un paciente", "Problemas con el numero de cedula de un medico"};
        String seleccion = (String) JOptionPane.showInputDialog(
            frm,
            "Seleccione un problema con la cedula:",
            "Problemas con la cedula",
            JOptionPane.PLAIN_MESSAGE,
            null,
            opciones,
            opciones[0]
        );

        if (seleccion != null) {
            if (seleccion.equals("Problemas con el numero de cedula de un paciente")) {
                JOptionPane.showMessageDialog(frm, "Si no se encuentra un paciente registrado con dicho numero de cedula, debe ingresar un paciente con todos los datos personales para él.");
                JButton agregarPacienteButton = new JButton("Agregar Paciente");
                agregarPacienteButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        ifrmPaciente = new IFrmPaciente(frm.getGestor());
                        frm.getDesktop().add(ifrmPaciente);
                        ifrmPaciente.setVisible(true);
                    }
                });
                JOptionPane.showMessageDialog(frm, agregarPacienteButton);
            } else if (seleccion.equals("Problemas con el numero de cedula de un medico")) {
                JOptionPane.showMessageDialog(frm, "Si no se encuentra un médico registrado con dicho numero de cedula, debe ingresar un médico con todos los datos personales para él.");
                JButton agregarMedicoButton = new JButton("Agregar Médico");
                agregarMedicoButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        ifrmMedico = new IFrmMedico(frm.getGestor());
                        frm.getDesktop().add(ifrmMedico);
                        ifrmMedico.setVisible(true);
                    }
                });
                JOptionPane.showMessageDialog(frm, agregarMedicoButton);
            }
        }
    }
});

        
        


        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(comboBox);
        panel.add(mensajeLabel);
        panel.add(mensajeLabel2);
        panel.add(mensajeLabel3);
        panel.add(Box.createVerticalStrut(20)); // Espacio en blanco
        panel.add(problemasCedulaButton); // Agregar el botón "problemas con la búsqueda de cedula"
        panel.add(salirButton);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        add(panel);
    }
}