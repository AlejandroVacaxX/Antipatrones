package duplicate_code;

public class ReporteVentas {

    public void imprimirReporteMensual(String vendedor, double ventas) {
        System.out.println("=== Reporte Mensual ===");
        System.out.println("Vendedor: " + vendedor);
        System.out.println("Total de ventas: $" + ventas);
        System.out.println("Comisión: $" + (ventas * 0.10));
        System.out.println("========================");
    }

    public void imprimirReporteAnual(String vendedor, double ventas) {
        System.out.println("=== Reporte Anual ===");
        System.out.println("Vendedor: " + vendedor);
        System.out.println("Total de ventas: $" + ventas);
        System.out.println("Comisión: $" + (ventas * 0.10));
        System.out.println("========================");
    }
}
