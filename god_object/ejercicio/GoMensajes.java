package god_object.ejercicio;

import java.util.ArrayList;
import java.util.List;

public class GoMensajes {
    private final List<String> mensajesEnviados = new ArrayList<>();
    private final List<String> mensajesRecibidos = new ArrayList<>();
    private GoContactos contactos;

    public GoMensajes(GoContactos contactos) {
        this.contactos = contactos;
    }
    

    public void enviarMensaje(String destinatario, String mensaje) {
        if (!this.contactos.existeContacto(mensaje)) {
            System.out.println("No se puede enviar mensaje. El contacto no existe.");
            return;
        }
        mensajesEnviados.add("Para " + destinatario + ": " + mensaje);
        System.out.println("Mensaje enviado a " + destinatario);
    }

    public void recibirMensaje(String remitente, String mensaje) {
        mensajesRecibidos.add("De " + remitente + ": " + mensaje);
    }
}
