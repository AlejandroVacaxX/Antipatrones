package god_object.ejercicio;

import java.util.ArrayList;
import java.util.List;

public class GoContactos {
    private final List<String> contactos = new ArrayList<>();
    
    public void agregarContacto(String contacto) {
        contactos.add(contacto);
    }

    public void removerContacto(String contacto) {
        contactos.remove(contacto);
    }
    public Boolean existeContacto(String contacto){
        return contacto.contains(contacto);
    }

   
    
}
