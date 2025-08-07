package com.crazyimagine.test.application.port.input;

import com.crazyimagine.test.application.dto.CreateShipmentTrackingCommand;
import com.crazyimagine.test.domain.model.ShipmentTracking;

/**
 * Puerto de entrada para el caso de uso de creación de registros de seguimiento de envíos. Este
 * puerto define el contrato que deben implementar los servicios de la capa de aplicación para crear
 * registros de seguimiento independientemente de la actualización del estado del envío.
 */
public interface CreateShipmentTrackingUseCasePort {

  /**
   * Crea un nuevo registro de seguimiento para un envío existente.
   *
   * @param command El comando con los datos necesarios para crear el registro de seguimiento
   * @return Optional con el registro de seguimiento creado si el envío existe, o vacío si no existe
   *     el envío
   */
  ShipmentTracking createShipmentTracking(CreateShipmentTrackingCommand command);
}
