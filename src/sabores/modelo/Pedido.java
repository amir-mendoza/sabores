package sabores.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa un pedido dentro del restaurante.
 * Incluye: id (String), nombreCliente, mesa (objeto Mesa), estado y lineas.
 */
public class Pedido {

    private String id;
    private String nombreCliente;
    private Mesa mesa;
    private List<LineaPedido> items;
    private EstadoPedido estado;

    public Pedido(String id) {
        this.id = id;
        this.items = new ArrayList<>();
        // Estado inicial ahora es NUEVO (según el PDF)
        this.estado = EstadoPedido.NUEVO;
    }

    // setters y getters
    public String getId() { return id; }
    public String getNombreCliente() { return nombreCliente; }
    public void setNombreCliente(String nombreCliente) { this.nombreCliente = nombreCliente; }
    public Mesa getMesa() { return mesa; }
    public void setMesa(Mesa mesa) { this.mesa = mesa; }
    public EstadoPedido getEstado() { return estado; }
    public void setEstado(EstadoPedido estado) { this.estado = estado; }
    public List<LineaPedido> getItems() { return items; }

    public void agregarItem(LineaPedido item) {
        this.items.add(item);
    }

    public double getTotal() {
        return items.stream().mapToDouble(LineaPedido::getSubtotal).sum();
    }

    /**
     * Devuelve una cadena con el detalle de los platos del pedido.
     */
    public String getDetalle() {
        if (items.isEmpty()) return "(sin items)";
        StringBuilder sb = new StringBuilder();
        for (LineaPedido lp : items) {
            sb.append(lp.toString()).append("; ");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        String mesaInfo = (mesa != null) ? "Mesa " + mesa.getNumero() : "Sin mesa";
        return String.format("ID: %s | Cliente: %s | %s | Estado: %s | Total: S/%.2f | Items: %s",
                id,
                (nombreCliente != null ? nombreCliente : "N/A"),
                mesaInfo,
                estado,
                getTotal(),
                getDetalle());
    }
}
