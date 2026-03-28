package com.televentas.models;

import com.televentas.utils.Logger;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Clase que representa una orden de compra en el sistema.
 * Mantiene el ciclo de vida completo de una orden desde su creación hasta el despacho.
 */
public class OrdenCompra {
    private String id;                      // ID único de la orden
    private Cliente cliente;                // Cliente que realiza la compra
    private List<ItemOrden> items;          // Ítems incluidos en la orden
    private TipoPago tipoPago;              // Tipo de pago utilizado
    private EstadoOrden estado;             // Estado actual de la orden
    private LocalDateTime fecha;            // Fecha de creación de la orden

    /**
     * Constructor para crear una nueva orden de compra.
     *
     * @param cliente Cliente que realiza la compra
     * @param items Lista de ítems en la orden
     * @param tipoPago Tipo de pago utilizado
     */
    public OrdenCompra(Cliente cliente, List<ItemOrden> items, TipoPago tipoPago) {
        this.id = generarIdUnico();
        this.cliente = cliente;
        this.items = items;
        this.tipoPago = tipoPago;
        this.estado = EstadoOrden.PENDIENTE;
        this.fecha = LocalDateTime.now();
        Logger.info("Orden creada | id=" + id + " | cliente=" + cliente.getEmail());
    }

    /**
     * Genera un ID único de 8 caracteres usando UUID.
     *
     * @return ID único para la orden
     */
    private String generarIdUnico() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemOrden> getItems() {
        return items;
    }

    public void setItems(List<ItemOrden> items) {
        this.items = items;
    }

    public TipoPago getTipoPago() {
        return tipoPago;
    }

    public void setTipoPago(TipoPago tipoPago) {
        this.tipoPago = tipoPago;
    }

    public EstadoOrden getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    /**
     * Calcula el total de la orden sumando los subtotales de todos los ítems.
     *
     * @return Total de la orden
     */
    public double calcularTotal() {
        double total = 0;
        for (ItemOrden item : items) {
            total += item.subtotal();
        }
        return total;
    }

    /**
     * Confirma la orden cambiando su estado a CONFIRMADA.
     */
    public void confirmar() {
        this.estado = EstadoOrden.CONFIRMADA;
        Logger.info("Orden " + id + " CONFIRMADA");
    }

    /**
     * Cancela la orden si aún no ha sido despachada.
     *
     * @return true si se canceló exitosamente, false si ya estaba despachada
     */
    public boolean cancelar() {
        if (this.estado == EstadoOrden.DESPACHADA) {
            System.out.println("No se puede cancelar una orden ya despachada");
            return false;
        }
        this.estado = EstadoOrden.CANCELADA;
        Logger.info("Orden " + id + " CANCELADA");
        return true;
    }

    /**
     * Marca la orden como armada.
     */
    public void armar() {
        this.estado = EstadoOrden.ARMADA;
        Logger.info("Orden " + id + " ARMADA");
    }

    /**
     * Marca la orden como despachada.
     */
    public void despachar() {
        this.estado = EstadoOrden.DESPACHADA;
        Logger.info("Orden " + id + " DESPACHADA");
    }

    /**
     * Método para mostrar el resumen de la orden.
     */
    public void mostrar() {
        System.out.println("\n=== ORDEN #" + id + " ===");
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Email: " + cliente.getEmail());
        System.out.println("Ítems:");
        for (ItemOrden item : items) {
            System.out.println("  - " + item);
        }
        System.out.printf("Total: $%.2f%n", calcularTotal());
        System.out.println("Estado: " + estado.getValor());
        System.out.println("Tipo Pago: " + tipoPago.getDescripcion());
    }

    @Override
    public String toString() {
        return String.format("Orden #%s - Cliente: %s - Estado: %s - Total: $%.2f", 
            id, cliente.getNombre(), estado.getValor(), calcularTotal());
    }
}
