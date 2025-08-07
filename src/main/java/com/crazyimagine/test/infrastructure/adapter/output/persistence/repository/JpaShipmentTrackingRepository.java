package com.crazyimagine.test.infrastructure.adapter.output.persistence.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentEntity;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentTrackingEntity;

/**
 * Repositorio JPA para operaciones CRUD de la entidad ShipmentTrackingEntity.
 * Se limita a los métodos esenciales requeridos por el dominio.
 */
@Repository
public interface JpaShipmentTrackingRepository extends JpaRepository<ShipmentTrackingEntity, String> {
    
    /**
     * Busca el historial de tracking de un envío específico
     * 
     * @param shipment el envío del cual obtener el historial
     * @return Lista de registros de tracking ordenados por fecha de creación
     */
    List<ShipmentTrackingEntity> findByShipmentOrderByCreatedAtDesc(ShipmentEntity shipment);
}
