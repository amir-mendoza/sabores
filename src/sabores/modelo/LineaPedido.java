package sabores.modelo;

/**
 * Representa un ítem dentro de un pedido.
 * Tiene un plato asociado, la cantidad solicitada
 * y calcula el subtotal.
 */
public class LineaPedido {

    private Plato plato;
    private int cantidad;

    public LineaPedido(Plato plato, int cantidad) {
        this.plato = plato;
        this.cantidad = cantidad;
    }

    public Plato getPlato() {
        return plato;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getSubtotal() {
        return plato.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return plato.getNombre() + " x" + cantidad + " = S/" + getSubtotal();
    }
}
