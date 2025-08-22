package god_object.ejercicio;

import java.util.ArrayList;
import java.util.List;

public class GoConversacion {
    private List<String> mensajesRecibidos = new ArrayList<>();
    private 
    List<String> mensajesEnviados = new ArrayList<>();
    
    public void mostrarConversaciones() {
        System.out.println("Mensajes enviados:");
        for (String m : mensajesEnviados) {
            System.out.println(m);
        }

        System.out.println("Mensajes recibidos:");
        for (String m : mensajesRecibidos) {
            System.out.println(m);
        }
    }
}
