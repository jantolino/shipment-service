package com.crazyimagine.test.application.usecase;

import com.crazyimagine.test.application.dto.UpdateShipmentStatusCommand;
import com.crazyimagine.test.application.exception.ApplicationException;
import com.crazyimagine.test.application.port.input.UpdateShipmentStatusUseCasePort;
import com.crazyimagine.test.domain.exception.BusinessException;
import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.port.output.ShipmentRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementación del caso de uso para actualizar el estado de un envío. Sigue el patrón hexagonal,
 * donde esta clase es un adaptador primario que implementa el puerto de entrada y utiliza puertos
 * de salida para la persistencia.
 */
public class UpdateShipmentStatusUseCase implements UpdateShipmentStatusUseCasePort {

  private static final Logger log = LoggerFactory.getLogger(UpdateShipmentStatusUseCase.class);

  private final ShipmentRepositoryPort shipmentRepository;

  public UpdateShipmentStatusUseCase(ShipmentRepositoryPort shipmentRepository) {
    this.shipmentRepository = shipmentRepository;
  }

  /** {@inheritDoc} */
  @Override
  public Shipment updateShipmentStatus(UpdateShipmentStatusCommand command) {

    log.info("updateShipmentStatus - Init");

    try {

      // Buscar el envío por su ID
      Shipment shipment =
          shipmentRepository
              .findById(command.shipmentId())
              .orElseThrow(() -> new ApplicationException("Shipment not found"));

      switch (command.newStatus()) {
        case PROCESSING:
          shipment.processShipment();
          break;

        case IN_TRANSIT:
          shipment.markAsShipped();
          break;

        case DELIVERED:
          shipment.markAsDelivered();
          break;

        case CANCELLED:
          shipment.cancel();
          break;

        case RETURNED:
          shipment.markAsReturned();
          break;

        default:
          throw new ApplicationException("ShipmentStatus not found");
      }

      log.debug(
          "updateShipmentStatus - Updating status for shipment ID: {} to: {}",
          command.shipmentId(),
          command.newStatus());

      // Guardar el envío actualizado
      Shipment updatedShipment = shipmentRepository.save(shipment);
      log.info("Shipment status updated successfully for ID: {}", updatedShipment.getId());

      log.info("updateShipmentStatus - End");
      return updatedShipment;

    } catch (Exception e) {

      log.error(
          "updateShipmentStatus - Error updating status for shipment ID: {} to: {}, error: {}",
          command.shipmentId(),
          command.newStatus(),
          e.getMessage());

      switch (e) {
        case ApplicationException applicationException:
          throw applicationException;

        case BusinessException businessException:
          throw businessException;

        default:
          ApplicationException applicationException =
              new ApplicationException(
                  "APPLICATION_ERROR",
                  "Error updating status for shipment ID: "
                      + command.shipmentId()
                      + " to: "
                      + command.newStatus(),
                  e);
          throw applicationException;
      }
    }
  }
}
