package com.crazyimagine.test.infrastructure.adapter.input.web.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.crazyimagine.test.application.dto.CreateShipmentCommand;
import com.crazyimagine.test.application.dto.CreateShipmentTrackingCommand;
import com.crazyimagine.test.application.dto.ShipmentFilterQuery;
import com.crazyimagine.test.application.dto.UpdateShipmentStatusCommand;
import com.crazyimagine.test.application.port.input.CreateShipmentTrackingUseCasePort;
import com.crazyimagine.test.application.port.input.CreateShipmentUseCasePort;
import com.crazyimagine.test.application.port.input.GetShipmentByIdUseCasePort;
import com.crazyimagine.test.application.port.input.ListShipmentsUseCasePort;
import com.crazyimagine.test.application.port.input.UpdateShipmentStatusUseCasePort;
import com.crazyimagine.test.domain.model.Shipment;
import com.crazyimagine.test.domain.model.ShipmentTracking;
import com.crazyimagine.test.infrastructure.adapter.input.web.api.ShipmentApi;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.CreateShipmentRequestDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentResponseDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentTrackingRequestDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentTrackingResponseDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.UpdateShipmentStatusRequestDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.mapper.ShipmentFilterMapper;
import com.crazyimagine.test.infrastructure.adapter.input.web.mapper.ShipmentRequestMapper;
import com.crazyimagine.test.infrastructure.adapter.input.web.mapper.ShipmentResponseMapper;
import com.crazyimagine.test.infrastructure.adapter.input.web.mapper.ShipmentTrackingRequestMapper;
import com.crazyimagine.test.infrastructure.adapter.input.web.mapper.ShipmentTrackingResponseMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


/**
 * Controlador REST que implementa la API de seguimiento de envíos.
 * Se encarga de recibir las peticiones HTTP, convertir los DTOs de entrada
 * a comandos de aplicación, invocar los casos de uso correspondientes y
 * convertir los resultados a DTOs de respuesta.
 */
@Slf4j
@RestController
@RequiredArgsConstructor
public class ShipmentController implements ShipmentApi {

    private final CreateShipmentTrackingUseCasePort createShipmentTrackingUseCase;
    private final CreateShipmentUseCasePort createShipmentUseCase;
    private final GetShipmentByIdUseCasePort getShipmentByIdUseCase;
    private final ListShipmentsUseCasePort listShipmentsUseCase;
    private final UpdateShipmentStatusUseCasePort updateShipmentStatusUseCase;
    
    private final ShipmentTrackingRequestMapper shipmentTrackingRequestMapper;
    private final ShipmentTrackingResponseMapper shipmentTrackingResponseMapper;
    private final ShipmentRequestMapper shipmentRequestMapper;
    private final ShipmentResponseMapper shipmentResponseMapper;
    private final ShipmentFilterMapper shipmentFilterMapper;
    

