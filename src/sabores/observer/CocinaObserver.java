package sabores.observer;

import sabores.modelo.Pedido;

/**
 * Observador que representa a la cocina.
 * Al recibir actualización, imprime notificación simple.
 */
public class CocinaObserver implements Observer {

    @Override
    public void actualizar(Pedido pedido) {
        System.out.println("[NOTIFICACIÓN - COCINA] Pedido " + pedido.getId()
                + " ahora está en estado: " + pedido.getEstado()
                + " | Mesa: " + (pedido.getMesa() != null ? pedido.getMesa().getNumero() : "N/A"));
    }
}
