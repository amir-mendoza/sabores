package sabores.prototype;

import java.util.HashMap;
import java.util.Map;

public class GestorPrototipos {

    private static Map<String, MenuPrototype> prototipos = new HashMap<>();

    public static void registrarPrototipo(String nombre, MenuPrototype prototipo) {
        prototipos.put(nombre, prototipo);
    }

    public static MenuPrototype clonar(String nombre) {
        MenuPrototype base = prototipos.get(nombre);
        if (base == null) return null;
        return base.clonar();
    }

    public static void mostrarPrototipos() {
        System.out.println("\n=== MENÚS DISPONIBLES PARA CLONAR ===");
        prototipos.keySet().forEach(System.out::println);
    }
}
