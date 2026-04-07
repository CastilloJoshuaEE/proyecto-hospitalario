package gui;

import clases.Consulta;
import clases.Medico;
import clases.Paciente;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que implementa ActionListener para manejar eventos de la interfaz del sistema.
 * Esta clase controla las acciones realizadas en los elementos de la interfaz gráfica.
 */
public class FrmSistemaListener implements ActionListener{
    private FrmSistema frm;
    private IFrmMedico ifrmMedico;
    private IFrmPaciente ifrmPaciente;
    private IFrmConsulta ifrmConsulta;
    private IFrmBuscadorIdHistorial ifrmBuscadorIdHistorial;
    private IFrmListaMedico ifrmLstMedico;
    private IFrmListaPacientes ifrmlLstPaciente;
    private IFrmListaConsulta ifrmListaConsulta;
    private IFrmBuscadorCedulaPaciente IFrmBCdlP1;
    private IFrmBuscadorCedulaMedico IFrmBCdlM1;
    private IFrmBuscadorCedulaPaciente IFrmBCdlP2;
    private IFrmBuscadorCedulaMedico IFrmBCdlM2;
    private IFrmBuscadorCedulaPaciente IFrmBCdlP3;
    private IFrmBuscadorCedulaMedico IFrmBCdlM3;
    

    /**
     * Constructor que recibe la ventana principal del sistema.
     * @param frm La ventana principal del sistema.
     */
    public FrmSistemaListener(FrmSistema frm){
        this.frm = frm;
    }
    /**
     * Método que se ejecuta cuando ocurre una acción en la interfaz.
     * @param e El evento de acción que se ha producido.
     */
    @Override
    public void actionPerformed(ActionEvent e){
        Object obj = e.getSource();
        if (obj == frm.getMniNuevoMedico()) {
            ifrmMedico = new IFrmMedico(frm.getGestor());
            frm.getDesktop().add(ifrmMedico);
            ifrmMedico.setVisible(true);
        }
        if (obj == frm.getMniNuevoPaciente()) {
            ifrmPaciente = new IFrmPaciente(frm.getGestor());
            frm.getDesktop().add(ifrmPaciente);
            ifrmPaciente.setVisible(true);
        }
        if (obj == frm.getMniNuevaConsulta()) {
            ifrmConsulta = new IFrmConsulta(frm.getGestor());
            frm.getDesktop().add(ifrmConsulta);
            ifrmConsulta.setVisible(true);
        }
        if (obj == frm.getMniBuscadorIdHistorial()) {
            // Pasa las listas de pacientes y consultas al crear la instancia de IFrmBuscadorIdHistorial
            ifrmBuscadorIdHistorial = new IFrmBuscadorIdHistorial(frm.getGestor().getLstPaciente(), frm.getGestor().getLstConsulta(), frm);
            frm.getDesktop().add(ifrmBuscadorIdHistorial);
            ifrmBuscadorIdHistorial.setVisible(true);
        }


        if(obj == frm.getMniListaMedico()){
            ifrmLstMedico = new IFrmListaMedico(frm.getGestor());
            frm.getDesktop().add(ifrmLstMedico); 
            ifrmLstMedico.setVisible(true);
        }
        if(obj == frm.getMniListaPaciente()){
            ifrmlLstPaciente = new IFrmListaPacientes(frm.getGestor());
            frm.getDesktop().add(ifrmlLstPaciente); 
            ifrmlLstPaciente.setVisible(true);
        }
        if(obj == frm.getMniListaConsulta()){
            ifrmListaConsulta = new IFrmListaConsulta(frm.getGestor());
            frm.getDesktop().add(ifrmListaConsulta); 
            ifrmListaConsulta.setVisible(true);
        }
        if(obj == frm.getMniActualizarMedico()){
            IFrmBCdlM1 = new IFrmBuscadorCedulaMedico(frm.getGestor(),frm,1);
            frm.getDesktop().add(IFrmBCdlM1); 
            IFrmBCdlM1.setVisible(true);
        }
        if(obj == frm.getMniActualizarPaciente()){
            IFrmBCdlP1 = new IFrmBuscadorCedulaPaciente (frm.getGestor(),frm,1);
            frm.getDesktop().add(IFrmBCdlP1); 
            IFrmBCdlP1.setVisible(true);
        }
        if(obj == frm.getMniListaTelefonosMedico()){
            IFrmBCdlM2 = new IFrmBuscadorCedulaMedico(frm.getGestor(),frm,2);
            frm.getDesktop().add(IFrmBCdlM2); 
            IFrmBCdlM2.setVisible(true);
        }
        if(obj == frm.getMniListaTelefonosPacientes()){
            IFrmBCdlP2 = new IFrmBuscadorCedulaPaciente (frm.getGestor(),frm,2);
            frm.getDesktop().add(IFrmBCdlP2); 
            IFrmBCdlP2.setVisible(true);
        }
        if(obj == frm.getMniAgregarTelefonoMedico()){
            IFrmBCdlM3 = new IFrmBuscadorCedulaMedico(frm.getGestor(),frm,3);
            frm.getDesktop().add(IFrmBCdlM3); 
            IFrmBCdlM3.setVisible(true);
        }
        if(obj == frm.getMniAgregarTelefonoPaciente()){
            IFrmBCdlP3 = new IFrmBuscadorCedulaPaciente (frm.getGestor(),frm,3);
            frm.getDesktop().add(IFrmBCdlP3); 
            IFrmBCdlP3.setVisible(true);
        }
        
        if(obj == frm.getMniSalir()){
            System.exit(0);
        }

    }
    
}