    /**
     * {@inheritDoc}
     */
    @Override
    public ResponseEntity<ShipmentTrackingResponseDTO> createShipmentTracking(ShipmentTrackingRequestDTO requestDTO) {
        log.info("createShipmentTracking - Init");
        
        // Convertir el DTO de solicitud a comando de aplicación
        log.debug("call shipmentTrackingRequestMapper.toCommand for shipmentId: {}", requestDTO.getShipmentId());
        CreateShipmentTrackingCommand command = shipmentTrackingRequestMapper.toCommand(requestDTO);
        
        // Invocar el caso de uso
        log.debug("call createShipmentTrackingUseCase.createShipmentTracking");
        ShipmentTracking shipmentTracking = createShipmentTrackingUseCase.createShipmentTracking(command);
        
        // Convertir el resultado a DTO de respuesta
        log.debug("call shipmentTrackingResponseMapper.toResponseDTO");
        ShipmentTrackingResponseDTO responseDTO = shipmentTrackingResponseMapper.toResponseDTO(shipmentTracking);
        
        log.info("createShipmentTracking - End");
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @Override
    public ResponseEntity<ShipmentResponseDTO> createShipment(CreateShipmentRequestDTO requestDTO) {
        log.info("createShipment - Init");
        
        // Convertir el DTO de solicitud a comando de aplicación
        log.debug("call shipmentRequestMapper.toCreateCommand for tracking number: {}", requestDTO.getTrackingNumber());
        CreateShipmentCommand command = shipmentRequestMapper.toCreateCommand(requestDTO);
        
        // Invocar el caso de uso
        log.debug("call createShipmentUseCase.createShipment");
        Shipment shipment = createShipmentUseCase.createShipment(command);
        
        // Convertir el resultado a DTO de respuesta
        log.debug("call shipmentResponseMapper.toResponseDTO");
        ShipmentResponseDTO responseDTO = shipmentResponseMapper.toResponseDTO(shipment);
        
        log.info("createShipment - End");
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @Override
    public ResponseEntity<ShipmentResponseDTO> getShipmentById(UUID shipmentId) {
        log.info("getShipmentById - Init");
        
        // Invocar el caso de uso directamente con el ID
        log.debug("call getShipmentByIdUseCase.getShipmentById for ID: {}", shipmentId);
        Shipment shipment = getShipmentByIdUseCase.getShipmentById(shipmentId);
        
        // Convertir el resultado a DTO de respuesta
        log.debug("call shipmentResponseMapper.toResponseDTO");
        ShipmentResponseDTO responseDTO = shipmentResponseMapper.toResponseDTO(shipment);
        
        log.info("getShipmentById - End");
        return ResponseEntity.ok(responseDTO);
    }

    @Override
    public ResponseEntity<List<ShipmentResponseDTO>> listShipments(
            String status,
            String destination,
            String fromDate,
            String toDate,
            Integer page,
            Integer size,
            String sortBy,
            Boolean ascending) {
        
        log.info("listShipments - Init");
        log.debug("Listing shipments with filters: status={}, destination={}, fromDate={}, toDate={}, page={}, size={}, sortBy={}, ascending={}",
                status, destination, fromDate, toDate, page, size, sortBy, ascending);
        
        // Usar el mapper para convertir los parámetros a un objeto ShipmentFilterQuery
        log.debug("call shipmentFilterMapper.toFilterQuery");
        ShipmentFilterQuery filterQuery = shipmentFilterMapper.toFilterQuery(
                status,
                destination,
                fromDate,
                toDate,
                page,
                size,
                sortBy,
                ascending
        );
        
        // Invocar el caso de uso con los filtros
        log.debug("call listShipmentsUseCase.listShipments");
        List<Shipment> shipments = listShipmentsUseCase.listShipments(filterQuery);
        
        // Convertir la lista a DTOs de respuesta
        log.debug("call shipmentResponseMapper.toResponseDTOList");
        List<ShipmentResponseDTO> responseDTOs = shipmentResponseMapper.toResponseDTOList(shipments);
        
        log.debug("Found {} shipments matching the filter criteria", responseDTOs.size());
        log.info("listShipments - End");
        return ResponseEntity.ok(responseDTOs);
    }
    

    @Override
    public ResponseEntity<ShipmentResponseDTO> updateShipmentStatus(UUID shipmentId, UpdateShipmentStatusRequestDTO requestDTO) {
        log.info("updateShipmentStatus - Init");
        
        // Convertir el DTO de solicitud a comando de aplicación
        log.debug("call shipmentRequestMapper.toUpdateStatusCommand");
        UpdateShipmentStatusCommand command = shipmentRequestMapper.toUpdateStatusCommand(shipmentId, requestDTO);
        
        // Invocar el caso de uso
        log.debug("call updateShipmentStatusUseCase.updateShipmentStatus");
        Shipment updatedShipment = updateShipmentStatusUseCase.updateShipmentStatus(command);
        
        // Convertir el resultado a DTO de respuesta
        log.debug("call shipmentResponseMapper.toResponseDTO");
        ShipmentResponseDTO responseDTO = shipmentResponseMapper.toResponseDTO(updatedShipment);
        
        log.info("updateShipmentStatus - End");
        return ResponseEntity.ok(responseDTO);
    }
}
