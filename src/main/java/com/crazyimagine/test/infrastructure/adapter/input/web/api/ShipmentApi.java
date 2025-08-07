package com.crazyimagine.test.infrastructure.adapter.input.web.api;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.crazyimagine.test.infrastructure.adapter.input.web.dto.CreateShipmentRequestDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentResponseDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentTrackingRequestDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.ShipmentTrackingResponseDTO;
import com.crazyimagine.test.infrastructure.adapter.input.web.dto.UpdateShipmentStatusRequestDTO;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

import jakarta.validation.Valid;

/**
 * API for shipment management and tracking.
 * Defines REST endpoints to cover all available use cases related to
 * shipments and their tracking.
 */
@RequestMapping("/api/shipments")
@Tag(name = "Shipment Management", description = "API for managing shipments and tracking")
public interface ShipmentApi {
    
    /**
     * Creates a new shipment.
     * Implements CreateShipmentUseCase.
     * 
     * @param requestDTO DTO with shipment creation information
     * @return DTO with created shipment information
     */
    @Operation(summary = "Create new shipment",
            description = "Creates a new shipment in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Shipment created successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ShipmentResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PostMapping
    ResponseEntity<ShipmentResponseDTO> createShipment(
            @Parameter(description = "Shipment information to create", required = true)
            @Valid @RequestBody CreateShipmentRequestDTO requestDTO);
    
    /**
     * Gets a shipment by its ID.
     * Implements GetShipmentByIdUseCase.
     * 
     * @param shipmentId Unique ID of the shipment to query
     * @return DTO with the found shipment information
     */
    @Operation(summary = "Get shipment by ID",
            description = "Returns detailed information of a specific shipment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Shipment found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ShipmentResponseDTO.class))),
            @ApiResponse(responseCode = "404", description = "Shipment not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/{shipmentId}")
    ResponseEntity<ShipmentResponseDTO> getShipmentById(
            @Parameter(description = "ID único del envío", required = true, example = "123e4567-e89b-12d3-a456-426614174000")
            @PathVariable UUID shipmentId);
    
    /**
     * Gets a filtered list of shipments with pagination support.
     * Implements ListShipmentsUseCase.
     * 
     * @param status Optional filter by shipment status
     * @param destination Optional filter by destination address
     * @param fromDate Optional filter for shipments created after this date (format: yyyy-MM-dd)
     * @param toDate Optional filter for shipments created before this date (format: yyyy-MM-dd)
     * @param page Page number for pagination (zero-based)
     * @param size Page size for pagination
     * @param sortBy Field name to sort by
     * @param ascending Sort direction (true=ascending, false=descending)
     * @return List of DTOs with information of shipments matching criteria
     */
    @Operation(summary = "List shipments with filters",
            description = "Returns a list of shipments filtered by the provided criteria with pagination support")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Shipment list retrieved successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ShipmentResponseDTO.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    ResponseEntity<List<ShipmentResponseDTO>> listShipments(
            @Parameter(description = "Filter by shipment status", example = "PENDING") 
            @RequestParam(required = false) String status,
            @Parameter(description = "Filter by destination address", example = "Madrid")
            @RequestParam(required = false) String destination,
            @Parameter(description = "Filter by shipments created after this date (format: yyyy-MM-dd)", example = "2025-01-01")
            @RequestParam(required = false) String fromDate,
            @Parameter(description = "Filter by shipments created before this date (format: yyyy-MM-dd)", example = "2025-12-31")
            @RequestParam(required = false) String toDate,
            @Parameter(description = "Page number (zero-based)", example = "0")
            @RequestParam(required = false, defaultValue = "0") Integer page,
            @Parameter(description = "Page size", example = "20")
            @RequestParam(required = false, defaultValue = "20") Integer size,
            @Parameter(description = "Field to sort by", example = "createdAt")
            @RequestParam(required = false, defaultValue = "createdAt") String sortBy,
            @Parameter(description = "Sort direction (true=ascending, false=descending)", example = "false")
            @RequestParam(required = false, defaultValue = "false") Boolean ascending);
    
    /**
     * Updates the status of an existing shipment.
     * Implements UpdateShipmentStatusUseCase.
     * 
     * @param shipmentId Unique ID of the shipment to update
     * @param requestDTO DTO with the new status information
     * @return DTO with updated shipment information
     */
    @Operation(summary = "Update shipment status",
            description = "Updates the status of an existing shipment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Shipment status updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ShipmentResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "404", description = "Shipment not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @PutMapping("/{shipmentId}/status")
    ResponseEntity<ShipmentResponseDTO> updateShipmentStatus(
            @Parameter(description = "Unique ID of the shipment to update", required = true, example = "123e4567-e89b-12d3-a456-426614174000")
            @PathVariable UUID shipmentId,
            @Parameter(description = "New status information", required = true)
            @Valid @RequestBody UpdateShipmentStatusRequestDTO requestDTO);

    /**
     * Creates a new tracking record for an existing shipment.
     * Implements CreateShipmentTrackingUseCase.
     * 
     * @param requestDTO DTO with information to create the tracking record
     * @return DTO with created tracking record information
     */
    @Operation(summary = "Create new tracking record",
            description = "Creates a new tracking record for an existing shipment")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Tracking record created successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = ShipmentTrackingResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "404", description = "Shipment not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })    
    @PostMapping("/tracking")
    ResponseEntity<ShipmentTrackingResponseDTO> createShipmentTracking(
            @Parameter(description = "Tracking information to create", required = true)
            @Valid @RequestBody ShipmentTrackingRequestDTO requestDTO);
}
