package excessive_switch_statements;

public class ProcesadorPagos {
    public void procesarPago(String metodo, double monto) {
        switch (metodo) {
            case "tarjeta":
                System.out.println("Procesando pago con tarjeta: $" + monto);
                // lógica de tarjeta...
                break;
            case "paypal":
                System.out.println("Procesando pago con PayPal: $" + monto);
                // lógica de PayPal...
                break;
            case "efectivo":
                System.out.println("Procesando pago en efectivo: $" + monto);
                // lógica de efectivo...
                break;
            default:
                System.out.println("Método de pago no soportado");
        }
    }
}
