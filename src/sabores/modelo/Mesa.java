package sabores.modelo;

/**
 * Representa una mesa dentro del restaurante.
 * Esta clase sirve para asociar un pedido a una mesa,
 * si el caso de uso lo requiere.
 */
public class Mesa {

    private int numero;
    private int capacidad;
    private boolean disponible;

    public Mesa(int numero, int capacidad) {
        this.numero = numero;
        this.capacidad = capacidad;
        this.disponible = true; // por defecto, la mesa está libre
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void ocupar() {
        this.disponible = false;
    }

    public void liberar() {
        this.disponible = true;
    }

    @Override
    public String toString() {
        return "Mesa " + numero + " (capacidad: " + capacidad + ") - "
                + (disponible ? "Disponible" : "Ocupada");
    }
}
