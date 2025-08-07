package com.crazyimagine.test.infrastructure.adapter.input.web.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * DTO para recibir solicitudes de creación de seguimiento de envíos.
 */
@Data
@Schema(description = "DTO for shipment tracking request")
public class ShipmentTrackingRequestDTO {
    
    @Schema(description = "Unique ID of the shipment to track", example = "123e4567-e89b-12d3-a456-426614174000")
    @NotNull(message = "El ID del envío es obligatorio")
    private UUID shipmentId;
    
    @Schema(description = "Carrier ID or code", example = "CARRIER001")
    @NotNull(message = "El ID del transportista es obligatorio")
    private String carrierId;
    
    @Schema(description = "Estimated delivery date and time", example = "2025-12-24T18:00:00")
    private LocalDateTime estimatedDelivery;
    
    @Schema(description = "Current location of the shipment", example = "Madrid Sorting Center")
    private String currentLocation;
    
    @Schema(description = "Additional information about the shipment status", example = "Delayed due to weather conditions")
    private String statusReason;
}
