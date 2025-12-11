package sabores.strategy;

import java.util.List;
import sabores.modelo.Pedido;

/**
 * Estrategia de exportación de reportes.
 * Permite cambiar el formato PDF, Excel o CSV en tiempo de ejecución.
 */
public interface ReporteStrategy {
    void exportar(List<Pedido> pedidos);
}
