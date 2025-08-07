package com.crazyimagine.test.infrastructure.adapter.output.persistence.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.crazyimagine.test.domain.model.ShipmentTracking;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentEntity;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentTrackingEntity;

/**
 * Mapper para convertir entre la entidad de dominio ShipmentTracking y la entidad JPA ShipmentTrackingEntity.
 * Sigue el patrón de arquitectura hexagonal para mantener el dominio aislado de la infraestructura.
 */
@Component
public class ShipmentTrackingPersistenceMapper {

    /**
     * Convierte un objeto del dominio ShipmentTracking a una entidad JPA ShipmentTrackingEntity
     * 
     * @param tracking El objeto del dominio a convertir
     * @return La entidad JPA correspondiente
     */
    public ShipmentTrackingEntity toEntity(ShipmentTracking tracking, ShipmentEntity shipment) {
        if (tracking == null) {
            return null;
        }
        
        ShipmentTrackingEntity entity = new ShipmentTrackingEntity();
        entity.setUuid(tracking.getId().toString());
        entity.setCarrierId(tracking.getCarrierId());
        entity.setEstimatedDelivery(tracking.getEstimatedDelivery());
        entity.setDeliveredAt(tracking.getDeliveredAt());
        entity.setCurrentLocation(tracking.getCurrentLocation());
        entity.setStatusReason(tracking.getStatusReason());
        entity.setCreatedAt(tracking.getCreatedAt());
        entity.setShipment(shipment);
        
        return entity;
    }
    
    /**
     * Convierte una entidad JPA ShipmentTrackingEntity a un objeto del dominio ShipmentTracking
     * 
     * @param entity La entidad JPA a convertir
     * @return El objeto del dominio correspondiente
     */
    public ShipmentTracking toDomain(ShipmentTrackingEntity entity) {
        if (entity == null) {
            return null;
        }
        
        // Usamos el builder del modelo de dominio
        return ShipmentTracking.builder()
            .withId(UUID.fromString(entity.getUuid()))
            .withCarrierId(entity.getCarrierId())
            .withEstimatedDelivery(entity.getEstimatedDelivery())
            .withDeliveredAt(entity.getDeliveredAt())
            .withCurrentLocation(entity.getCurrentLocation())
            .withStatusReason(entity.getStatusReason())
            .withCreatedAt(entity.getCreatedAt())
            .withShipmentId(UUID.fromString(entity.getShipment().getUuid()))
            .build();
    }   
    
    
    /**
     * Convierte una lista de entidades JPA a una lista de objetos del dominio
     * 
     * @param entities Lista de entidades JPA
     * @return Lista de objetos del dominio
     */
    public List<ShipmentTracking> toDomainList(List<ShipmentTrackingEntity> entities) {
        
        if (entities == null) {
            return List.of();
        }
        
        return entities.stream()
            .map(entity -> toDomain(entity))
            .collect(Collectors.toList());
    }
}
