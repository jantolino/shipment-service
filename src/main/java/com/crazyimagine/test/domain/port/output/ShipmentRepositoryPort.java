package com.crazyimagine.test.domain.port.output;

import com.crazyimagine.test.domain.enums.ShipmentStatus;
import com.crazyimagine.test.domain.model.Shipment;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Interfaz de puerto para las operaciones del repositorio de Envíos.
 * Sigue el patrón Repository de DDD (Diseño Dirigido por Dominio) y
 * la arquitectura de Puertos y Adaptadores (Arquitectura Hexagonal).
 */
public interface ShipmentRepositoryPort {
    
    /**
     * Crea un nuevo envío en el repositorio.
     *
     * @param shipment El envío a crear
     * @return El envío creado con todos los valores generados
     */
    Shipment save(Shipment shipment);
    
    /**
     * Busca un envío por su identificador único.
     *
     * @param id El UUID del envío a buscar
     * @return Un Optional que contiene el envío si se encuentra, o vacío si no se encuentra
     */
    Optional<Shipment> findById(UUID id);    
    
    
    /**
     * Lista envíos aplicando los filtros proporcionados con soporte para paginación.
     * Todos los parámetros de filtro son opcionales - si son null, ese filtro no se aplica.
     *
     * @param status Filtrar por estado del envío (opcional)
     * @param destination Filtrar por dirección de destino (opcional)
     * @param fromDate Filtrar por envíos creados después de esta fecha (opcional)
     * @param toDate Filtrar por envíos creados antes de esta fecha (opcional)
     * @param pageRequest Configuración de paginación y ordenamiento
     * @return Una lista paginada de envíos que coinciden con los filtros
     */
    List<Shipment> findByFilters(
            ShipmentStatus status,
            String destination,
            LocalDateTime fromDate,
            LocalDateTime toDate,
            Integer page,
            Integer size,
            String sortBy,
            Boolean ascending);
}
