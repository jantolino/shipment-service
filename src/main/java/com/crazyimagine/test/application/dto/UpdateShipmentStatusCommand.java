package com.crazyimagine.test.application.dto;

import com.crazyimagine.test.domain.enums.ShipmentStatus;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

/**
 * Comando que encapsula los datos necesarios para actualizar el estado de un envío. Sigue el patrón
 * Command y se enfoca exclusivamente en la actualización del estado del envío, no en la creación de
 * registros de seguimiento.
 */
public record UpdateShipmentStatusCommand(

        @NotNull(message = "shipmentId is required")
        UUID shipmentId,

        @NotNull(message = "newStatus is required")
        ShipmentStatus newStatus) {

}
