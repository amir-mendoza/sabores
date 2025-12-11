package sabores.factory;

import sabores.modelo.Plato;

/**
 * Factory para crear platos predefinidos del menú.
 * Aplica el patrón Factory Method.
 */
public class PlatoFactory {

    public static Plato crearPlato(String tipo) {

        switch (tipo.toLowerCase()) {
            case "pollo":
                return new Plato("Pollo a la brasa", 25.0);
            case "ceviche":
                return new Plato("Ceviche clásico", 22.0);
            case "arroz":
                return new Plato("Arroz con mariscos", 18.0);
            case "lomo":
                return new Plato("Lomo saltado", 20.0);
            default:
                return null;
        }
    }
}
