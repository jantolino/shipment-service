package com.crazyimagine.test.infrastructure.adapter.output.persistence.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.crazyimagine.test.domain.enums.ShipmentStatus;
import com.crazyimagine.test.infrastructure.adapter.output.persistence.entity.ShipmentEntity;

/**
 * Repositorio JPA para operaciones CRUD de la entidad ShipmentEntity.
 * Se limita a los métodos necesarios según el ShipmentRepositoryPort del dominio.
 */
@Repository
public interface JpaShipmentRepository extends JpaRepository<ShipmentEntity, String> {
    
    /**
     * Busca envíos aplicando filtros y paginación
     * 
     * @param status Estado del envío (opcional)
     * @param destination Dirección de destino (opcional)
     * @param fromDate Fecha inicial (opcional)
     * @param toDate Fecha final (opcional)
     * @param pageable Configuración de paginación
     * @return Lista de envíos que cumplen con los criterios
     */
    @Query("SELECT s FROM ShipmentEntity s WHERE " +
           "(:status IS NULL OR s.status = :status) AND " +
           "(:destination IS NULL OR LOWER(s.destinationAddress) LIKE LOWER(CONCAT('%', :destination, '%'))) AND " +
           "(:fromDate IS NULL OR s.createdAt >= :fromDate) AND " +
           "(:toDate IS NULL OR s.createdAt <= :toDate)")
    List<ShipmentEntity> findByFilters(
            @Param("status") ShipmentStatus status,
            @Param("destination") String destination,
            @Param("fromDate") LocalDateTime fromDate,
            @Param("toDate") LocalDateTime toDate,
            Pageable pageable);
}
