package com.crazyimagine.test.application.usecase;

import com.crazyimagine.test.application.dto.CreateShipmentCommand;
import com.crazyimagine.test.application.exception.ApplicationException;
import com.crazyimagine.test.application.port.input.CreateShipmentUseCasePort;
import com.crazyimagine.test.domain.exception.BusinessException;
import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.port.output.ShipmentRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementación del caso de uso para la creación de nuevos envíos. Sigue el patrón hexagonal,
 * donde esta clase es un adaptador primario que implementa el puerto de entrada y utiliza puertos
 * de salida para la persistencia.
 */
public class CreateShipmentUseCase implements CreateShipmentUseCasePort {

  private static final Logger log = LoggerFactory.getLogger(CreateShipmentUseCase.class);

  private final ShipmentRepositoryPort shipmentRepository;

  public CreateShipmentUseCase(ShipmentRepositoryPort shipmentRepository) {
    this.shipmentRepository = shipmentRepository;
  }

  /** {@inheritDoc} */
  @Override
  public Shipment createShipment(CreateShipmentCommand command) {

    log.info("createShipment - Init");

    try {

      Shipment shipment =
          Shipment.builder()
              .withTrackingNumber(command.trackingNumber())
              .withSenderName(command.senderName())
              .withRecipientName(command.recipientName())
              .withOriginAddress(command.originAddress())
              .withDestinationAddress(command.destinationAddress())
              .withWeight(command.weight())
              .withDescription(command.description())
              .withShippingCost(command.shippingCost())
              .build();

      Shipment savedShipment = shipmentRepository.save(shipment);
      log.info("createShipment - Shipment created successfully with ID: {}", savedShipment.getId());

      log.info("createShipment - End");
      return savedShipment;

    } catch (Exception e) {
      log.error(
          "createShipment - Error creating shipment with tracking number: {}, error: {}",
          command.trackingNumber(),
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
                  "Error creating shipment with tracking number: " + command.trackingNumber(),
                  e);
          throw applicationException;
      }
    }
  }
}
