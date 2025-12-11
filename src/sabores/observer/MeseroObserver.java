package sabores.observer;

import sabores.modelo.Pedido;

/**
 * Observador que representa al mesero.
 */
public class MeseroObserver implements Observer {

    @Override
    public void actualizar(Pedido pedido) {
        System.out.println("[NOTIFICACIÓN - MESERO] Pedido " + pedido.getId()
                + " | Cliente: " + (pedido.getNombreCliente() != null ? pedido.getNombreCliente() : "N/A")
                + " | Estado: " + pedido.getEstado());
    }
}
