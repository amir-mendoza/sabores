package sabores.factory;

import sabores.builder.PedidoBuilder;
import sabores.util.IdGenerator;
import sabores.modelo.Pedido;

/**
 * Factory para crear pedidos usando el patrón Builder.
 */
public class PedidoFactory {

    public static Pedido crearPedido() {
        String id = IdGenerator.getInstance().nextId("PED");
        return new Pedido(id); // usamos el constructor que recibe String id
    }
}
