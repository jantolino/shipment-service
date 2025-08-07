package com.crazyimagine.test.infrastructure.adapter.input.web.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para devolver información de seguimiento de envíos en las respuestas de la API.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO for shipment tracking response")
public class ShipmentTrackingResponseDTO {
    
    @Schema(description = "Unique tracking record ID", example = "123e4567-e89b-12d3-a456-426614174000")
    private UUID id;
    
    @Schema(description = "Unique ID of the tracked shipment", example = "123e4567-e89b-12d3-a456-426614174001")
    private UUID shipmentId;
    
    @Schema(description = "Carrier ID or code", example = "CARRIER001")
    private String carrierId;
    
    @Schema(description = "Estimated delivery date and time", example = "2025-12-24T18:00:00")
    private LocalDateTime estimatedDelivery;
    
    @Schema(description = "Actual delivery date and time (if delivered)", example = "2025-12-23T15:30:00")
    private LocalDateTime deliveredAt;
    
    @Schema(description = "Current location of the shipment", example = "Madrid Sorting Center")
    private String currentLocation;
    
    @Schema(description = "Additional information about the shipment status", example = "Delayed due to weather conditions")
    private String statusReason;
    
    @Schema(description = "Creation timestamp of tracking record", example = "2025-08-05T10:15:30")
    private LocalDateTime createdAt;
}
