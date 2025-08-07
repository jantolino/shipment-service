package com.crazyimagine.test.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Comando que encapsula los datos necesarios para crear una nueva entrada de seguimiento de envío.
 * Sigue el patrón Command para encapsular la solicitud de creación de registro de seguimiento.
 */
public record CreateShipmentTrackingCommand(

        @NotNull(message = "shipmentId is required")
        UUID shipmentId,

        @NotBlank(message = "carrierId is required")
        String carrierId,

        @NotNull(message = "estimatedDelivery is required")
        LocalDateTime estimatedDelivery,

        @NotBlank(message = "currentLocation is required")
        String currentLocation,

        String statusReason) {

}
