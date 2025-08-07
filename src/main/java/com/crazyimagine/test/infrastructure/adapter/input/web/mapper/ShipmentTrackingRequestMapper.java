package com.crazyimagine.test.infrastructure.adapter.input.web.mapper;

import org.springframework.stereotype.Component;

import com.crazyimagine.test.application.dto.CreateShipmentTrackingCommand;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentTrackingRequestDTO;

/**
 * Mapper para convertir objetos DTO de solicitud de seguimiento a comandos de aplicación.
 */
@Component
public class ShipmentTrackingRequestMapper {
    
    /**
     * Convierte un DTO de solicitud de seguimiento a un comando de creación de seguimiento.
     * 
     * @param requestDTO El DTO de solicitud con los datos para crear un seguimiento
     * @return El comando de aplicación correspondiente
     */
    public CreateShipmentTrackingCommand toCommand(ShipmentTrackingRequestDTO requestDTO) {
        if (requestDTO == null) {
            return null;
        }
        
        return new CreateShipmentTrackingCommand(
            requestDTO.getShipmentId(),
            requestDTO.getCarrierId(),
            requestDTO.getEstimatedDelivery(),
            requestDTO.getCurrentLocation(),
            requestDTO.getStatusReason()
        );
    }
}
