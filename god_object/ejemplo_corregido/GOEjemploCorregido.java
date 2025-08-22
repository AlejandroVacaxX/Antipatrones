package god_object.ejemplo_corregido;

public class GOEjemploCorregido {
    public static void main(String[] args) {
        Autenticador autenticador = new Autenticador();
        CatalogoProductos catalogo = new CatalogoProductos();
        GestorTransacciones gestorTransacciones = new GestorTransacciones();

        // Autenticación
        if (autenticador.login("usuario", "contraseña")) {
            // Agregar productos al catálogo
            catalogo.agregarProducto("Producto A");
            catalogo.agregarProducto("Producto B");

            // Procesar compra
            gestorTransacciones.procesarCompra("Producto A", catalogo);

            // Mostrar historial de transacciones
            gestorTransacciones.mostrarHistorial();
        }
    }
}
