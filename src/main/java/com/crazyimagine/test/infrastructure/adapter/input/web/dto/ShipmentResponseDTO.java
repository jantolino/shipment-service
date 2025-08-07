package com.crazyimagine.test.infrastructure.adapter.input.web.dto;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.crazyimagine.test.domain.enums.ShipmentStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para devolver información de envíos en las respuestas de la API.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO for shipment response")
public class ShipmentResponseDTO {
    
    @Schema(description = "Unique shipment ID", example = "123e4567-e89b-12d3-a456-426614174000")
    private UUID id;
    
    @Schema(description = "Shipment tracking number", example = "SHIP-2025-08-001")
    private String trackingNumber;
    
    @Schema(description = "Sender name", example = "John Doe")
    private String senderName;
    
    @Schema(description = "Recipient name", example = "Jane Smith")
    private String recipientName;
    
    @Schema(description = "Origin address", example = "Main Street 123, Madrid")
    private String originAddress;
    
    @Schema(description = "Destination address", example = "Central Avenue 456, Barcelona")
    private String destinationAddress;
    
    @Schema(description = "Current shipment status")
    private ShipmentStatus status;
    
    @Schema(description = "Shipment weight in kilograms", example = "5.2")
    private Double weight;    
    
    
    @Schema(description = "Description of shipment contents", example = "Electronic products")
    private String description;
    
    @Schema(description = "Creation timestamp", example = "2025-08-05T10:15:30")
    private LocalDateTime createdAt;
   
    
    @Schema(description = "Tracking history of the shipment")
    private List<ShipmentTrackingResponseDTO> trackingHistory = new ArrayList<>();
}
