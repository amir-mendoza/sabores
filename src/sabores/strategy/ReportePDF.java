package sabores.strategy;

import sabores.modelo.Pedido;
import java.util.List;

/**
 * Estrategia de reporte en formato PDF.
 */
public class ReportePDF implements ReporteStrategy {

    @Override
    public void exportar(List<Pedido> pedidos) {
        System.out.println("\n=== EXPORTANDO REPORTE EN PDF ===");

        for (Pedido p : pedidos) {
            System.out.println(p);
        }

        System.out.println("[PDF] Reporte generado correctamente.\n");
    }
}
