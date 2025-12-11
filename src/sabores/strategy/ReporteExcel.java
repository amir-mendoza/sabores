package sabores.strategy;

import sabores.modelo.Pedido;
import java.util.List;

/**
 * Estrategia de reporte en formato Excel.
 */
public class ReporteExcel implements ReporteStrategy {

    @Override
    public void exportar(List<Pedido> pedidos) {
        System.out.println("\n=== EXPORTANDO REPORTE EN EXCEL ===");

        for (Pedido p : pedidos) {
            System.out.println(p);
        }

        System.out.println("[EXCEL] Reporte generado correctamente.\n");
    }
}
