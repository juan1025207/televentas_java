package com.televentas.services;

import com.televentas.models.Cliente;
import com.televentas.models.Queja;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio que gestiona las quejas y reclamos de los clientes.
 * Registra quejas y notifica al gerente a través del servicio de correo.
 */
public class GestorQuejas {
    private Correo correo;              // Servicio de correo para notificaciones
    private List<Queja> quejas;         // Lista de quejas registradas

    /**
     * Constructor que inicializa el gestor de quejas con un servicio de correo.
     *
     * @param correo Servicio de correo para enviar notificaciones
     */
    public GestorQuejas(Correo correo) {
        this.correo = correo;
        this.quejas = new ArrayList<>();
    }

    /**
     * Registra una nueva queja de un cliente y notifica al gerente.
     *
     * @param cliente Cliente que registra la queja
     * @param descripcion Descripción detallada de la queja
     * @return La queja registrada
     */
    public Queja registrar(Cliente cliente, String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            System.out.println("La descripción de la queja no puede estar vacía");
            return null;
        }

        Queja queja = new Queja(cliente, descripcion);
        quejas.add(queja);
        
        // Notificar al gerente
        correo.avisarGerente(queja);
        
        return queja;
    }

    /**
     * Obtiene todas las quejas registradas.
     *
     * @return Lista de quejas
     */
    public List<Queja> obtenerTodasQuejas() {
        return new ArrayList<>(quejas);
    }

    /**
     * Obtiene el número total de quejas registradas.
     *
     * @return Cantidad de quejas
     */
    public int obtenerTotalQuejas() {
        return quejas.size();
    }

    /**
     * Obtiene todas las quejas de un cliente específico.
     *
     * @param cliente El cliente del cual buscar quejas
     * @return Lista de quejas del cliente
     */
    public List<Queja> obtenerQuejasPorCliente(Cliente cliente) {
        List<Queja> resultado = new ArrayList<>();
        for (Queja queja : quejas) {
            if (queja.getCliente().equals(cliente)) {
                resultado.add(queja);
            }
        }
        return resultado;
    }
}
