package com.crazyimagine.test.infrastructure.adapter.input.web.mapper;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.model.ShipmentTracking;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentResponseDTO;

/**
 * Mapper para convertir entidades de dominio de envío a DTOs de respuesta.
 */
@Component
public class ShipmentResponseMapper {

    private final ShipmentTrackingResponseMapper trackingMapper;
    
    @Autowired
    public ShipmentResponseMapper(ShipmentTrackingResponseMapper trackingMapper) {
        this.trackingMapper = trackingMapper;
    }

    /**
     * Convierte una entidad de dominio Shipment a un DTO de respuesta.
     * 
     * @param shipment La entidad de dominio a convertir
     * @param trackingHistory Lista opcional de seguimientos asociados al envío
     * @return El DTO de respuesta correspondiente
     */
    public ShipmentResponseDTO toResponseDTO(Shipment shipment, List<ShipmentTracking> trackingHistory) {
        if (shipment == null) {
            return null;
        }
        
        ShipmentResponseDTO responseDTO = new ShipmentResponseDTO();
        responseDTO.setId(shipment.getId());
        responseDTO.setTrackingNumber(shipment.getTrackingNumber());
        responseDTO.setSenderName(shipment.getSenderName());
        responseDTO.setRecipientName(shipment.getRecipientName());
        responseDTO.setOriginAddress(shipment.getOriginAddress());
        responseDTO.setDestinationAddress(shipment.getDestinationAddress());
        responseDTO.setStatus(shipment.getStatus());
        responseDTO.setWeight(shipment.getWeight());
        responseDTO.setDescription(shipment.getDescription());
        responseDTO.setCreatedAt(shipment.getCreatedAt()); 
        
        // Si hay historial de seguimiento disponible, lo asignamos al DTO
        if (trackingHistory != null && !trackingHistory.isEmpty()) {
            responseDTO.setTrackingHistory(trackingMapper.toResponseDTOList(trackingHistory));
        }
        
        return responseDTO;
    }
    
    /**
     * Sobrecarga del método toResponseDTO sin historial de seguimiento.
     * 
     * @param shipment La entidad de dominio a convertir
     * @return El DTO de respuesta correspondiente
     */
    public ShipmentResponseDTO toResponseDTO(Shipment shipment) {
        return toResponseDTO(shipment, shipment.getTrackingHistory());
    }
    
    /**
     * Convierte una lista de entidades de dominio Shipment a una lista de DTOs de respuesta.
     * 
     * @param shipments La lista de entidades de dominio a convertir
     * @return La lista de DTOs de respuesta correspondiente
     */
    public List<ShipmentResponseDTO> toResponseDTOList(List<Shipment> shipments) {
        if (shipments == null) {
            return Collections.emptyList();
        }
        
        return shipments.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
