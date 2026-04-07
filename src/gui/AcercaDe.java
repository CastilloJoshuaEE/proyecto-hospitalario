package gui;
import javax.swing.*;
import java.awt.*;

/**
 * Clase que representa una ventana de diálogo "Acerca de" para mostrar información sobre los autores y detalles del programa.
 * Esta ventana se utiliza para proporcionar información sobre la aplicación y los desarrolladores.
 * Extiende de JDialog y muestra los nombres, apellidos y detalles de los autores.
 */
public class AcercaDe extends JDialog {
    
    /**
     * Constructor de la clase que crea una ventana de diálogo "Acerca de" con la información proporcionada.
     * @param parent El JFrame principal que se utiliza como padre de esta ventana de diálogo.
     */
    public AcercaDe(JFrame parent) {
        super(parent, "Acerca de", true);
        setLayout(new BorderLayout());

        JPanel infoPanel = new JPanel(new GridLayout(0, 1));
        infoPanel.add(new JLabel("Autores:"));

        infoPanel.add(new JLabel("1. Nombre: Luis Diego"));
        infoPanel.add(new JLabel("   Apellidos: Morejón Salavarria"));
        infoPanel.add(new JLabel("   Paralelo: SOF-S-VE-2-8-VAN-20"));
        infoPanel.add(new JLabel("   Materia de: Programación Orientada a objetos\n"));
        infoPanel.add(new JLabel("2. Nombre: Joshúa Javier"));
        infoPanel.add(new JLabel("   Apellidos: Castillo Merejildo"));
        infoPanel.add(new JLabel("   Paralelo: SOF-S-VE-2-8-VAN-20"));
        infoPanel.add(new JLabel("   Materia de: Programación Orientada a Objetos"));
        add(infoPanel, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(parent);
    }
}
