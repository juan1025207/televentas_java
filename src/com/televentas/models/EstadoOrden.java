package com.televentas.models;

/**
 * Enumeración que define todos los estados posibles de una orden de compra.
 * Esta enumeración sigue el patrón del diagrama UML del sistema.
 */
public enum EstadoOrden {
    PENDIENTE("PENDIENTE"),
    CONFIRMADA("CONFIRMADA"),
    ARMADA("ARMADA"),
    DESPACHADA("DESPACHADA"),
    CANCELADA("CANCELADA");

    private final String valor;

    EstadoOrden(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }
}
