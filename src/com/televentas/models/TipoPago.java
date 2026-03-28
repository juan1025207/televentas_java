package com.televentas.models;

/**
 * Enumeración que define los tipos de pago disponibles en el sistema.
 */
public enum TipoPago {
    TARJETA("TARJETA_CREDITO");

    private final String descripcion;

    TipoPago(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
