package sabores.service;

import sabores.modelo.Pedido;
import sabores.modelo.EstadoPedido;
import sabores.observer.Observer;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio que gestiona los pedidos y actúa como Subject para los Observers.
 */
public class PedidoService {

    private List<Pedido> pedidos = new ArrayList<>();

    // lista de observadores
    private List<Observer> observers = new ArrayList<>();

    public void registrarPedido(Pedido pedido) {
        pedidos.add(pedido);
        // opcional: notificar creación si quisieras
    }

    public List<Pedido> obtenerPedidos() {
        return pedidos;
    }

    public void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }
        pedidos.forEach(p -> System.out.println(p));
    }

    /**
     * Consideramos "pendientes" los pedidos cuyo estado es NUEVO.
     */
    public List<Pedido> obtenerPedidosPendientes() {
        return pedidos.stream()
                .filter(p -> p.getEstado() == EstadoPedido.NUEVO)
                .collect(Collectors.toList());
    }

    public Pedido buscarPedidoPorId(String id) {
        return pedidos.stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Cambia el estado de un pedido (transición simple) y notifica a observadores.
     * Transiciones: NUEVO -> EN_PREPARACION -> LISTO -> ENTREGADO
     * Retorna true si hubo cambio.
     */
    public boolean atenderPedido(String id) {
        Pedido p = buscarPedidoPorId(id);
        if (p == null) return false;

        boolean changed = false;
        if (p.getEstado() == EstadoPedido.NUEVO) {
            p.setEstado(EstadoPedido.EN_PREPARACION);
            changed = true;
        } else if (p.getEstado() == EstadoPedido.EN_PREPARACION) {
            p.setEstado(EstadoPedido.LISTO);
            changed = true;
        } else if (p.getEstado() == EstadoPedido.LISTO) {
            p.setEstado(EstadoPedido.ENTREGADO);
            changed = true;
        }

        if (changed) {
            // notificar a todos los observers pasando el pedido
            notificarObservers(p);
        }
        return changed;
    }

    /**
     * Marca un pedido como PAGADO (última transición) y notifica.
     * Se puede llamar sobre un pedido ENTREGADO para completarlo.
     */
    public boolean pagarPedido(String id) {
        Pedido p = buscarPedidoPorId(id);
        if (p == null) return false;

        // Solo permitimos pasar a PAGADO si está ENTREGADO (flujo típico).
        if (p.getEstado() == EstadoPedido.ENTREGADO) {
            p.setEstado(EstadoPedido.PAGADO);
            notificarObservers(p);
            return true;
        }

        // Si quieres permitir pagar directamente en otro estado, ajusta aquí.
        return false;
    }

    /* === Métodos de Observer management === */

    public void registrarObserver(Observer o) {
        if (o != null && !observers.contains(o)) observers.add(o);
    }

    public void eliminarObserver(Observer o) {
        observers.remove(o);
    }

    public void notificarObservers(Pedido pedido) {
        for (Observer o : observers) {
            try {
                o.actualizar(pedido);
            } catch (Exception ex) {
                // atrapar errores para que un observer no detenga a los demás
                System.err.println("Error notificando observer: " + ex.getMessage());
            }
        }
    }
}
