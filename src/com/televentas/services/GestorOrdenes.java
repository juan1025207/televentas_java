package com.televentas.services;

import com.televentas.models.Cliente;
import com.televentas.models.EstadoOrden;
import com.televentas.models.ItemOrden;
import com.televentas.models.OrdenCompra;
import com.televentas.models.Producto;
import com.televentas.models.TipoPago;
import com.televentas.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio que gestiona todas las órdenes de compra del sistema.
 * Controla la creación, confirmación, armado y despacho de órdenes.
 */
public class GestorOrdenes {
    private Inventario inventario;              // Referencia al inventario
    private Map<String, OrdenCompra> ordenes;   // Mapa de órdenes por ID

    /**
     * Constructor que inicializa el gestor con una referencia al inventario.
     *
     * @param inventario El inventario del sistema
     */
    public GestorOrdenes(Inventario inventario) {
        this.inventario = inventario;
        this.ordenes = new HashMap<>();
        Logger.info("Gestor de Órdenes iniciado");
    }

    /**
     * Crea una nueva orden de compra validando el stock disponible.
     *
     * @param cliente Cliente que realiza la compra
     * @param items Lista de ítems para la orden
     * @param tipoPago Tipo de pago utilizado
     * @return La orden creada o null si no hay stock suficiente
     */
    public OrdenCompra crearOrden(Cliente cliente, List<ItemOrden> items, TipoPago tipoPago) {
        // Verificar que hay productos en la orden
        if (items == null || items.isEmpty()) {
            System.out.println("La orden debe contener al menos un producto");
            return null;
        }

        // Validar que hay stock suficiente para todos los ítems
        for (ItemOrden item : items) {
            String codigoProducto = item.getProducto().getCodigo();
            int cantidadSolicitada = item.getCantidad();
            
            Producto prod = inventario.buscar(codigoProducto);
            if (prod == null || prod.getStock() < cantidadSolicitada) {
                System.out.println("No hay stock suficiente para crear la orden");
                return null;
            }
        }

        // Crear y confirmar la orden
        OrdenCompra orden = new OrdenCompra(cliente, items, tipoPago);
        orden.confirmar();
        ordenes.put(orden.getId(), orden);
        
        return orden;
    }

    /**
     * Cancela una orden existente si aún no ha sido despachada.
     *
     * @param ordenId ID de la orden a cancelar
     * @return true si se canceló exitosamente, false si no existe o ya fue despachada
     */
    public boolean cancelarOrden(String ordenId) {
        OrdenCompra orden = ordenes.get(ordenId);
        if (orden == null) {
            System.out.println("Orden no encontrada");
            return false;
        }
        return orden.cancelar();
    }

    /**
     * Obtiene todas las órdenes que están en estado CONFIRMADA.
     *
     * @return Lista de órdenes confirmadas
     */
    public List<OrdenCompra> ordenesConfirmadas() {
        List<OrdenCompra> resultado = new ArrayList<>();
        for (OrdenCompra orden : ordenes.values()) {
            if (orden.getEstado() == EstadoOrden.CONFIRMADA) {
                resultado.add(orden);
            }
        }
        return resultado;
    }

    /**
     * Obtiene todas las órdenes registradas en el sistema.
     *
     * @return Lista de todas las órdenes
     */
    public List<OrdenCompra> obtenerTodasOrdenes() {
        return new ArrayList<>(ordenes.values());
    }

    /**
     * Arma una orden, descontando el stock de los productos del inventario.
     *
     * @param ordenId ID de la orden a armar
     * @return true si se armó exitosamente, false si la orden no existe
     */
    public boolean armarOrden(String ordenId) {
        OrdenCompra orden = ordenes.get(ordenId);
        
        if (orden == null) {
            System.out.println("Orden no encontrada");
            return false;
        }

        // Descontar stock de todos los ítems
        for (ItemOrden item : orden.getItems()) {
            String codigoProducto = item.getProducto().getCodigo();
            int cantidad = item.getCantidad();
            
            if (!inventario.descontarStock(codigoProducto, cantidad)) {
                System.out.println("Error al descontar stock del producto " + codigoProducto);
                return false;
            }
        }

        orden.armar();
        return true;
    }

    /**
     * Busca una orden por su ID.
     *
     * @param ordenId ID de la orden a buscar
     * @return La orden encontrada o null si no existe
     */
    public OrdenCompra buscarOrden(String ordenId) {
        return ordenes.get(ordenId);
    }

    /**
     * Obtiene el número total de órdenes.
     *
     * @return Cantidad de órdenes
     */
    public int obtenerTotalOrdenes() {
        return ordenes.size();
    }
}
