package com.crazyimagine.test.infrastructure.adapter.output.persistence.mapper;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.model.ShipmentTracking;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentEntity;

/**
 * Mapper para convertir entre la entidad de dominio Shipment y la entidad JPA ShipmentEntity.
 * Sigue el patrón de arquitectura hexagonal para mantener el dominio aislado de la infraestructura.
 */
@Component
public class ShipmentPersistenceMapper {
    
    private final ShipmentTrackingPersistenceMapper trackingMapper;
    
    public ShipmentPersistenceMapper(ShipmentTrackingPersistenceMapper trackingMapper) {
        this.trackingMapper = trackingMapper;
    }
    
    /**
     * Convierte un objeto del dominio Shipment a una entidad JPA ShipmentEntity
     * 
     * @param shipment El objeto del dominio a convertir
     * @return La entidad JPA correspondiente
     */
    public ShipmentEntity toEntity(Shipment shipment) {
        if (shipment == null) {
            return null;
        }
        
        ShipmentEntity entity = new ShipmentEntity();
        entity.setUuid(shipment.getId().toString());
        entity.setTrackingNumber(shipment.getTrackingNumber());
        entity.setSenderName(shipment.getSenderName());
        entity.setRecipientName(shipment.getRecipientName());
        entity.setOriginAddress(shipment.getOriginAddress());
        entity.setDestinationAddress(shipment.getDestinationAddress());
        entity.setCreatedAt(shipment.getCreatedAt());
        entity.setWeight(shipment.getWeight());
        entity.setDescription(shipment.getDescription());
        entity.setShippingCost(shipment.getShippingCost());
        entity.setStatus(shipment.getStatus());
        
        // Mapeo del historial de tracking si existe
        if (shipment.getTrackingHistory() != null && !shipment.getTrackingHistory().isEmpty()) {
            entity.setTrackingHistory(
                shipment.getTrackingHistory().stream()
                    .map(tracking -> trackingMapper.toEntity(tracking, entity))
                    .collect(Collectors.toList())
            );
        }
        
        return entity;
    }
    
    /**
     * Convierte una entidad JPA ShipmentEntity a un objeto del dominio Shipment
     * 
     * @param entity La entidad JPA a convertir
     * @return El objeto del dominio correspondiente
     */
    public Shipment toDomain(ShipmentEntity entity) {
        
        List<ShipmentTracking> trackingHistory = null;

        if (entity == null) {
            return null;
        }

        if (entity.getTrackingHistory() != null && !entity.getTrackingHistory().isEmpty()) {
            trackingHistory = trackingMapper.toDomainList(entity.getTrackingHistory());
        }
        
        // Usamos el builder del modelo de dominio para crear una instancia completa
        Shipment shipment = Shipment.builder()
            .withId(UUID.fromString(entity.getUuid()))
            .withTrackingNumber(entity.getTrackingNumber())
            .withSenderName(entity.getSenderName())
            .withRecipientName(entity.getRecipientName())
            .withOriginAddress(entity.getOriginAddress())
            .withDestinationAddress(entity.getDestinationAddress())
            .withCreatedAt(entity.getCreatedAt())
            .withWeight(entity.getWeight())
            .withDescription(entity.getDescription())
            .withShippingCost(entity.getShippingCost())
            .withStatus(entity.getStatus())
            .withTrackingHistory(trackingHistory)
            .build();
        
        return shipment;
    }
    
    /**
     * Convierte una lista de entidades JPA a una lista de objetos del dominio
     * 
     * @param entities Lista de entidades JPA
     * @return Lista de objetos del dominio
     */
    public List<Shipment> toDomainList(List<ShipmentEntity> entities) {
        if (entities == null) {
            return List.of();
        }
        
        return entities.stream()
            .map(this::toDomain)
            .collect(Collectors.toList());
    }
}
