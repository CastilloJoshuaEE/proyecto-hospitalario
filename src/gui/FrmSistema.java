package gui;
import Recursos.ListasObjetos;
import Recursos.Serializacion;
import java.awt.BorderLayout;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JMenuItem;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JDesktopPane;
import javax.swing.JOptionPane;

/**
 * Clase principal que representa la interfaz gráfica del sistema. Esta clase crea y administra la ventana principal del programa, 
 * que incluye menús, opciones y el escritorio personalizado.
 *
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 18 de Agosto del 2023 a las  : 30 a.m.
 */ 
public class FrmSistema extends JFrame{
    ListasObjetos gestor = new ListasObjetos();
    private DesktopPersonalizado desktop;
    private JPanel contentPane;
    private FrmSistema frm;
    private JMenuBar barra;
    private JMenu mnArchivo;
    private JMenu mnNuevo;
    private JMenu mnMantenimiento;
    private JMenu mnReportes;
    private JMenu mnListas;
    private JMenu mnEditarDatos;
    private JMenu mnAcerca;
   // private JMenu mnBuscar;
    private JMenu mnAyuda;
    private JMenu mniConsulta;
    private JMenu mnActulizarDatos;
    private JMenu mnAgregarTelefono;
    private JMenu mniListarTelefonos;
    private JMenu mnRegistro;
    private JMenuItem mniBuscadorIdHistorial;
    private JMenuItem mniNuevoMedico;
    private JMenuItem mniNuevoPaciente;
    private JMenuItem mniNuevaConsulta;
    private JMenuItem mniActualizarMedico;
    private JMenuItem mniActualizarPaciente;
    private JMenuItem mniListaMedico;
    private JMenuItem mniListaPaciente;
    private JMenuItem mniListaConsulta;
    private JMenuItem mniLstaTelefonoPaciente;
    private JMenuItem mniLstaTelefonoMedico;
    private JMenuItem mniAgregarTelefonoMedico;
    private JMenuItem mniAgregarTelefonoPaciente;
    private JMenuItem mniSalir;
    private JMenuItem mniGuardar;
    private JMenuItem mniRecuperar;
    private JMenuItem mniAutores;
    private JMenuItem mniObjetivo;
    private JMenuItem mniListadoErrores;
    
    /**
     * Constructor de la clase FrmSistema que inicializa la interfaz gráfica y configura los menús y opciones.
     *
     * @param gestor El objeto ListasObjetos que se utilizará para gestionar las listas de datos.
     */
    public FrmSistema(ListasObjetos gestor){
        super("Sistema");
        this.gestor = gestor;
        
        initComponets();
        setIconImage(getIconImage());  
    }
    
