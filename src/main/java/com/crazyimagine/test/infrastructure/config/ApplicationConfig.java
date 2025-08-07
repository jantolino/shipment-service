package com.crazyimagine.test.infrastructure.config;

import com.crazyimagine.test.application.port.input.CreateShipmentTrackingUseCasePort;
import com.crazyimagine.test.application.port.input.CreateShipmentUseCasePort;
import com.crazyimagine.test.application.port.input.GetShipmentByIdUseCasePort;
import com.crazyimagine.test.application.port.input.ListShipmentsUseCasePort;
import com.crazyimagine.test.application.port.input.UpdateShipmentStatusUseCasePort;
import com.crazyimagine.test.application.usecase.CreateShipmentTrackingUseCase;
import com.crazyimagine.test.application.usecase.CreateShipmentUseCase;
import com.crazyimagine.test.application.usecase.GetShipmentByIdUseCase;
import com.crazyimagine.test.application.usecase.ListShipmentsUseCase;
import com.crazyimagine.test.application.usecase.UpdateShipmentStatusUseCase;
import com.crazyimagine.test.domain.port.output.RouteSimulationServicePort;
import com.crazyimagine.test.domain.port.output.ShipmentRepositoryPort;
import com.crazyimagine.test.domain.port.output.ShipmentTrackingRepositoryPort;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de los casos de uso de la aplicación.
 * Esta clase sigue el principio de inversión de dependencias de la arquitectura hexagonal,
 * proporcionando implementaciones para los puertos de entrada que la capa de aplicación expone.
 */
@Configuration
public class ApplicationConfig {

    /**
     * Casos de uso para gestión de envíos
     */
    @Bean
    public CreateShipmentUseCasePort createShipmentUseCase(
            ShipmentRepositoryPort shipmentRepository) {
        return new CreateShipmentUseCase(shipmentRepository);
    }

    @Bean
    public GetShipmentByIdUseCasePort getShipmentByIdUseCase(
            ShipmentRepositoryPort shipmentRepository) {        
        return new GetShipmentByIdUseCase(shipmentRepository);
    }

    @Bean
    public ListShipmentsUseCasePort listShipmentsUseCase(
            ShipmentRepositoryPort shipmentRepository) {        
        return new ListShipmentsUseCase(shipmentRepository);
    }

    @Bean
    public UpdateShipmentStatusUseCasePort updateShipmentStatusUseCase(
            ShipmentRepositoryPort shipmentRepository) {        
        return new UpdateShipmentStatusUseCase(shipmentRepository);
    }

    /**
     * Casos de uso para seguimiento de envíos
     */
    @Bean
    public CreateShipmentTrackingUseCasePort createShipmentTrackingUseCase(
            ShipmentRepositoryPort shipmentRepository,
            ShipmentTrackingRepositoryPort shipmentTrackingRepository,
            RouteSimulationServicePort routeSimulationService) {        
        return new CreateShipmentTrackingUseCase(shipmentRepository, shipmentTrackingRepository, routeSimulationService);
    }
}
