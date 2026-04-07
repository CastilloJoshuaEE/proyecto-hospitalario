import Recursos.ListasObjetos;
import gui.FrmSistema;

/**
 * La clase FrmPrincipal es la clase principal que contiene el método main para iniciar la aplicación.
 * 
 * @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
 * @version POO 2023
 * @since 18 de Agosto del 2023 a las  : 30 a.m.
 */ 
public class FrmPrincipal {
    /**
     * El método main es el punto de entrada para la aplicación.
     *
     * @param args Los argumentos de la línea de comandos (no se utilizan en esta aplicación).
     */
    public static void main(String args[]) {
            ListasObjetos gestor = new ListasObjetos();
            
            FrmSistema frmSistema = new FrmSistema(gestor);             
            frmSistema.setVisible(true);   
            
    }
}

