package com.crazyimagine.test.application.usecase;

import com.crazyimagine.test.application.dto.ShipmentFilterQuery;
import com.crazyimagine.test.application.port.input.ListShipmentsUseCasePort;
import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.port.output.ShipmentRepositoryPort;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementación del caso de uso para listar envíos con filtros. Sigue el patrón hexagonal, donde
 * esta clase es un adaptador primario que implementa el puerto de entrada y utiliza puertos de
 * salida para la persistencia.
 */
public class ListShipmentsUseCase implements ListShipmentsUseCasePort {

  private static final Logger log = LoggerFactory.getLogger(ListShipmentsUseCase.class);

  private final ShipmentRepositoryPort shipmentRepository;

  public ListShipmentsUseCase(ShipmentRepositoryPort shipmentRepository) {
    this.shipmentRepository = shipmentRepository;
  }

  /** {@inheritDoc} */
  @Override
  @Transactional(readOnly = true)
  public List<Shipment> listShipments(ShipmentFilterQuery query) {

    log.info("listShipments - Init");

    log.info("listShipments - Listing shipments with filters: status={}, destination={}, fromDate={}, toDate={}",
            query.status(), query.destination(), query.fromDate(), query.toDate());

    // Aplicar filtros y obtener resultados
    List<Shipment> shipments =
        shipmentRepository.findByFilters(
            query.status() != null ? query.status() : null,
            query.destination() != null ? query.destination() : null,
            query.fromDate() != null ? query.fromDate() : null,
            query.toDate() != null ? query.toDate() : null,
            query.page(),
            query.size(),
            query.sortBy(),
            query.ascending());

    log.info("listShipments - Found {} shipments matching the criteria", shipments.size());

    log.info("listShipments - End");
    return shipments;
  }
}
