package excessive_switch_statements.ejemplo_corregido;

public class ProcesadorPagos {
    public void procesarPago(MetodoPago metodo, double monto) {
        metodo.procesar(monto);
    }
}
