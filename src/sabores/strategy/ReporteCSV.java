package sabores.strategy;

import sabores.modelo.Pedido;
import java.util.List;

/**
 * Estrategia de reporte en formato CSV.
 */
public class ReporteCSV implements ReporteStrategy {

    @Override
    public void exportar(List<Pedido> pedidos) {
        System.out.println("\n=== EXPORTANDO REPORTE EN CSV ===");

        for (Pedido p : pedidos) {
            System.out.println(
                    p.getId() + ";" +
                            p.getNombreCliente() + ";" +
                            p.getMesa().getNumero() + ";" +
                            p.getEstado() + ";" +
                            p.getTotal()
            );
        }

        System.out.println("[CSV] Reporte generado correctamente.\n");
    }
}
