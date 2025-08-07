package com.crazyimagine.test.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

import com.crazyimagine.test.domain.exception.BusinessException;

/**
 * Clase que encapsula toda la información relacionada con el seguimiento
 * de un envío a lo largo de su ciclo de vida.
 * 
 * Contiene datos de seguimiento que cambian a medida que el envío avanza 
 * por las diferentes etapas del proceso logístico.
 */
public class ShipmentTracking {

    private final UUID id;
    private final UUID shipmentId;
    private final String carrierId;
    private final LocalDateTime estimatedDelivery;
    private final LocalDateTime deliveredAt;
    private final String currentLocation;    
    private String statusReason;
    private final LocalDateTime createdAt;

    /**
     * Constructor privado para creación mediante patrón Builder
     * @throws IllegalArgumentException si alguno de los campos requeridos es nulo
     */
    private ShipmentTracking(Builder builder) {
        // Validar todos los campos obligatorios en un solo método
        validateRequiredFields(builder);
        
        this.id = builder.id != null ? builder.id : UUID.randomUUID();
        this.shipmentId = builder.shipmentId;
        this.carrierId = builder.carrierId;
        this.estimatedDelivery = builder.estimatedDelivery;
        this.deliveredAt = builder.deliveredAt;
        this.currentLocation = builder.currentLocation;
        this.statusReason = builder.statusReason;
        this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
    }
    
    /**
     * Valida que los campos obligatorios no sean nulos
     * @param carrierId ID del transportista
     * @param estimatedDelivery Fecha estimada de entrega
     * @param currentLocation Ubicación actual
     * @throws IllegalArgumentException si algún campo obligatorio es nulo
     */
    private void validateRequiredFields(Builder builder) {
        
        if (builder.shipmentId  == null)     {
            throw new BusinessException("shipmentId cannot be null");
        }

        if (builder.carrierId == null) {
            throw new BusinessException("carrierId cannot be null");
        }
        
        if (builder.estimatedDelivery == null) {
            throw new BusinessException("estimatedDelivery cannot be null");
        }
        
        if (builder.currentLocation == null) {
            throw new BusinessException("currentLocation cannot be null");
        }

        if(builder.deliveredAt == null) {
            throw new BusinessException("deliveredAt cannot be null");
        }
    }
    
    
    public UUID getId() {
        return id;
    }
    
    public String getCarrierId() {
        return carrierId;
    }

    public LocalDateTime getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public String getStatusReason() {
        return statusReason;
    }
    
    public UUID getShipmentId() {
        return shipmentId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }
  
    /**
     * Builder para la creación de ShipmentTracking de manera fluida.
     */
    public static class Builder {
        private UUID id;
        private String carrierId;
        private LocalDateTime estimatedDelivery;
        private LocalDateTime deliveredAt;
        private String currentLocation;
        private String statusReason;        
        private UUID shipmentId;
        private LocalDateTime createdAt;

        public Builder() {
        }
        
        public Builder withId(UUID id) {
            this.id = id;
            return this;
        }
        
        public Builder withShipmentId(UUID shipmentId) {
            this.shipmentId = shipmentId;
            return this;
        }

        public Builder withCarrierId(String carrierId) {
            this.carrierId = carrierId;
            return this;
        }

        public Builder withEstimatedDelivery(LocalDateTime estimatedDelivery) {
            this.estimatedDelivery = estimatedDelivery;
            return this;
        }

        public Builder withDeliveredAt(LocalDateTime deliveredAt) {
            this.deliveredAt = deliveredAt;
            return this;
        }

        public Builder withCurrentLocation(String currentLocation) {
            this.currentLocation = currentLocation;
            return this;
        }

        public Builder withStatusReason(String statusReason) {
            this.statusReason = statusReason;
            return this;
        }

        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public ShipmentTracking build() {
            return new ShipmentTracking(this);
        }
    }
}
