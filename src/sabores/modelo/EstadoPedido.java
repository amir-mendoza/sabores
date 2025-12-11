package sabores.modelo;

/**
 * Estados posibles del ciclo de vida de un pedido.
 * Ciclo completo: NUEVO -> EN_PREPARACION -> LISTO -> ENTREGADO -> PAGADO
 */
public enum EstadoPedido {
    NUEVO,
    EN_PREPARACION,
    LISTO,
    ENTREGADO,
    PAGADO
}
