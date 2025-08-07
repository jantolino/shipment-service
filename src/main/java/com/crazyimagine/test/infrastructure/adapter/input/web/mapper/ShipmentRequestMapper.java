package com.crazyimagine.test.infrastructure.adapter.input.web.mapper;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.crazyimagine.test.application.dto.CreateShipmentCommand;
import com.crazyimagine.test.application.dto.UpdateShipmentStatusCommand;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.CreateShipmentRequestDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.UpdateShipmentStatusRequestDTO;

/**
 * Mapper para convertir objetos DTO de solicitudes relacionadas con envíos a comandos de aplicación.
 */
@Component
public class ShipmentRequestMapper {

    /**
     * Convierte un DTO de solicitud de creación de envío a un comando de aplicación.
     * 
     * @param requestDTO El DTO de solicitud con los datos para crear un envío
     * @return El comando de aplicación correspondiente
     */
    public CreateShipmentCommand toCreateCommand(CreateShipmentRequestDTO requestDTO) {
        if (requestDTO == null) {
            return null;
        }
        
        return new CreateShipmentCommand(
            requestDTO.getTrackingNumber(),
            requestDTO.getSenderName(),
            requestDTO.getRecipientName(),
            requestDTO.getOriginAddress(),
            requestDTO.getDestinationAddress(),
            requestDTO.getWeight(),
            requestDTO.getDescription(),
            requestDTO.getShippingCost()
        );
    }
    
    /**
     * Convierte un DTO de solicitud de actualización de estado de envío a un comando de aplicación.
     * 
     * @param shipmentId ID del envío a actualizar
     * @param requestDTO El DTO de solicitud con los datos para actualizar el estado
     * @return El comando de aplicación correspondiente
     */
    public UpdateShipmentStatusCommand toUpdateStatusCommand(UUID shipmentId, UpdateShipmentStatusRequestDTO requestDTO) {
        if (requestDTO == null || shipmentId == null) {
            return null;
        }
        
        // UpdateShipmentStatusCommand solo acepta shipmentId (UUID) y newStatus (ShipmentStatus)
        return new UpdateShipmentStatusCommand(shipmentId, requestDTO.getStatus());
    }
}
