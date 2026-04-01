package com.televentas.main;

import com.televentas.models.*;
import com.televentas.services.*;
import com.televentas.utils.Logger;
import java.util.*;

/**
 * Clase principal de la aplicación "TeleVentas".
 * 
 * Sistema completo de gestión de compras a distancia que permite:
 * - Gestionar un inventario de productos
 * - Crear órdenes de compra
 * - Procesar y despachar órdenes
 * - Registrar y gestionar quejas de clientes
 * - Enviar catálogos a clientes suscritos
 * 
 * Estudiante: Juan Camilo Moreno
 */
public class TeleVentasApp {
    private static Scanner scanner;
    private static Inventario inventario;
    private static Correo correo;
    private static GestorOrdenes gestorOrdenes;
    private static GestorQuejas gestorQuejas;
    private static Agente agente;
    private static List<Cliente> clientesRegistrados;

    /**
     * Método principal que inicia la aplicación.
     *
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        inicializarSistema();
        mostrarMenuPrincipal();
        scanner.close();
    }

    /**
     * Inicializa todos los componentes del sistema TeleVentas.
     */
    private static void inicializarSistema() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║        SISTEMA DE TELEVENTAS - INICIANDO            ║");
        System.out.println("╚════════════════════════════════════════════════════╝\n");

        // Inicializar servicios
        inventario = new Inventario();
        correo = new Correo();
        gestorOrdenes = new GestorOrdenes(inventario);
        gestorQuejas = new GestorQuejas(correo);
        clientesRegistrados = new ArrayList<>();

        // Cargar productos iniciales
        cargarProductosIniciales();

        // Crear transportes disponibles
        List<Transporte> transportes = new ArrayList<>();
        transportes.add(new Transporte("TransRápido S.A."));
        transportes.add(new Transporte("LogiExpress"));
        transportes.add(new Transporte("MundoShip"));

        agente = new Agente(gestorOrdenes, transportes);

