package sabores.observer;

import sabores.modelo.Pedido;

/**
 * Observador que representa notificación al cliente.
 */
public class ClienteObserver implements Observer {

    @Override
    public void actualizar(Pedido pedido) {
        // Mensaje pensado para el cliente (simulado por consola)
        System.out.println("[NOTIFICACIÓN - CLIENTE] Hola "
                + (pedido.getNombreCliente() != null ? pedido.getNombreCliente() : "cliente")
                + ", su pedido " + pedido.getId() + " está: " + pedido.getEstado());
    }
}
