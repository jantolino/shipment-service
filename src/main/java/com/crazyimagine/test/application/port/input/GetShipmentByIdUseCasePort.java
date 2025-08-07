package com.crazyimagine.test.application.port.input;

import com.crazyimagine.test.domain.model.Shipment;
import java.util.UUID;

/**
 * Puerto de entrada para el caso de uso de obtención de información de un envío por su ID interno.
 * Este puerto define el contrato para consultar un envío por su identificador UUID.
 */
public interface GetShipmentByIdUseCasePort {

  /**
   * Obtiene un envío específico por su identificador único interno.
   *
   * @param id El identificador UUID del envío a buscar
   * @return Optional con el envío si se encuentra, o vacío si no existe
   */
  Shipment getShipmentById(UUID id);
}
