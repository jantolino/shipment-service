package com.crazyimagine.test.application.dto;

import com.crazyimagine.test.domain.enums.ShipmentStatus;
import java.time.LocalDateTime;

/**
 * Objeto de consulta que encapsula los criterios de filtrado para envíos. Sigue el patrón Query
 * para encapsular criterios de búsqueda.
 */
public record ShipmentFilterQuery(
        ShipmentStatus status,
        String destination,
        LocalDateTime fromDate,
        LocalDateTime toDate,
        Integer page,
        Integer size,
        String sortBy,
        Boolean ascending) {
}
