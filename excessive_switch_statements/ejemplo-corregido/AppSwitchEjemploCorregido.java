package excessive_switch_statements.ejemplo_corregido;

import excessive_switch_statements.ProcesadorPagos;

public class AppSwitchEjemploCorregido {
    public static void main(String[] args) {
        ProcesadorPagos procesador = new ProcesadorPagos();
        MetodoPago metodo = new PagoPaypal(); // se puede cambiar por PagoTarjeta o PagoEfectivo
        procesador.procesarPago(metodo, 150.00);
    }
}
