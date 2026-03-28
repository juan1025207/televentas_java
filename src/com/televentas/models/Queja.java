package com.televentas.models;

import com.televentas.utils.Logger;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Clase que representa una queja registrada por un cliente.
 * Almacena la información de la queja para enviarla al gerente.
 */
public class Queja {
    private String id;                  // ID único de la queja
    private Cliente cliente;            // Cliente que realiza la queja
    private String descripcion;         // Descripción detallada de la queja
    private LocalDateTime fecha;        // Fecha en que se registró la queja

    /**
     * Constructor para crear una nueva queja.
     *
     * @param cliente Cliente que registra la queja
     * @param descripcion Descripción de la queja
     */
    public Queja(Cliente cliente, String descripcion) {
        this.id = generarIdUnico();
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.fecha = LocalDateTime.now();
        Logger.info("Queja registrada | id=" + id + " | cliente=" + cliente.getEmail());
    }

    /**
     * Genera un ID único de 8 caracteres usando UUID.
     *
     * @return ID único para la queja
     */
    private String generarIdUnico() {
        return UUID.randomUUID().toString().substring(0, 8);
    }

    // Getters
    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return String.format("Queja #%s [%s] - %s: %s", 
            id, fecha, cliente.getNombre(), descripcion);
    }
}
