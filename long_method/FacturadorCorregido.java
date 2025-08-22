package long_method;

import java.util.List;

public class FacturadorCorregido {

    public void generarFactura(String cliente, List<Double> productos, double porcentajeDescuento) {
        System.out.println("Factura para: " + cliente);

        double subtotal = calcularSubtotal(productos);
        double descuento = calcularDescuento(subtotal, porcentajeDescuento);
        double total = subtotal - descuento;

        imprimirTotales(subtotal, descuento, total);
        imprimirDetalle(productos);
        imprimirFecha();
    }

    private double calcularSubtotal(List<Double> productos) {
        double subtotal = 0.0;
        for (double precio : productos) {
            subtotal += precio;
        }
        return subtotal;
    }

    private double calcularDescuento(double subtotal, double porcentaje) {
        return subtotal * porcentaje;
    }

    private void imprimirTotales(double subtotal, double descuento, double total) {
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento: $" + descuento);
        System.out.println("Total: $" + total);
    }

    private void imprimirDetalle(List<Double> productos) {
        System.out.println("------ Detalle ------");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println("Producto " + (i + 1) + ": $" + productos.get(i));
        }
    }

    private void imprimirFecha() {
        System.out.println("Fecha: " + java.time.LocalDate.now());
        System.out.println("---------------------");
    }
}