    /**
     * Devuelve la imagen del icono que se utilizará para la ventana principal.
     *
     * @return La imagen del icono.
     */
    @Override
    public final Image getIconImage() {
        Image iconImage = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("Recursos/Logo.png"));
        return iconImage;
    }

    /**
     * Inicializa y configura los componentes de la interfaz gráfica.
     */
    private void initComponets(){
        setSize(700,700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        contentPane = new JPanel(new BorderLayout());
        setContentPane(contentPane);
        barra = new JMenuBar();
        setJMenuBar(barra);
        desktop = new DesktopPersonalizado();
        
        contentPane.add(desktop);
        //Barra de Menu
        mnArchivo = new JMenu("Archivo");
        mnReportes = new JMenu("Reportes");
        mnMantenimiento = new JMenu("Mantenimiento");
        barra.add(mnArchivo);
        barra.add(mnMantenimiento);
        barra.add(mnReportes);          
        mnRegistro = new JMenu("Registro");
        barra.add(mnRegistro);
        
        //Registro
        mnNuevo = new JMenu("Nuevo");
        mniNuevoPaciente = new JMenuItem("Paciente");
        mniNuevoMedico = new JMenuItem("Medico");
        mniNuevoPaciente = new JMenuItem("Paciente");
        mnNuevo.add(mniNuevoPaciente);
        mnNuevo.add(mniNuevoMedico);
        mnRegistro.add(mnNuevo);

        //Archivo
        mniSalir = new JMenuItem("Salir");
        mnArchivo.add(mniSalir);
        mniGuardar = new JMenuItem("Guardar");
        mniRecuperar = new JMenuItem("Recuperar");
        mnArchivo.add(mniGuardar);
        mnArchivo.add(mniRecuperar);
    
        //Mantenimiento
        mnEditarDatos = new JMenu("Actualizar");
        mnActulizarDatos = new JMenu("Actualizar Datos");
        mniActualizarMedico = new JMenuItem("Actualizar Medico");
        mniActualizarPaciente = new JMenuItem("Actualizar Paciente");
        mnAgregarTelefono = new JMenu("Agregar Telefono");
        mniAgregarTelefonoMedico = new JMenuItem("Medico");
        mniAgregarTelefonoPaciente = new JMenuItem("Paciente");
        mnMantenimiento.add(mnEditarDatos);
        mnEditarDatos.add(mnActulizarDatos);
        mnEditarDatos.add(mnAgregarTelefono);
        mnActulizarDatos.add(mniActualizarMedico);
        mnActulizarDatos.add(mniActualizarPaciente);
        mnAgregarTelefono.add(mniAgregarTelefonoMedico);
        mnAgregarTelefono.add(mniAgregarTelefonoPaciente);
        
        //Reportes
        mnListas = new JMenu("Listas");
        mniListaMedico = new JMenuItem("Listado de Medicos");
        mniListaPaciente = new JMenuItem("Listado de Pacientes");
        mniListarTelefonos = new JMenu("Listado de Telefonos");
        mnReportes.add(mnListas);
        mnListas.add(mniListaMedico);
        mnListas.add(mniListaPaciente);
        mnListas.add(mniListarTelefonos);
        mniLstaTelefonoPaciente = new JMenuItem("Listado de telefonos Paciente");
        mniLstaTelefonoMedico = new JMenuItem("listado de telefonos Médico");
        mniListarTelefonos.add(mniLstaTelefonoMedico);
        mniListarTelefonos.add(mniLstaTelefonoPaciente);
        mniListaConsulta = new JMenuItem("Listas de consultas médias");
        mnListas.add(mniListaConsulta);
        
        //Consulta        
        mniConsulta = new JMenu("Consulta médica");
        mniNuevaConsulta = new JMenuItem("Nueva Consulta médica");
        mniBuscadorIdHistorial = new JMenuItem("BuscadorIdHistorial del paciente");
        mniConsulta.add(mniBuscadorIdHistorial);
        mniConsulta.add(mniNuevaConsulta);
        

        mnAyuda = new JMenu("Ayuda");
        barra.add(mniConsulta);

        barra.add(mnAyuda);
        mniListadoErrores = new JMenuItem("Listado de errores");
        mnAyuda.add(mniListadoErrores);

        mnAcerca = new JMenu("Acerca de");
        barra.add(mnAcerca);
        
        mniAutores = new JMenuItem("Autores");
        mnAcerca.add(mniAutores);
        mniObjetivo = new JMenuItem("Objetivo");
        mnAcerca.add(mniObjetivo);
        mniObjetivo.addActionListener(e -> {
            mostrarObjetivo();
        });

        // Agrega un ActionListener para "Autores"
        mniAutores.addActionListener(e -> {
            AcercaDe acercaDeDialog = new AcercaDe(this);
            acercaDeDialog.setVisible(true);
        });
        

        //Escuchador
        mniSalir.addActionListener(new FrmSistemaListener(this));
        mniNuevoMedico.addActionListener(new FrmSistemaListener(this));
        mniNuevoPaciente.addActionListener(new FrmSistemaListener(this));
        mniNuevaConsulta.addActionListener(new FrmSistemaListener(this));
        mniBuscadorIdHistorial.addActionListener(new FrmSistemaListener(this));
        mniListaConsulta.addActionListener(new FrmSistemaListener(this));
        mniListaPaciente.addActionListener(new FrmSistemaListener(this));
        mniListaMedico.addActionListener(new FrmSistemaListener(this));
        mniActualizarMedico.addActionListener(new FrmSistemaListener(this));
        mniActualizarPaciente.addActionListener(new FrmSistemaListener(this));
        mniLstaTelefonoPaciente.addActionListener(new FrmSistemaListener(this));
        mniLstaTelefonoMedico.addActionListener(new FrmSistemaListener(this));
        mniAgregarTelefonoMedico.addActionListener(new FrmSistemaListener(this));
        mniAgregarTelefonoPaciente.addActionListener(new FrmSistemaListener(this));

        mniListadoErrores.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ListadoDeErrores erroresFrame = new ListadoDeErrores(FrmSistema.this); // Pasa la referencia de FrmSistema

                erroresFrame.setVisible(true);
            }
        });
        
        // Configura el ActionListener para la opción Guardar del menú
        mniGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Serializacion.guardarLista(gestor);
                JOptionPane.showMessageDialog(FrmSistema.this, "Información guardada exitosamente.");
            }
        });
        
        // Configura el ActionListener para la opción Recuperar del menú
        mniRecuperar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ListasObjetos gestorRecuperado = Serializacion.leerLista();
                if (gestorRecuperado != null) {
            // Copia las listas del gestor recuperado al gestor de la clase
            FrmSistema.this.setGestor(gestorRecuperado);
            // Copia otras listas si las tienes en gestorRecuperado
            JOptionPane.showMessageDialog(FrmSistema.this, "Información recuperada exitosamente.");
        } else {
            JOptionPane.showMessageDialog(FrmSistema.this, "No se pudo recuperar la información.");
        }
                
            }
        });
        
        
        
    }
    
    /**
     * Muestra un cuadro de diálogo con el objetivo del sistema.
     */
    private void mostrarObjetivo() {
        // Crea un cuadro de diálogo con el objetivo
        String objetivo = "La gestión de las consultas que se llevan a cabo día a día en un hospital público de la ciudad de Guayaquil permite conocer el total de pacientes que acuden a realizar su chequeo rutinario o por algún problema de salud que presentan. Esta información da lugar a que las autoridades de turno tomen decisiones pertinentes con respecto a las enfermedades más comunes que padecen los ciudadanos. Así mismo, saber si se cuenta con el personal suficiente para dar abasto a la demanda existente.\n\n"
                + "Los sistemas de gestión de hospitales permiten realizar las tareas administrativas de estas instituciones de una forma automática, reduciendo los tiempos de respuestas ante la necesidad de conocer información relevante para la toma de decisiones. Esta información se encuentra almacenada de forma segura en los discos de los servidores que tienen los hospitales, desde donde el sistema software hará las lecturas correspondientes para el procesamiento de los datos y posterior entrega de información.\n\n"
                + "Una correcta gestión de la información de los médicos especialistas que laboran en el hospital, los pacientes que acuden a recibir la atención médica y las consultas que se realizan día a día los pacientes supone un verdadero reto para muchos municipios y gobiernos de una ciudad o país, respectivamente.";

        JOptionPane.showMessageDialog(this, objetivo, "Objetivo", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Retorna el JMenuItem correspondiente a la opción "Salir" del menú.
     * @return El JMenuItem para salir del sistema.
     */
    public JMenuItem getMniSalir() {
        return mniSalir;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Guardar" del menú.
     * @return El JMenuItem para guardar la información del sistema.
     */
    public JMenuItem getMniGuardar() {
        return mniGuardar;
    }

    /**
     * Obtiene el elemento de menú que permite recuperar información guardada.
     * @return El elemento de menú correspondiente a la acción de recuperar información.
     */
    public JMenuItem getMniRecuperar() {
        return mniRecuperar;
    }

    /**
     * Retorna el JDesktopPane que se utiliza como área de trabajo dentro de la interfaz.
     * @return El JDesktopPane de la interfaz.
     */
    public JDesktopPane getDesktop() {
        return desktop;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Nuevo Médico" del menú.
     * @return El JMenuItem para crear un nuevo médico en el sistema.
     */
    public JMenuItem getMniNuevoMedico() {
        return mniNuevoMedico;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Nuevo Paciente" del menú.
     * @return El JMenuItem para crear un nuevo paciente en el sistema.
     */
    public JMenuItem getMniNuevoPaciente() {
        return mniNuevoPaciente;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Nueva Consulta" del menú.
     * @return El JMenuItem para registrar una nueva consulta médica en el sistema.
     */
    public JMenuItem getMniNuevaConsulta() {
        return mniNuevaConsulta;
    }
  
    /**
     * Retorna el JMenuItem correspondiente a la opción "Listado de Médicos" del menú.
     * @return El JMenuItem para mostrar un listado de médicos en el sistema.
     */
    public JMenuItem getMniListaMedico() {
        return mniListaMedico;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Listado de Pacientes" del menú.
     * @return El JMenuItem para mostrar un listado de pacientes en el sistema.
     */
    public JMenuItem getMniListaPaciente() {
        return mniListaPaciente;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Listado de Consultas" del menú.
     * @return El JMenuItem para mostrar un listado de consultas médicas en el sistema.
     */
    public JMenuItem getMniListaConsulta() {
        return mniListaConsulta;
    }
    
    /**
     * Retorna el JMenuItem correspondiente a la opción "Buscador de Historial por ID" del menú.
     * @return El JMenuItem para buscar el historial médico de un paciente por su ID.
     */
    public JMenuItem getMniBuscadorIdHistorial(){
        return mniBuscadorIdHistorial;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Agregar Teléfono" del menú.
     * @return El JMenuItem para agregar un teléfono a un médico o paciente en el sistema.
     */
    public JMenuItem getMniAgregarTelefono() {
        return mnAgregarTelefono;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Actualizar Médico" del menú.
     * @return El JMenuItem para actualizar la información de un médico en el sistema.
     */
    public JMenuItem getMniActualizarMedico() {
        return mniActualizarMedico;
    }
    
    /**
     * Retorna el JMenuItem correspondiente a la opción "Actualizar Paciente" del menú.
     * @return El JMenuItem para actualizar la información de un paciente en el sistema.
     */
    public JMenuItem getMniActualizarPaciente() {
        return mniActualizarPaciente;
    }
    
    /**
     * Retorna el JMenuItem correspondiente a la opción "Listado de Teléfonos de Pacientes" del menú.
     * @return El JMenuItem para mostrar un listado de teléfonos de pacientes en el sistema.
     */
    public JMenuItem getMniListaTelefonosPacientes() {
        return mniLstaTelefonoPaciente;
    }
   
    /**
     * Retorna el JMenuItem correspondiente a la opción "Listado de Teléfonos de Médicos" del menú.
     * @return El JMenuItem para mostrar un listado de teléfonos de médicos en el sistema.
     */
    public JMenuItem getMniListaTelefonosMedico() {
        return mniLstaTelefonoMedico;
    }


    /**
     * Retorna el JMenuItem correspondiente a la opción "Agregar Teléfono a Médico" del menú.
     * @return El JMenuItem para agregar un teléfono a un médico en el sistema.
     */
    public JMenuItem getMniAgregarTelefonoMedico() {
        return mniAgregarTelefonoMedico;
    }

    /**
     * Retorna el JMenuItem correspondiente a la opción "Agregar Teléfono a Paciente" del menú.
     * @return El JMenuItem para agregar un teléfono a un paciente en el sistema.
     */
    public JMenuItem getMniAgregarTelefonoPaciente() {
        return mniAgregarTelefonoPaciente;
    }

    /**
     * Clase interna que personaliza el JDesktopPane y permite dibujar una imagen de fondo.
     */
    public class DesktopPersonalizado extends JDesktopPane{
    private BufferedImage img;
    
    /**
     * Constructor de la clase DesktopPersonalizado.
     * Carga la imagen del recurso "/Recursos/Logo.png" y la almacena para su uso posterior.
     * Si ocurre una excepción durante la carga de la imagen, se imprime la traza del error.
     */
    public DesktopPersonalizado() {
        try {
            img = ImageIO.read(getClass().getResourceAsStream("/Recursos/Logo.png"));
            } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
        @Override

        protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(img, 0, 0,getWidth(),getHeight(), null);
        }
    }

    /**
     * Retorna el objeto ListasObjetos que gestiona las listas en el sistema.
     * @return El objeto ListasObjetos que contiene las listas de médicos, pacientes y consultas.
     */
    public ListasObjetos getGestor() {
        return gestor;
    }

    /**
     * Establece el objeto ListasObjetos que gestiona las listas en el sistema.
     * @param gestor El objeto ListasObjetos que se asignará como gestor de las listas.
     */
    public void setGestor(ListasObjetos gestor) {
        this.gestor = gestor;
    }
    
    
    
    
}



