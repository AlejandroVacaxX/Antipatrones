package excessive_switch_statements.ejemplo_corregido;
public class PagoTarjeta implements MetodoPago {
    public void procesar(double monto) {
        System.out.println("Procesando pago con tarjeta: $" + monto);
    }
}
