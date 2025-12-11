package sabores.vista;

import sabores.controlador.RestauranteControlador;

import java.util.Scanner;

/**
 * Vista de consola con menú completo, incluyendo PROTOTYPE.
 */
public class ConsolaVista {

    private RestauranteControlador controlador = new RestauranteControlador();
    private Scanner scanner = new Scanner(System.in);

    public void mostrarMenuPrincipal() {
        int opcion;

        do {
            System.out.println("\n===== SABORES DEL SOL =====");
            System.out.println("1. Registrar pedido");
            System.out.println("2. Listar pedidos");
            System.out.println("3. Listar pedidos pendientes");
            System.out.println("4. Atender pedido (avanzar estado)");
            System.out.println("5. Marcar pedido como pagado");
            System.out.println("6. Exportar reportes");
            System.out.println("7. Crear pedido desde un menú / prototipo");
            System.out.println("8. Salir");
            System.out.print("Seleccione opción: ");

            opcion = Integer.parseInt(scanner.nextLine());

            switch (opcion) {
                case 1:
                    controlador.registrarPedido();
                    break;
                case 2:
                    controlador.listarPedidos();
                    break;
                case 3:
                    controlador.listarPedidosPendientes();
                    break;
                case 4:
                    controlador.atenderPedido();
                    break;
                case 5:
                    controlador.pagarPedido();
                    break;
                case 6:
                    controlador.exportarReporte();
                    break;
                case 7:
                    controlador.crearPedidoDesdePrototipo();
                    break;
                case 8:
                    System.out.println("Cerrando sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 8);
    }
}
