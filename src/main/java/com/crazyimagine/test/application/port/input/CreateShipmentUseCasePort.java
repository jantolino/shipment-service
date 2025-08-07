package com.crazyimagine.test.application.port.input;

import com.crazyimagine.test.application.dto.CreateShipmentCommand;
import com.crazyimagine.test.domain.model.Shipment;

/**
 * Puerto de entrada para el caso de uso de creación de un nuevo envío. Este puerto define el
 * contrato que deben implementar los servicios de la capa de aplicación para crear envíos en el
 * sistema.
 */
public interface CreateShipmentUseCasePort {

  /**
   * Crea un nuevo envío con la información proporcionada.
   *
   * @param command Comando con los datos necesarios para la creación del envío
   * @return El envío creado con su identificador asignado
   */
  Shipment createShipment(CreateShipmentCommand command);
}
