package com.televentas.services;

import com.televentas.models.Cliente;
import com.televentas.models.Queja;
import com.televentas.utils.Logger;

/**
 * Servicio de correo para enviar notificaciones a clientes y gerentes.
 * Simula el envío de catálogos y alertas de quejas.
 */
public class Correo {

    /**
     * Envía el catálogo de productos a un cliente suscrito.
     *
     * @param cliente Cliente que recibirá el catálogo
     * @param inventario Inventario del cual se envía el catálogo
     */
    public void enviarCatalogo(Cliente cliente, Inventario inventario) {
        if (cliente.isRecibeCatalogo()) {
            Logger.info("Catálogo enviado a " + cliente.getEmail());
            System.out.println("✓ Catálogo enviado a: " + cliente.getEmail());
        } else {
            System.out.println("✗ Cliente no suscrito al catálogo");
        }
    }

    /**
     * Notifica al gerente sobre una queja registrada.
     *
     * @param queja La queja a notificar
     */
    public void avisarGerente(Queja queja) {
        Logger.info("Queja " + queja.getId() + " enviada al gerente");
        System.out.println("⚠ Notificación de queja enviada al gerente");
        System.out.println("  ID: " + queja.getId());
        System.out.println("  Cliente: " + queja.getCliente().getNombre());
        System.out.println("  Descripción: " + queja.getDescripcion());
    }
}
