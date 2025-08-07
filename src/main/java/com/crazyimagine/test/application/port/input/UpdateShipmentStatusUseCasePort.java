package com.crazyimagine.test.application.port.input;

import com.crazyimagine.test.application.dto.UpdateShipmentStatusCommand;
import com.crazyimagine.test.domain.model.Shipment;

/**
 * Puerto de entrada para el caso de uso de actualización de estado de un envío. Este puerto define
 * el contrato que deben implementar los servicios de la capa de aplicación para actualizar el
 * estado y la información de seguimiento de los envíos.
 */
public interface UpdateShipmentStatusUseCasePort {

  /**
   * Actualiza el estado de un envío existente y añade un nuevo registro de seguimiento.
   *
   * @param command El comando con los datos de actualización
   * @return Optional con el envío actualizado si se encuentra y actualiza, o vacío si no se
   *     encuentra
   */
  Shipment updateShipmentStatus(UpdateShipmentStatusCommand command);
}
