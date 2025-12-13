package sabores.controlador;

import sabores.factory.PedidoFactory;
import sabores.factory.PlatoFactory;
import sabores.modelo.LineaPedido;
import sabores.modelo.Mesa;
import sabores.modelo.Pedido;

import sabores.observer.CocinaObserver;
import sabores.observer.MeseroObserver;
import sabores.observer.ClienteObserver;

import sabores.service.PedidoService;

// STRATEGY para exportación
import sabores.strategy.GeneradorReportes;
import sabores.strategy.ReportePDF;
import sabores.strategy.ReporteExcel;
import sabores.strategy.ReporteCSV;

// PROTOTYPE
import sabores.prototype.GestorPrototipos;
import sabores.prototype.MenuPrototype;
import sabores.prototype.MenuDelDia;
import sabores.prototype.ComboMarino;

import java.util.List;
import java.util.Scanner;

/* Controlador GRASP: coordina registro, listado y atención de pedidos.*/
public class RestauranteControlador {

    private PedidoService pedidoService = new PedidoService();
    private Scanner scanner = new Scanner(System.in);

    // Constructor: registramos observers y prototipos
    public RestauranteControlador() {
        // OBSERVER
        pedidoService.registrarObserver(new CocinaObserver());
        pedidoService.registrarObserver(new MeseroObserver());
        pedidoService.registrarObserver(new ClienteObserver());

        // PROTOTYPES
        registrarPrototipos();
    }

    /**
     * Registrar prototipos para clonado de menús
     */
    private void registrarPrototipos() {

        // Crear platos base usando la factory
        var pollo = PlatoFactory.crearPlato("pollo");
        var ceviche = PlatoFactory.crearPlato("ceviche");
        var arroz = PlatoFactory.crearPlato("arroz");

        // Registrar Menú del día
        GestorPrototipos.registrarPrototipo(
                "menu-del-dia",
                new MenuDelDia(List.of(pollo, arroz, ceviche))
        );

        // Registrar Combo Marino
        GestorPrototipos.registrarPrototipo(
                "combo-marino",
                new ComboMarino(List.of(ceviche, arroz))
        );
    }

    /*Registrar pedido manualmente (Factory + Builder + Observer) */
    public void registrarPedido() {
        System.out.println("\n=== REGISTRAR PEDIDO ===");
        // 1. Datos del cliente
        System.out.print("Nombre del cliente: ");
        String nombre = scanner.nextLine();

        System.out.print("Número de mesa: ");
        int numeroMesa = Integer.parseInt(scanner.nextLine());
        Mesa mesa = new Mesa(numeroMesa, 4);

        // 2. Crear pedido usando Factory
        Pedido pedido = PedidoFactory.crearPedido();
        pedido.setNombreCliente(nombre);
        pedido.setMesa(mesa);

        boolean agregarMas = false;

        // 3. Agregar platos al pedido
        do {
            System.out.println("Seleccione un plato:");
            System.out.println("1. Pollo a la brasa");
            System.out.println("2. Ceviche");
            System.out.println("3. Arroz con mariscos");
            System.out.println("4. Lomo saltado");
            System.out.print("Opción: ");
            int opcion = Integer.parseInt(scanner.nextLine());

            String tipoPlato = "";
            switch (opcion) {
                case 1: tipoPlato = "pollo"; break;
                case 2: tipoPlato = "ceviche"; break;
                case 3: tipoPlato = "arroz"; break;
                case 4: tipoPlato = "lomo"; break;
                default:
                    System.out.println("Opción inválida.");
                    continue;
            }

            // Factory Method para crear el plato
            var plato = PlatoFactory.crearPlato(tipoPlato);

            System.out.print("Cantidad: ");
            int cantidad = Integer.parseInt(scanner.nextLine());

            LineaPedido linea = new LineaPedido(plato, cantidad);
            pedido.agregarItem(linea);

            System.out.print("¿Agregar otro plato? (1=Sí / 2=No): ");
            agregarMas = Integer.parseInt(scanner.nextLine()) == 1;

        } while (agregarMas);

        // 4. Registrar pedido en el servicio
        pedidoService.registrarPedido(pedido);
        System.out.println("Pedido registrado correctamente. ID: " + pedido.getId());
    }

