package com.televentas.models;

import com.televentas.utils.Logger;

/**
 * Clase que representa una empresa de transporte encargada de enviar órdenes.
 * Registra las entregas en el sistema.
 */
public class Transporte {
    private String nombre;              // Nombre de la empresa de transporte

    /**
     * Constructor para crear una nueva empresa de transporte.
     *
     * @param nombre Nombre de la empresa de transporte
     */
    public Transporte(String nombre) {
        this.nombre = nombre;
    }

    // Getter y Setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Realiza la entrega de una orden, registrando el evento y marcando como despachada.
     *
     * @param orden La orden a entregar
     */
    public void entregar(OrdenCompra orden) {
        Logger.info("Entrega a cargo de " + nombre + " | orden " + orden.getId());
        orden.despachar();
    }

    @Override
    public String toString() {
        return nombre;
    }
}
