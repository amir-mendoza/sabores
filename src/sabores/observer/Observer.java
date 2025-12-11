package sabores.observer;

import sabores.modelo.Pedido;

/**
 * Interfaz Observer: implementan los observadores que reaccionan a cambios de un Pedido.
 */
public interface Observer {
    void actualizar(Pedido pedido);
}
