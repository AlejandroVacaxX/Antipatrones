package excessive_switch_statements.ejemplo_corregido;
public class PagoPaypal implements MetodoPago {
    public void procesar(double monto) {
        System.out.println("Procesando pago con PayPal: $" + monto);
    }
}
