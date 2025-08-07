package com.crazyimagine.test.infrastructure.adapter.input.web.mapper;

import com.crazyimagine.test.application.dto.ShipmentFilterQuery;
import com.crazyimagine.test.domain.enums.ShipmentStatus;
import com.crazyimagine.test.domain.exception.BusinessException;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

/**
 * Mapper para convertir parámetros de request HTTP a objeto de consulta ShipmentFilterQuery.
 * Encapsula la lógica de conversión de tipos y parsing de fechas.
 */
@Component
@Slf4j
public class ShipmentFilterMapper {

    /**
     * Convierte los parámetros de filtrado recibidos en el controlador a un objeto ShipmentFilterQuery
     * que puede ser utilizado directamente por los casos de uso.
     *
     * @param status Estado del envío como string
     * @param destination Destino del envío
     * @param fromDate Fecha de inicio en formato ISO (YYYY-MM-DD)
     * @param toDate Fecha de fin en formato ISO (YYYY-MM-DD)
     * @param page Número de página para paginación
     * @param size Tamaño de página para paginación
     * @param sortBy Campo por el cual ordenar los resultados
     * @param ascending Dirección del ordenamiento (true=ascendente, false=descendente)
     * @return Objeto ShipmentFilterQuery con todos los parámetros convertidos
     */
    public ShipmentFilterQuery toFilterQuery(
            String status,
            String destination,
            String fromDate,
            String toDate,
            Integer page,
            Integer size,
            String sortBy,
            Boolean ascending) {
        
        log.debug("Convirtiendo parámetros de filtro - status: {}, destination: {}, fechas: {} a {}", 
                 status, destination, fromDate, toDate);
        
        // Convertir string de estado a enum ShipmentStatus
        ShipmentStatus shipmentStatus = ShipmentStatus.getShipmentStatus(status);
        
        // Convertir string de fechas a LocalDateTime
        LocalDateTime fromDateTime = parseFromDate(fromDate);
        LocalDateTime toDateTime = parseToDate(toDate);
        
        // Construir y retornar el objeto de filtro
        return new ShipmentFilterQuery(
                shipmentStatus,
                destination,
                fromDateTime,
                toDateTime,
                page,
                size,
                sortBy,
                ascending
        );
    }
    
    /**
     * Convierte un string de fecha "desde" a LocalDateTime configurado al inicio del día.
     *
     * @param fromDate Fecha en formato ISO (YYYY-MM-DD)
     * @return LocalDateTime configurado al inicio del día (00:00:00) o null si hay error o la fecha es null/vacía
     */
    private LocalDateTime parseFromDate(String fromDate) {
        if (fromDate == null || fromDate.isEmpty()) {
            return null;
        }
        
        try {
            return LocalDate.parse(fromDate).atStartOfDay();
        } catch (DateTimeParseException e) {
            log.error("Invalid 'fromDate' format: {}", fromDate);
            throw new BusinessException("Invalid fromDate format: " + fromDate);
        }
    }
    
    /**
     * Convierte un string de fecha "hasta" a LocalDateTime configurado al final del día.
     *
     * @param toDate Fecha en formato ISO (YYYY-MM-DD)
     * @return LocalDateTime configurado al final del día (23:59:59) o null si hay error o la fecha es null/vacía
     */
    private LocalDateTime parseToDate(String toDate) {
        if (toDate == null || toDate.isEmpty()) {
            return null;
        }
        
        try {
            return LocalDate.parse(toDate).atTime(LocalTime.MAX);
        } catch (DateTimeParseException e) {
            log.error("Invalid 'toDate' format: {}", toDate);
            throw new BusinessException("Invalid toDate format: " + toDate);
        }
    }
}
