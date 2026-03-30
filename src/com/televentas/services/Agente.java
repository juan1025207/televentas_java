package com.televentas.services;

import com.televentas.models.EstadoOrden;
import com.televentas.models.OrdenCompra;
import com.televentas.models.Transporte;
import java.util.List;

/**
 * Clase que representa un agente de depósito del sistema.
 * Gestiona el armado y despacho de órdenes usando los servicios de transporte.
 */
public class Agente {
    private GestorOrdenes gestor;           // Gestor de órdenes
    private List<Transporte> transportes;   // Lista de empresas de transporte disponibles

    /**
     * Constructor que inicializa el agente con el gestor de órdenes y transportes.
     *
     * @param gestor El gestor de órdenes
     * @param transportes Lista de empresas de transporte disponibles
     */
    public Agente(GestorOrdenes gestor, List<Transporte> transportes) {
        this.gestor = gestor;
        this.transportes = transportes;
    }

    /**
     * Muestra todas las órdenes confirmadas pendientes de armado.
     *
     * @return Lista de órdenes confirmadas
     */
    public List<OrdenCompra> verOrdenes() {
        List<OrdenCompra> ordenes = gestor.ordenesConfirmadas();
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  ÓRDENES PENDIENTES DE ARMADO          ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Total de órdenes pendientes: " + ordenes.size());
        
        if (!ordenes.isEmpty()) {
            for (int i = 0; i < ordenes.size(); i++) {
                OrdenCompra orden = ordenes.get(i);
                System.out.printf("%d. %s%n", i + 1, orden);
            }
        }
        
        return ordenes;
    }

    /**
     * Procesa una orden armándola y despachándola con un transporte.
     *
     * @param ordenId ID de la orden a procesar
     * @param indiceTransporte Índice del transporte a utilizar
     * @return true si se procesó exitosamente, false si hubo error
     */
    public boolean procesarOrden(String ordenId, int indiceTransporte) {
        // Validar que el índice del transporte es válido
        if (indiceTransporte < 0 || indiceTransporte >= transportes.size()) {
            System.out.println("Índice de transporte inválido");
            return false;
        }

        // Intentar armar la orden
        if (!gestor.armarOrden(ordenId)) {
            System.out.println("No se pudo armar la orden");
            return false;
        }

        // Obtener la orden y el transporte
        OrdenCompra orden = gestor.buscarOrden(ordenId);
        if (orden == null) {
            System.out.println("Orden no encontrada después del armado");
            return false;
        }

        Transporte transporte = transportes.get(indiceTransporte);
        
        // Realizar la entrega
        System.out.println("\n✓ Orden armada exitosamente");
        System.out.println("→ Despachando con: " + transporte.getNombre());
        transporte.entregar(orden);
        
        return true;
    }

    /**
     * Obtiene la lista de transportes disponibles.
     *
     * @return Lista de transportes
     */
    public List<Transporte> obtenerTransportes() {
        return transportes;
    }

    /**
     * Muestra las opciones de transporte disponibles.
     */
    public void mostrarTransportesDisponibles() {
        System.out.println("\nTransportes disponibles:");
        for (int i = 0; i < transportes.size(); i++) {
            System.out.printf("  %d. %s%n", i, transportes.get(i).getNombre());
        }
    }
}
