package sabores.modelo;

/**
 * Representa un plato del menú del restaurante.
 * Esta clase es parte del MODELO (entidades del dominio).
 */
public class Plato {

    private String nombre;
    private double precio;

    public Plato(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return nombre + " - S/" + precio;
    }
}
