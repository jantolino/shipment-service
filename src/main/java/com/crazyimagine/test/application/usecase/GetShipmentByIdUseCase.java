package com.crazyimagine.test.application.usecase;

import com.crazyimagine.test.application.exception.ApplicationException;
import com.crazyimagine.test.application.port.input.GetShipmentByIdUseCasePort;
import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.port.output.ShipmentRepositoryPort;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementación del caso de uso para obtener un envío por su identificador único. Sigue el patrón
 * hexagonal, donde esta clase es un adaptador primario que implementa el puerto de entrada y
 * utiliza puertos de salida para la persistencia.
 */
public class GetShipmentByIdUseCase implements GetShipmentByIdUseCasePort {

  private static final Logger log = LoggerFactory.getLogger(GetShipmentByIdUseCase.class);

  private final ShipmentRepositoryPort shipmentRepository;

  public GetShipmentByIdUseCase(ShipmentRepositoryPort shipmentRepository) {
    this.shipmentRepository = shipmentRepository;
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public Shipment getShipmentById(UUID id) {

    log.info("getShipmentById - Init with ID: {}", id);

    Shipment shipment =
        shipmentRepository
            .findById(id)
            .orElseThrow(() -> new ApplicationException("Shipment not found"));

    log.info("getShipmentById - End");
    return shipment;
  }
}
