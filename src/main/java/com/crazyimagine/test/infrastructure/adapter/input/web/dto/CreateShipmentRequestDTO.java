package com.crazyimagine.test.infrastructure.adapter.input.web.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para recibir solicitudes de creación de envíos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO for shipment creation requests")
public class CreateShipmentRequestDTO {
    
    @Schema(description = "Tracking number for the shipment", example = "TRACK123456")
    @NotEmpty(message = "trackingNumber is required")
    private String trackingNumber;
    
    @Schema(description = "Name of the sender", example = "John Doe")
    @NotEmpty(message = "senderName is required")
    private String senderName;
    
    @Schema(description = "Name of the recipient", example = "Jane Smith")
    @NotEmpty(message = "recipientName is required")
    private String recipientName;
    
    @Schema(description = "Origin address", example = "Main Street 123, Madrid")
    @NotEmpty(message = "originAddress is required")
    private String originAddress;
    
    @Schema(description = "Destination address", example = "Central Avenue 456, Barcelona")
    @NotEmpty(message = "destinationAddress is required")
    private String destinationAddress;
    
    @Schema(description = "Shipment weight in kilograms", example = "5.2")
    @Positive(message = "weight must be greater than zero")
    private double weight;
    
    @Schema(description = "Description of shipment contents", example = "Electronic products")
    private String description;

    @Schema(description = "Shipping cost", example = "10.5")
    @Positive(message = "shippingCost must be greater than zero")
    private double shippingCost;
}
