package com.crazyimagine.test.infrastructure.adapter.output.persistence;

import com.crazyimagine.test.domain.exception.BusinessException;
import com.crazyimagine.test.domain.model.ShipmentTracking;
import com.crazyimagine.test.domain.port.output.ShipmentTrackingRepositoryPort;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentEntity;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentTrackingEntity;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.mapper.ShipmentTrackingPersistenceMapper;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.repository.JpaShipmentRepository;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.repository.JpaShipmentTrackingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Adaptador que implementa la interfaz ShipmentTrackingRepositoryPort conectando
 * el dominio con la infraestructura de persistencia JPA.
 * Sigue el patrón Adapter de la arquitectura hexagonal.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class ShipmentTrackingRepositoryAdapter implements ShipmentTrackingRepositoryPort {

    private final JpaShipmentTrackingRepository trackingRepository;
    private final JpaShipmentRepository shipmentRepository;
    private final ShipmentTrackingPersistenceMapper mapper;

    /**
     * {@inheritDoc}
     */
    @Override
    public ShipmentTracking save(ShipmentTracking shipmentTracking) {
        log.debug("Guardando registro de tracking: {}", shipmentTracking);
        
        // Obtenemos la referencia al shipment para mantener la relación
        ShipmentEntity shipmentEntity = shipmentRepository
                .findById(shipmentTracking.getShipmentId().toString())
                .orElseThrow(() -> new BusinessException("Shipment not found"));        
        
        ShipmentTrackingEntity entity = mapper.toEntity(shipmentTracking, shipmentEntity);        
        
        ShipmentTrackingEntity savedEntity = trackingRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<ShipmentTracking> findByShipmentId(UUID shipmentId) {
        log.debug("Buscando historial de tracking para el envío con ID: {}", shipmentId);
        
        // Primero obtenemos la entidad Shipment
        ShipmentEntity shipmentEntity = shipmentRepository.findById(shipmentId.toString())
            .orElseThrow(() -> new BusinessException("Shipment not found"));
        
        // Consultamos el historial de tracking usando la referencia a la entidad Shipment
        List<ShipmentTrackingEntity> entities = trackingRepository.findByShipmentOrderByCreatedAtDesc(shipmentEntity);
        
        // Mapeamos los resultados a objetos del dominio
        return entities.stream()
                .map(entity -> mapper.toDomain(entity))
                .collect(Collectors.toList());
    }
}