    public void listarPedidos() {
        System.out.println("\n=== LISTADO DE PEDIDOS ===");
        pedidoService.listarPedidos();
    }

    public void listarPedidosPendientes() {
        System.out.println("\n=== PEDIDOS PENDIENTES ===");
        var pendientes = pedidoService.obtenerPedidosPendientes();
        if (pendientes.isEmpty()) {
            System.out.println("No hay pedidos pendientes.");
            return;
        }
        pendientes.forEach(System.out::println);
    }

    public void atenderPedido() {
        System.out.print("Ingrese ID del pedido a atender (ej: PED-1): ");
        String id = scanner.nextLine();

        boolean ok = pedidoService.atenderPedido(id);

        if (ok) {
            System.out.println("Cambio de estado aplicado al pedido " + id);
        } else {
            System.out.println("No se pudo atender el pedido.");
        }
    }

    public void pagarPedido() {
        System.out.print("Ingrese ID del pedido a marcar como PAGADO: ");
        String id = scanner.nextLine();

        boolean ok = pedidoService.pagarPedido(id);
        if (ok) {
            System.out.println("Pedido " + id + " marcado como PAGADO.");
        } else {
            System.out.println("No se pudo marcar como pagado.");
        }
    }

    /**
     * Exportar reportes usando STRATEGY
     */
    public void exportarReporte() {
        System.out.println("\n=== EXPORTAR REPORTE ===");
        System.out.println("1. PDF");
        System.out.println("2. Excel");
        System.out.println("3. CSV");
        System.out.print("Seleccione formato: ");
        int formato = Integer.parseInt(scanner.nextLine());

        var pedidos = pedidoService.obtenerPedidos();

        GeneradorReportes generador = new GeneradorReportes();

        switch (formato) {
            case 1:
                generador.setStrategy(new ReportePDF());
                break;
            case 2:
                generador.setStrategy(new ReporteExcel());
                break;
            case 3:
                generador.setStrategy(new ReporteCSV());
                break;
            default:
                System.out.println("Formato inválido.");
                return;
        }

        generador.exportar(pedidos);
    }

    /**
     * CREAR PEDIDO DESDE UN PROTOTIPO (Prototype)
     */
    public void crearPedidoDesdePrototipo() {

        System.out.println("\n=== CREAR PEDIDO DESDE UN MENÚ / COMBO ===");

        // Mostrar prototipos disponibles
        GestorPrototipos.mostrarPrototipos();

        System.out.print("Seleccione el nombre del menú a clonar: ");
        String nombre = scanner.nextLine();

        // Clonar el prototipo
        MenuPrototype prototipo = GestorPrototipos.clonar(nombre);

        if (prototipo == null) {
            System.out.println("No existe un menú registrado con ese nombre.");
            return;
        }

        System.out.println("Se clona el menú: " + prototipo.getNombre());

        // Crear pedido usando la factory
        Pedido pedido = PedidoFactory.crearPedido();

        System.out.print("Nombre del cliente: ");
        String cliente = scanner.nextLine();
        pedido.setNombreCliente(cliente);

        System.out.print("Número de mesa: ");
        int numeroMesa = Integer.parseInt(scanner.nextLine());
        Mesa mesa = new Mesa(numeroMesa, 4);
        pedido.setMesa(mesa);

        // Convertir platos en líneas de pedido
        prototipo.getPlatos().forEach(plato -> {
            LineaPedido linea = new LineaPedido(plato, 1);
            pedido.agregarItem(linea);
        });

        // Registrar pedido
        pedidoService.registrarPedido(pedido);
        System.out.println("Pedido creado desde prototipo correctamente. ID: " + pedido.getId());
    }

}
