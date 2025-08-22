package god_object.ejemplo_corregido;

import java.util.ArrayList;
import java.util.List;

public class GestorTransacciones {
    private List<String> transacciones = new ArrayList<>();

    public void procesarCompra(String producto, CatalogoProductos catalogo) {
        if (catalogo.existeProducto(producto)) {
            transacciones.add("Compra: " + producto);
            System.out.println("Compra realizada");
        }
    }

    public void mostrarHistorial() {
        for (String t : transacciones) {
            System.out.println(t);
        }
    }
}
