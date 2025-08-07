package com.crazyimagine.test.infrastructure.adapter.input.web.dto;

import com.crazyimagine.test.domain.enums.ShipmentStatus;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para recibir solicitudes de actualización de estado de envíos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO for updating shipment status")
public class UpdateShipmentStatusRequestDTO {
    
    @Schema(description = "New status for the shipment")
    @NotNull(message = "status is required")
    private ShipmentStatus status;
    
    @Schema(description = "Additional information about the status change", example = "Delayed due to weather conditions")
    private String statusReason;
    
    @Schema(description = "Current location of the shipment", example = "Madrid Sorting Center")
    private String currentLocation;
}
