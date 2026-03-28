package com.televentas.models;

/**
 * Clase que representa un ítem (producto + cantidad) dentro de una orden de compra.
 * Calcula el subtotal del ítem.
 */
public class ItemOrden {
    private Producto producto;      // Referencia al producto
    private int cantidad;           // Cantidad solicitada

    /**
     * Constructor para crear un nuevo ítem de orden.
     *
     * @param producto El producto a incluir en la orden
     * @param cantidad La cantidad del producto
     * @throws IllegalArgumentException Si la cantidad es menor o igual a cero
     */
    public ItemOrden(Producto producto, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        this.producto = producto;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        this.cantidad = cantidad;
    }

    /**
     * Calcula el subtotal del ítem multiplicando precio por cantidad.
     *
     * @return El subtotal del ítem
     */
    public double subtotal() {
        return producto.getPrecio() * cantidad;
    }

    @Override
    public String toString() {
        return String.format("%s x%d = $%.2f", 
            producto.getNombre(), cantidad, subtotal());
    }
}
