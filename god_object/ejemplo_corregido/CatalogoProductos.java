package god_object.ejemplo_corregido;

import java.util.ArrayList;
import java.util.List;

public class CatalogoProductos {
    private List<String> productos = new ArrayList<>();

    public void agregarProducto(String producto) {
        productos.add(producto);
    }

    public boolean existeProducto(String producto) {
        return productos.contains(producto);
    }
}
