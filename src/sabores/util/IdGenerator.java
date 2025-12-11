package sabores.util;

/**
 * IdGenerator: Singleton que genera IDs con prefijo.
 * Ejemplo: PED-1, PED-2
 */
public class IdGenerator {

    private static IdGenerator instancia;
    private int contador = 1;

    private IdGenerator() {}

    public static IdGenerator getInstance() {
        if (instancia == null) {
            instancia = new IdGenerator();
        }
        return instancia;
    }

    /**
     * Genera siguiente ID con prefijo especificado.
     */
    public synchronized String nextId(String prefix) {
        String id = prefix + "-" + contador;
        contador++;
        return id;
    }
}
