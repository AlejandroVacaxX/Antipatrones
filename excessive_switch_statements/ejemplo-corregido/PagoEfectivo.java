package excessive_switch_statements.ejemplo_corregido;
public class PagoEfectivo implements MetodoPago {
    public void procesar(double monto) {
        System.out.println("Procesando pago en efectivo: $" + monto);
    }
}
