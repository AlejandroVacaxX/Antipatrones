package long_method;

import java.util.List;

public class Facturador {
    public void generarFactura(String cliente, List<Double> productos, double descuento) {
        System.out.println("Factura para: " + cliente);

        double subtotal = 0.0;
        for (double precio : productos) {
            subtotal += precio;
        }

        System.out.println("Subtotal: $" + subtotal);

        double montoDescuento = subtotal * descuento;
        System.out.println("Descuento: $" + montoDescuento);

        double total = subtotal - montoDescuento;
        System.out.println("Total: $" + total);

        System.out.println("------ Detalle ------");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println("Producto " + (i + 1) + ": $" + productos.get(i));
        }

        System.out.println("Fecha: " + java.time.LocalDate.now());
        System.out.println("---------------------");
    }
}
