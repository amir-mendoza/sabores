package sabores.strategy;

import sabores.modelo.Pedido;

import java.util.List;

/**
 * Contexto del patrón Strategy:
 * elige qué estrategia usar (PDF, Excel, CSV).
 */
public class GeneradorReportes {

    private ReporteStrategy strategy;

    public void setStrategy(ReporteStrategy strategy) {
        this.strategy = strategy;
    }

    public void exportar(List<Pedido> pedidos) {
        if (strategy == null) {
            System.out.println("No se ha seleccionado un tipo de reporte.");
            return;
        }
        strategy.exportar(pedidos);
    }
}
