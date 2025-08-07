package com.crazyimagine.test.application.usecase;

import com.crazyimagine.test.application.dto.CreateShipmentTrackingCommand;
import com.crazyimagine.test.application.exception.ApplicationException;
import com.crazyimagine.test.application.port.input.CreateShipmentTrackingUseCasePort;
import com.crazyimagine.test.domain.exception.BusinessException;
import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.model.ShipmentTracking;
import com.crazyimagine.test.domain.port.output.RouteSimulationServicePort;
import com.crazyimagine.test.domain.port.output.ShipmentRepositoryPort;
import com.crazyimagine.test.domain.port.output.ShipmentTrackingRepositoryPort;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

/**
 * Implementación del caso de uso para la creación de registros de seguimiento de envíos. Sigue el
 * patrón hexagonal, donde esta clase es un adaptador primario que implementa el puerto de entrada y
 * utiliza puertos de salida para la persistencia.
 */
public class CreateShipmentTrackingUseCase implements CreateShipmentTrackingUseCasePort {

  private static final Logger log = LoggerFactory.getLogger(CreateShipmentTrackingUseCase.class);

  private final ShipmentRepositoryPort shipmentRepository;
  private final ShipmentTrackingRepositoryPort trackingRepository;
  private final RouteSimulationServicePort routeSimulationService;

  public CreateShipmentTrackingUseCase(
      ShipmentRepositoryPort shipmentRepository,
      ShipmentTrackingRepositoryPort trackingRepository,
      RouteSimulationServicePort routeSimulationService) {
    this.shipmentRepository = shipmentRepository;
    this.trackingRepository = trackingRepository;
    this.routeSimulationService = routeSimulationService;
  }

  /** {@inheritDoc} */
  @Override
  @Transactional
  public ShipmentTracking createShipmentTracking(CreateShipmentTrackingCommand command) {

    log.info("createShipmentTracking - Init");

    try {

      // Verificar que el envío existe antes de crear su seguimiento
      Shipment shipment =
          shipmentRepository
              .findById(command.shipmentId())
              .orElseThrow(() -> new ApplicationException("Shipment not found"));

      // Simular la ruta y calcular tiempos estimados usando el servicio de simulación
      log.debug("createShipmentTracking - Simulating delivery route for shipment from {} to {}", shipment.getOriginAddress(), shipment.getDestinationAddress());

      // Calcular la distancia entre origen y destino
      double distance =
          routeSimulationService.calculateDistance(
              shipment.getOriginAddress(), shipment.getDestinationAddress());
      log.info("createShipmentTracking - Calculated distance for shipment {}: {} km", shipment.getId(), distance);

      // Generar los puntos intermedios de la ruta
      String[] waypoints =
          routeSimulationService.generateRouteWaypoints(
              shipment.getOriginAddress(), shipment.getDestinationAddress());
      log.debug("createShipmentTracking - Generated {} waypoints for the delivery route", waypoints.length);

      // Calcular el tiempo estimado de entrega basado en la distancia y el peso
      LocalDateTime estimatedDelivery =
          routeSimulationService.simulateDeliveryTime(
              shipment.getOriginAddress(), shipment.getDestinationAddress(), shipment.getWeight());
      log.info("createShipmentTracking - Estimated delivery time for shipment {}: {}", shipment.getId(), estimatedDelivery);

      // Crear el objeto de seguimiento usando el builder de ShipmentTracking
      ShipmentTracking tracking =
          ShipmentTracking.builder()
              .withShipmentId(shipment.getId())
              .withCarrierId(command.carrierId())
              .withEstimatedDelivery(
                  estimatedDelivery) // Usamos el tiempo estimado calculado por el servicio
              .withCurrentLocation(command.currentLocation())
              .withDeliveredAt(LocalDateTime.now())
              .withStatusReason(command.statusReason())
              .build();

      // Guardar el registro de seguimiento
      ShipmentTracking savedTracking = trackingRepository.save(tracking);
      log.info("createShipmentTracking - Tracking record created successfully with ID: {} for shipment: {}", savedTracking.getId(), command.shipmentId());

      log.info("createShipmentTracking - End");
      return savedTracking;

    } catch (Exception e) {

      log.error("createShipmentTracking - Error creating tracking record for shipment: {}, error: {}", command.shipmentId(), e);

      switch (e) {
        case ApplicationException applicationException:
          throw applicationException;

        case BusinessException businessException:
          throw businessException;

        default:
          throw new ApplicationException(
              "APPLICATION_ERROR",
              "Error creating tracking record for shipment: " + command.shipmentId(),
              e);
      }
    }
  }
}
