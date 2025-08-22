package god_object.ejemplo;

public class GOEjemplo {
    public static void main(String[] args) {
        Sistema sistema = new Sistema();
        
        // Autenticación
        sistema.login("usuario1", "contraseña123");
        
        // Agregar productos
        sistema.agregarProducto("Producto A");
        sistema.agregarProducto("Producto B");
        
        // Procesar compra
        sistema.procesarCompra("Producto A");
        
        // Mostrar historial de transacciones
        sistema.mostrarHistorial();
    }
}
