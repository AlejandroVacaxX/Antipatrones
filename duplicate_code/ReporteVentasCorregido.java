package duplicate_code;

public class ReporteVentasCorregido  {

    public void imprimirReporteMensual(String vendedor, double ventas) {
        imprimirReporte("Mensual", vendedor, ventas);
    }

    public void imprimirReporteAnual(String vendedor, double ventas) {
        imprimirReporte("Anual", vendedor, ventas);
    }

    private void imprimirReporte(String tipo, String vendedor, double ventas) {
        System.out.println("=== Reporte " + tipo + " ===");
        System.out.println("Vendedor: " + vendedor);
        System.out.println("Total de ventas: $" + ventas);
        System.out.println("Comisión: $" + calcularComision(ventas));
        System.out.println("========================");
    }

    private double calcularComision(double ventas) {
        return ventas * 0.10;
    }
}