        Logger.info("Sistema TeleVentas inicializado correctamente");
        System.out.println("\n✓ Sistema listo para usar...\n");
    }

    /**
     * Carga los productos iniciales en el inventario.
     */
    private static void cargarProductosIniciales() {
        inventario.agregar(new Producto("P001", "Televisor 55 pulgadas", 1500.00, 10));
        inventario.agregar(new Producto("P002", "Auriculares Bluetooth", 80.00, 50));
        inventario.agregar(new Producto("P003", "Control Remoto Universal", 25.00, 100));
        inventario.agregar(new Producto("P004", "Soundbar 2.1", 350.00, 15));
        inventario.agregar(new Producto("P005", "Webcam HD 1080p", 120.00, 30));
    }

    /**
     * Muestra el menú principal del sistema.
     */
    private static void mostrarMenuPrincipal() {
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║         MENÚ PRINCIPAL - TELEVENTAS    ║");
            System.out.println("╠════════════════════════════════════════╣");
            System.out.println("║ 1. Registrar cliente                   ║");
            System.out.println("║ 2. Ver catálogo de productos           ║");
            System.out.println("║ 3. Crear orden de compra               ║");
            System.out.println("║ 4. Ver órdenes confirmadas             ║");
            System.out.println("║ 5. Procesar orden (armar y despachar)  ║");
            System.out.println("║ 6. Registrar queja                     ║");
            System.out.println("║ 7. Ver historial de órdenes            ║");
            System.out.println("║ 8. Ver inventario detallado            ║");
            System.out.println("║ 9. Salir                               ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.print("\nSeleccione una opción: ");

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1:
                        registrarCliente();
                        break;
                    case 2:
                        inventario.mostrarCatalogo();
                        break;
                    case 3:
                        crearOrdenCompra();
                        break;
                    case 4:
                        verOrdenesConfirmadas();
                        break;
                    case 5:
                        procesarOrden();
                        break;
                    case 6:
                        registrarQueja();
                        break;
                    case 7:
                        verHistorialOrdenes();
                        break;
                    case 8:
                        verInventarioDetallado();
                        break;
                    case 9:
                        continuar = false;
                        System.out.println("\n✓ Aplicación finalizada. ¡Hasta luego!");
                        break;
                    default:
                        System.out.println("✗ Opción no válida. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("✗ Por favor ingrese un número válido");
                scanner.nextLine(); // Limpiar buffer
            }
        }
    }

    /**
     * Registra un nuevo cliente en el sistema.
     */
    private static void registrarCliente() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        REGISTRAR NUEVO CLIENTE         ║");
        System.out.println("╚════════════════════════════════════════╝");

        System.out.print("\nIngrese nombre completo: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese correo electrónico: ");
        String email = scanner.nextLine();

        Cliente cliente = new Cliente(nombre, email);
        clientesRegistrados.add(cliente);

        System.out.print("¿Desea suscribirse al catálogo? (s/n): ");
        String respuesta = scanner.nextLine();

        if (respuesta.equalsIgnoreCase("s")) {
            cliente.suscribirse();
            correo.enviarCatalogo(cliente, inventario);
        }

        System.out.println("\n✓ Cliente registrado exitosamente: " + cliente);
    }

    /**
     * Crea una nueva orden de compra.
     */
    private static void crearOrdenCompra() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       CREAR NUEVA ORDEN DE COMPRA      ║");
        System.out.println("╚════════════════════════════════════════╝");

        if (clientesRegistrados.isEmpty()) {
            System.out.println("✗ No hay clientes registrados. Registre uno primero.");
            return;
        }

        // Seleccionar cliente
        mostrarListaClientes();
        System.out.print("\nSeleccione el número del cliente: ");
        
        try {
            int numCliente = scanner.nextInt();
            scanner.nextLine();

            if (numCliente < 1 || numCliente > clientesRegistrados.size()) {
                System.out.println("✗ Selección inválida");
                return;
            }

            Cliente cliente = clientesRegistrados.get(numCliente - 1);

            // Mostrar catálogo
            inventario.mostrarCatalogo();

            // Agregar ítems
            List<ItemOrden> items = new ArrayList<>();
            boolean agregarMas = true;

            while (agregarMas) {
                System.out.print("\nIngrese código de producto (ej: P001): ");
                String codigo = scanner.nextLine();

                Producto producto = inventario.buscar(codigo);
                if (producto == null) {
                    System.out.println("✗ Producto no encontrado");
                    continue;
                }

                System.out.print("Ingrese cantidad: ");
                int cantidad = scanner.nextInt();
                scanner.nextLine();

                if (cantidad <= 0) {
                    System.out.println("✗ La cantidad debe ser mayor a cero");
                    continue;
                }

                try {
                    ItemOrden item = new ItemOrden(producto, cantidad);
                    items.add(item);
                    System.out.println("✓ Producto agregado: " + item);
                } catch (IllegalArgumentException e) {
                    System.out.println("✗ Error: " + e.getMessage());
                }

                System.out.print("\n¿Agregar otro producto? (s/n): ");
                String respuesta = scanner.nextLine();
                agregarMas = respuesta.equalsIgnoreCase("s");
            }

            if (items.isEmpty()) {
                System.out.println("✗ La orden debe contener al menos un producto");
                return;
            }

            // Crear orden
            OrdenCompra orden = gestorOrdenes.crearOrden(cliente, items, TipoPago.TARJETA);

            if (orden != null) {
                orden.mostrar();
                System.out.println("\n✓ Orden creada exitosamente");
                Logger.info("Orden " + orden.getId() + " creada por cliente " + cliente.getEmail());
            } else {
                System.out.println("✗ No se pudo crear la orden");
            }

        } catch (InputMismatchException e) {
            System.out.println("✗ Entrada inválida");
            scanner.nextLine();
        }
    }

    /**
     * Muestra todas las órdenes en estado confirmado.
     */
    private static void verOrdenesConfirmadas() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║    ÓRDENES EN ESTADO CONFIRMADO        ║");
        System.out.println("╚════════════════════════════════════════╝");

        List<OrdenCompra> ordenes = agente.verOrdenes();

        if (ordenes.isEmpty()) {
            System.out.println("No hay órdenes confirmadas");
        }
    }

    /**
     * Procesa una orden (armado y despacho).
     */
    private static void procesarOrden() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   PROCESAR ORDEN (ARMAR Y DESPACHAR)   ║");
        System.out.println("╚════════════════════════════════════════╝");

        List<OrdenCompra> ordenes = gestorOrdenes.ordenesConfirmadas();

        if (ordenes.isEmpty()) {
            System.out.println("\n✗ No hay órdenes confirmadas para procesar");
            return;
        }

        // Mostrar órdenes disponibles
        System.out.println("\nOrdenes disponibles:");
        for (int i = 0; i < ordenes.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, ordenes.get(i));
        }

        System.out.print("\nSeleccione el número de la orden: ");
        try {
            int numOrden = scanner.nextInt();
            scanner.nextLine();

            if (numOrden < 1 || numOrden > ordenes.size()) {
                System.out.println("✗ Selección inválida");
                return;
            }

            OrdenCompra orden = ordenes.get(numOrden - 1);

            // Mostrar transportes disponibles
            agente.mostrarTransportesDisponibles();

            System.out.print("\nSeleccione el transporte (ingrese número): ");
            int indiceTransporte = scanner.nextInt();
            scanner.nextLine();

            if (agente.procesarOrden(orden.getId(), indiceTransporte)) {
                System.out.println("✓ Orden procesada y despachada exitosamente");
            } else {
                System.out.println("✗ Error al procesar la orden");
            }

        } catch (InputMismatchException e) {
            System.out.println("✗ Entrada inválida");
            scanner.nextLine();
        }
    }

    /**
     * Registra una nueva queja de un cliente.
     */
    private static void registrarQueja() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║        REGISTRAR NUEVA QUEJA           ║");
        System.out.println("╚════════════════════════════════════════╝");

        if (clientesRegistrados.isEmpty()) {
            System.out.println("✗ No hay clientes registrados");
            return;
        }

        // Seleccionar cliente
        mostrarListaClientes();
        System.out.print("\nSeleccione el número del cliente: ");

        try {
            int numCliente = scanner.nextInt();
            scanner.nextLine();

            if (numCliente < 1 || numCliente > clientesRegistrados.size()) {
                System.out.println("✗ Selección inválida");
                return;
            }

            Cliente cliente = clientesRegistrados.get(numCliente - 1);

            System.out.print("Ingrese descripción de la queja: ");
            String descripcion = scanner.nextLine();

            Queja queja = gestorQuejas.registrar(cliente, descripcion);

            if (queja != null) {
                System.out.println("\n✓ Queja registrada: " + queja);
            }

        } catch (InputMismatchException e) {
            System.out.println("✗ Entrada inválida");
            scanner.nextLine();
        }
    }

    /**
     * Muestra el historial de todas las órdenes.
     */
    private static void verHistorialOrdenes() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║       HISTORIAL DE TODAS LAS ÓRDENES   ║");
        System.out.println("╚════════════════════════════════════════╝");

        List<OrdenCompra> ordenes = gestorOrdenes.obtenerTodasOrdenes();

        if (ordenes.isEmpty()) {
            System.out.println("\nNo hay órdenes registradas");
        } else {
            Map<EstadoOrden, Integer> conteo = new HashMap<>();
            for (OrdenCompra orden : ordenes) {
                conteo.put(orden.getEstado(), 
                    conteo.getOrDefault(orden.getEstado(), 0) + 1);
            }

            System.out.println("\nResumen de órdenes:");
            for (EstadoOrden estado : EstadoOrden.values()) {
                int cantidad = conteo.getOrDefault(estado, 0);
                System.out.printf("  %s: %d%n", estado.getValor(), cantidad);
            }

            System.out.println("\nDetalle de órdenes:");
            for (OrdenCompra orden : ordenes) {
                System.out.println("  - " + orden);
            }
        }
    }

    /**
     * Muestra el inventario detallado con niveles de stock.
     */
    private static void verInventarioDetallado() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║      INVENTARIO DETALLADO               ║");
        System.out.println("╚════════════════════════════════════════╝");

        Collection<Producto> productos = inventario.obtenerTodos();

        if (productos.isEmpty()) {
            System.out.println("\nEl inventario está vacío");
        } else {
            System.out.println("\nProductos disponibles:");
            double valorTotal = 0;
            
            for (Producto p : productos) {
                double valor = p.getPrecio() * p.getStock();
                valorTotal += valor;
                p.mostrar();
                System.out.printf("    Valor en stock: $%.2f%n", valor);
            }

            System.out.printf("\nValor total del inventario: $%.2f%n", valorTotal);
            System.out.println("Total de productos diferentes: " + 
                inventario.obtenerCantidadProductos());
        }
    }

    /**
     * Muestra la lista de clientes registrados.
     */
    private static void mostrarListaClientes() {
        System.out.println("\nClientes registrados:");
        for (int i = 0; i < clientesRegistrados.size(); i++) {
            Cliente cliente = clientesRegistrados.get(i);
            System.out.printf("%d. %s (%s)%n", i + 1, cliente.getNombre(), 
                cliente.getEmail());
        }
    }
}
