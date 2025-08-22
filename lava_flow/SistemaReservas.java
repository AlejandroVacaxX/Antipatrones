package lava_flow;

public class SistemaReservas {

    public void procesarReserva(String cliente, String fecha) {
        System.out.println("Procesando reserva para " + cliente + " el día " + fecha);

        if (cliente.startsWith("VIP")) {
            // Este bloque era para clientes VIP con beneficios especiales, pero ya no se usa...
            // Nadie se atreve a borrarlo
            
            aplicarBeneficiosVIP(cliente);
        }

        // Este método tampoco se llama nunca, pero sigue aquí desde hace años
        verificarCuponesAntiguos(cliente);

        System.out.println("Reserva completada.");
    }

    private void aplicarBeneficiosVIP(String cliente) {
        // Este código nunca se ejecuta porque VIPs ya no existen, pero nadie lo ha eliminado
        System.out.println("Aplicando beneficios VIP a " + cliente);
    }

    private void verificarCuponesAntiguos(String cliente) {
        // Código que supuestamente verifica cupones, pero no está conectado a nada
        System.out.println("Verificando cupones antiguos para " + cliente);
        // Llamadas a sistemas antiguos eliminados
    }
}

