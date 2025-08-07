package com.crazyimagine.test.infrastructure.adapter.output.persistence;

import com.crazyimagine.test.domain.enums.ShipmentStatus;
import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.port.output.ShipmentRepositoryPort;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentEntity;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.mapper.ShipmentPersistenceMapper;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.repository.JpaShipmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Adaptador que implementa la interfaz ShipmentRepositoryPort conectando
 * el dominio con la infraestructura de persistencia JPA.
 * Sigue el patrón Adapter de la arquitectura hexagonal.
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class ShipmentRepositoryAdapter implements ShipmentRepositoryPort {

    private final JpaShipmentRepository shipmentRepository;
    private final ShipmentPersistenceMapper mapper;

    /**
     * {@inheritDoc}
     */
    @Override
    public Shipment save(Shipment shipment) {
        log.debug("Creando nuevo envío: {}", shipment);
        ShipmentEntity entity = mapper.toEntity(shipment);
        ShipmentEntity savedEntity = shipmentRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Optional<Shipment> findById(UUID id) {
        log.debug("Buscando envío con ID: {}", id);
        return shipmentRepository.findById(id.toString())
                .map(mapper::toDomain);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Shipment> findByFilters(
            ShipmentStatus status,
            String destination,
            LocalDateTime fromDate,
            LocalDateTime toDate,
            Integer page,
            Integer size,
            String sortBy,
            Boolean ascending) {
        
        log.debug("Buscando envíos con filtros - status: {}, destination: {}, fechas: {} a {}, page: {}, size: {}",
                status, destination, fromDate, toDate, page, size);
        
        // Valores por defecto
        int pageNum = (page != null) ? page : 0;
        int pageSize = (size != null) ? size : 10;
        String sort = (sortBy != null) ? sortBy : "createdAt";
        boolean asc = (ascending != null) ? ascending : false;
        
        // Crear objeto de paginación
        Sort.Direction direction = asc ? Sort.Direction.ASC : Sort.Direction.DESC;
        PageRequest pageRequest = PageRequest.of(pageNum, pageSize, Sort.by(direction, sort));
        
        // Ejecutar consulta
        List<ShipmentEntity> entities = shipmentRepository.findByFilters(
                status, destination, fromDate, toDate, pageRequest);
        
        // Mapear resultados a objetos de dominio
        return entities.stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
}
