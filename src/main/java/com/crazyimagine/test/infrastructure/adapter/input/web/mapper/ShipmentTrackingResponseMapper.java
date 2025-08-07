package com.crazyimagine.test.infrastructure.adapter.input.web.mapper;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.crazyimagine.test.domain.model.ShipmentTracking;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentTrackingResponseDTO;

/**
 * Mapper para convertir entidades de dominio de seguimiento a DTOs de respuesta.
 */
@Component
public class ShipmentTrackingResponseMapper {

    /**
     * Convierte una entidad de dominio ShipmentTracking a un DTO de respuesta.
     * 
     * @param shipmentTracking La entidad de dominio a convertir
     * @return El DTO de respuesta correspondiente
     */
    public ShipmentTrackingResponseDTO toResponseDTO(ShipmentTracking shipmentTracking) {
        if (shipmentTracking == null) {
            return null;
        }
        
        ShipmentTrackingResponseDTO responseDTO = new ShipmentTrackingResponseDTO();
        responseDTO.setId(shipmentTracking.getId());
        responseDTO.setShipmentId(shipmentTracking.getShipmentId());
        responseDTO.setCarrierId(shipmentTracking.getCarrierId());
        responseDTO.setEstimatedDelivery(shipmentTracking.getEstimatedDelivery());
        responseDTO.setDeliveredAt(shipmentTracking.getDeliveredAt());
        responseDTO.setCurrentLocation(shipmentTracking.getCurrentLocation());
        responseDTO.setStatusReason(shipmentTracking.getStatusReason());
        responseDTO.setCreatedAt(shipmentTracking.getCreatedAt());
        
        return responseDTO;
    }
    
    /**
     * Convierte una lista de entidades de dominio ShipmentTracking a una lista de DTOs de respuesta.
     * 
     * @param trackings La lista de entidades de dominio a convertir
     * @return La lista de DTOs de respuesta correspondiente
     */
    public List<ShipmentTrackingResponseDTO> toResponseDTOList(List<ShipmentTracking> trackings) {
        if (trackings == null) {
            return Collections.emptyList();
        }
        
        return trackings.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
