package com.crazyimagine.test.domain.port.output;

import com.crazyimagine.test.domain.model.ShipmentTracking;

import java.util.List;
import java.util.UUID;

/**
 * Interfaz de puerto para las operaciones básicas del repositorio de Seguimiento de Envíos.
 * Sigue el patrón Repository de DDD (Diseño Dirigido por Dominio) y
 * la arquitectura de Puertos y Adaptadores (Arquitectura Hexagonal).
 */
public interface ShipmentTrackingRepositoryPort {
    
    /**
     * Guarda un nuevo registro de seguimiento de envío.
     *
     * @param shipmentTracking El objeto de seguimiento a guardar
     * @return El objeto de seguimiento guardado con su ID generado
     */
    ShipmentTracking save(ShipmentTracking shipmentTracking);
    
    
    /**
     * Obtiene todo el historial de seguimiento para un envío específico.
     * Los registros deben estar ordenados por fecha, desde el más reciente hasta el más antiguo.
     *
     * @param shipmentId El UUID del envío
     * @return Lista de registros de seguimiento ordenados de más reciente a más antiguo
     */
    List<ShipmentTracking> findByShipmentId(UUID shipmentId);
}
