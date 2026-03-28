package com.televentas.models;

import com.televentas.utils.Logger;

/**
 * Clase que representa un cliente del sistema de televentas.
 * Almacena información personal del cliente y su suscripción.
 */
public class Cliente {
    private String nombre;              // Nombre completo del cliente
    private String email;               // Correo electrónico del cliente
    private boolean recibeCatalogo;     // Indica si está suscrito al catálogo

    /**
     * Constructor para crear un nuevo cliente.
     *
     * @param nombre Nombre del cliente
     * @param email Correo electrónico del cliente
     */
    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
        this.recibeCatalogo = false;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isRecibeCatalogo() {
        return recibeCatalogo;
    }

    /**
     * Método para suscribir al cliente al catálogo de productos.
     */
    public void suscribirse() {
        this.recibeCatalogo = true;
        Logger.info("Cliente " + email + " se suscribió al catálogo");
    }

    @Override
    public String toString() {
        return nombre + " (" + email + ")";
    }
}
