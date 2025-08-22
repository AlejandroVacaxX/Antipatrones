package god_object.ejemplo;
import java.util.ArrayList;
import java.util.List;
//objeto de Dios
//una sola clase ejecuta muchas acciones
public class Sistema {
    private String nombreUsuario;
    private String contraseña;
    private final List<String> productos = new ArrayList<>();
    private final List<String> transacciones = new ArrayList<>();

    public void login(String usuario, String pass) {
        this.nombreUsuario = usuario;
        this.contraseña = pass;
        System.out.println("Usuario autenticado");
    }

    public void agregarProducto(String producto) {
        productos.add(producto);
    }

    public void procesarCompra(String producto) {
        if (productos.contains(producto)) {
            transacciones.add("Compra: " + producto);
            System.out.println("Compra realizada");
        }
    }

    public void mostrarHistorial() {
        for (String t : transacciones) {
            System.out.println(t);
        }
    }

    public String getContraseña() {
        return contraseña;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }
    
}
