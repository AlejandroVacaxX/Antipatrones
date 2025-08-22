package god_object.ejercicio;

public class GOEjercicio {
    // Usa MensajeriaApp para enviar mensajes en el main
    public static void main(String[] args) {
     
        GoContactos contacto = new GoContactos();
        GoMensajes mensaje = new GoMensajes(contacto);
        GoConversacion conversacion = new GoConversacion();
        
        // Agregar contactos
        contacto.agregarContacto("contacto1");
        contacto.agregarContacto("contacto2");
        
        // Enviar mensajes
        mensaje.enviarMensaje("contacto1", "Hola, ¿cómo estás?");
        mensaje.enviarMensaje("contacto2", "¿Te gustaría salir hoy?");
        
        // Recibir mensajes
        mensaje.recibirMensaje("contacto1", "¡Hola! Estoy bien, gracias.");
        
        // Mostrar conversaciones
        conversacion.mostrarConversaciones();
    }

}
