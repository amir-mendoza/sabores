package sabores.builder;

import sabores.modelo.LineaPedido;
import sabores.modelo.Pedido;
import sabores.util.IdGenerator;

/**
 * Implementa el patrón Builder para construir pedidos paso a paso.
 */
public class PedidoBuilder {

    private Pedido pedido;

    /**
     * Inicia un nuevo pedido con un ID generado automáticamente (formato: PED-1, PED-2, ...).
     */
    public PedidoBuilder iniciarPedido() {
        String id = IdGenerator.getInstance().nextId("PED");
        this.pedido = new Pedido(id);
        return this;
    }

    /**
     * Agrega un item al pedido.
     */
    public PedidoBuilder agregarItem(LineaPedido item) {
        this.pedido.agregarItem(item);
        return this;
    }

    /**
     * Devuelve el pedido final construido.
     */
    public Pedido build() {
        return this.pedido;
    }
}
