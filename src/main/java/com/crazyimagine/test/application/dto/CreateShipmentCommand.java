package com.crazyimagine.test.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

/**
 * Comando que encapsula los datos necesarios para crear un nuevo envío. Sigue el patrón Command
 * para encapsular la solicitud de creación.
 */
public record CreateShipmentCommand(

        @NotBlank(message = "trackingNumber is required")
        String trackingNumber,

        @NotBlank(message = "senderName is required")
        String senderName,

        @NotBlank(message = "recipientName is required")
        String recipientName,

        @NotBlank(message = "originAddress is required")
        String originAddress,

        @NotBlank(message = "destinationAddress is required")
        String destinationAddress,

        @Positive(message = "weight must be greater than zero")
        double weight,

        String description,

        @Positive(message = "shippingCost must be greater than zero")
        double shippingCost) {

}
