package com.televentas.services;

import com.televentas.models.Producto;
import com.televentas.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/**
 * Clase que gestiona el inventario de productos del sistema.
 * Permite agregar, buscar productos y controlar el stock.
 */
public class Inventario {
    private Map<String, Producto> productos;    // Mapa de productos por código

    /**
     * Constructor que inicializa el inventario vacío.
     */
    public Inventario() {
        this.productos = new HashMap<>();
        Logger.info("Inventario iniciado");
    }

    /**
     * Agrega un producto al inventario.
     *
     * @param producto El producto a agregar
     */
    public void agregar(Producto producto) {
        productos.put(producto.getCodigo(), producto);
        Logger.info("Producto agregado: " + producto.getCodigo());
    }

    /**
     * Busca un producto por su código.
     *
     * @param codigo Código del producto a buscar
     * @return El producto encontrado o null si no existe
     */
    public Producto buscar(String codigo) {
        Producto producto = productos.get(codigo);
        if (producto == null) {
            System.out.println("Producto " + codigo + " no encontrado");
        }
        return producto;
    }

    /**
     * Muestra el catálogo completo de productos disponibles.
     */
    public void mostrarCatalogo() {
        System.out.println("\n╔══════════════════════════════════════════╗");
        System.out.println("║     CATÁLOGO DE PRODUCTOS DISPONIBLES     ║");
        System.out.println("╚══════════════════════════════════════════╝");
        if (productos.isEmpty()) {
            System.out.println("El inventario está vacío");
        } else {
            for (Producto p : productos.values()) {
                p.mostrar();
            }
        }
    }

    /**
     * Descuenta la cantidad de un producto del stock.
     *
     * @param codigo Código del producto
     * @param cantidad Cantidad a descontar
     * @return true si el descuento fue exitoso, false si no hay stock
     */
    public boolean descontarStock(String codigo, int cantidad) {
        Producto producto = productos.get(codigo);
        
        if (producto == null) {
            System.out.println("Producto " + codigo + " no existe");
            return false;
        }
        
        if (producto.getStock() < cantidad) {
            System.out.println("No hay suficiente stock de " + producto.getNombre());
            System.out.println("Stock disponible: " + producto.getStock() + 
                             ", Solicitado: " + cantidad);
            return false;
        }
        
        producto.setStock(producto.getStock() - cantidad);
        Logger.info("Stock actualizado | " + codigo + " | nuevo stock: " + 
                   producto.getStock());
        return true;
    }

    /**
     * Obtiene el número total de productos en el inventario.
     *
     * @return Cantidad de productos diferentes
     */
    public int obtenerCantidadProductos() {
        return productos.size();
    }

    /**
     * Obtiene todos los productos del inventario.
     *
     * @return Colección de productos
     */
    public java.util.Collection<Producto> obtenerTodos() {
        return productos.values();
    }
}
