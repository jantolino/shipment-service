package com.crazyimagine.test.application.port.input;

import com.crazyimagine.test.application.dto.ShipmentFilterQuery;
import com.crazyimagine.test.domain.model.Shipment;
import java.util.List;

/**
 * Puerto de entrada para el caso de uso de listado de envíos con filtros. Este puerto define el
 * contrato que deben implementar los servicios de la capa de aplicación para buscar y filtrar
 * envíos según diversos criterios.
 */
public interface ListShipmentsUseCasePort {

  /**
   * Lista envíos aplicando los filtros especificados en el comando. Si un filtro no está
   * establecido (es null), no se aplica ese criterio.
   *
   * @param query El objeto de consulta con los filtros a aplicar
   * @return Lista de envíos que cumplen con los criterios de filtrado
   */
  List<Shipment> listShipments(ShipmentFilterQuery query);
}
