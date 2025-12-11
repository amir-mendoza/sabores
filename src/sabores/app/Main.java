package sabores.app;

import sabores.vista.ConsolaVista;

/**
 * Clase principal del sistema.
 * Inicia la aplicación mostrando el menú principal.
 */
public class Main {
    public static void main(String[] args) {
        ConsolaVista vista = new ConsolaVista();
        vista.mostrarMenuPrincipal();
    }
}
