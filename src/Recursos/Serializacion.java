package Recursos;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
* La clase Serializacion proporciona métodos estáticos para leer y escribir
* instancias de ListasObjetos utilizando serialización. Permite guardar y
* recuperar el estado de las listas de objetos en un archivo.
* 
* @author Morejón Salavarria Diego y Castillo Merejildo Joshúa Javier
* @version POO 2023
* @since 18 de Agosto del 2023 a las  12: 30 a.m.
*/ 
public class Serializacion {
      
    /**
     * Lee una instancia de ListasObjetos almacenada en un archivo.
     *
     * @return La instancia de ListasObjetos leída desde el archivo.
     */ 
    public static ListasObjetos leerLista() {
        ListasObjetos gestor = null;
        try {
            ObjectInputStream objEntrada = 
             new ObjectInputStream(new FileInputStream("./src/ArchivoConsulta.pooyeii"));
            gestor = (ListasObjetos) objEntrada.readObject();
            objEntrada.close();
            System.out.println("Archivo leido");
        } catch (IOException e){e.printStackTrace();} catch (ClassNotFoundException e){e.printStackTrace();}
        return gestor;
    }
    
    /**
     * Guarda una instancia de ListasObjetos en un archivo mediante serialización.
     *
     * @param Gestor La instancia de ListasObjetos a ser guardada.
     */
    public static void guardarLista(ListasObjetos Gestor) {
        try {			
            ObjectOutputStream objSalida = 
             new ObjectOutputStream(new FileOutputStream("./src/ArchivoConsulta.pooyeii"));
            objSalida.writeObject(Gestor);
            objSalida.close();
            System.out.println("Archivo guardado");
        } catch (IOException e) {e.printStackTrace();}
    }

}