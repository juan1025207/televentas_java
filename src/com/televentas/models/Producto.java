package com.televentas.models;

/**
 * Clase que representa un producto en el inventario del sistema de televentas.
 * Contiene la información básica de un artículo vendible.
 */
public class Producto {
    private String codigo;          // Código único del producto
    private String nombre;          // Nombre del producto
    private double precio;          // Precio unitario
    private int stock;              // Cantidad disponible en inventario

    /**
     * Constructor para crear un nuevo producto.
     *
     * @param codigo Código identificador único del producto
     * @param nombre Nombre del producto
     * @param precio Precio unitario del producto
     * @param stock Cantidad inicial en stock
     */
    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters y Setters
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * Método para mostrar la información del producto en formato legible.
     */
    public void mostrar() {
        System.out.printf("  [%s] %s - $%.2f (stock: %d)%n", 
            codigo, nombre, precio, stock);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - $%.2f (stock: %d)", 
            codigo, nombre, precio, stock);
    }
}
