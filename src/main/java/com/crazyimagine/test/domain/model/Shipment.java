package com.crazyimagine.test.domain.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.crazyimagine.test.domain.enums.ShipmentStatus;
import com.crazyimagine.test.domain.exception.BusinessException;

/**
 * Modelo principal que representa un envío logístico.
 * Esta entidad contiene la información básica necesaria para gestionar
 * un envío en el sistema de logística.
 * 
 * Aplica principios de Domain-Driven Design con un modelo rico en comportamiento.
 */
public class Shipment {
    
    // Campos inmutables (no cambian después de la creación)
    private final UUID id;
    private final String trackingNumber;
    private final String senderName;
    private final String recipientName;
    private final String originAddress;
    private final String destinationAddress;
    private final LocalDateTime createdAt;
    private final double weight;
    private final String description;
    private final double shippingCost;
    private ShipmentStatus status;
    private final List<ShipmentTracking> trackingHistory;
    
    /**
     * Constructor privado para creación mediante patrón Builder
     */
    private Shipment(Builder builder) {
        
        this.id = builder.id != null ? builder.id : UUID.randomUUID();
        this.trackingNumber = builder.trackingNumber;
        this.senderName = builder.senderName;
        this.recipientName = builder.recipientName;
        this.originAddress = builder.originAddress;
        this.destinationAddress = builder.destinationAddress;
        this.createdAt = builder.createdAt != null ? builder.createdAt : LocalDateTime.now();
        this.weight = builder.weight;
        this.description = builder.description;
        this.shippingCost = builder.shippingCost;        
        this.status = builder.status != null ? builder.status : ShipmentStatus.CREATED;
        this.trackingHistory = builder.trackingHistory != null ? builder.trackingHistory : new ArrayList<>();
    }
    
    /**
     * Procesa el envío para comenzar su procesamiento logístico.
     * Solo se puede procesar un envío que esté en estado CREATED.
     * 
     * @return true si el envío fue procesado correctamente, false de lo contrario.
     */
    public void processShipment() {
        
        if (this.status != ShipmentStatus.CREATED) {
            throw new BusinessException("Shipment status must be CREATED to process");
        }
        
        this.status = ShipmentStatus.PROCESSING;        
    }
    
    /**
     * Marca el envío como enviado y en tránsito.
     * Solo se puede marcar como enviado un envío que esté en estado PROCESSING.
     */    
    public void markAsShipped() {

        switch (this.status) {
            case CANCELLED, DELIVERED, RETURNED ->
                throw new BusinessException("Shipment status must be PROCESSING to mark as shipped");
        }

        this.status = ShipmentStatus.IN_TRANSIT;
    }
    
    /**
     * Marca el envío como entregado.
     * Solo se puede marcar como entregado un envío que esté en tránsito.
     * 
     */
    public void markAsDelivered() {
        
        if (this.status != ShipmentStatus.IN_TRANSIT) {
            throw new BusinessException("Shipment status must be IN_TRANSIT to mark as delivered");
        }
        
        this.status = ShipmentStatus.DELIVERED;        
    }
    
    /**
     * Marca el envío como cancelado.
     * Solo se puede cancelar un envío que no haya sido entregado o devuelto.
     */
    public void cancel() {
        if (this.status == ShipmentStatus.DELIVERED || this.status == ShipmentStatus.RETURNED) {
            throw new BusinessException("Shipment status must be DELIVERED or RETURNED to cancel");
        }
        
        this.status = ShipmentStatus.CANCELLED;
    }
    
    /**
     * Marca el envío como devuelto.
     * Solo se puede devolver un envío que esté en tránsito o entregado.
     */
    public void markAsReturned() {
        
        if (this.status != ShipmentStatus.IN_TRANSIT && this.status != ShipmentStatus.DELIVERED) {
            throw new BusinessException("Shipment status must be IN_TRANSIT or DELIVERED to mark as returned");
        }
        
        this.status = ShipmentStatus.RETURNED;
    }
    
    
    public UUID getId() {
        return id;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public String getSenderName() {
        return senderName;
    }

    public String getRecipientName() {
        return recipientName;
    }

    public String getOriginAddress() {
        return originAddress;
    }

    public String getDestinationAddress() {
        return destinationAddress;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public double getWeight() {
        return weight;
    }

    public String getDescription() {
        return description;
    }

    public double getShippingCost() {
        return shippingCost;
    }
    
    public ShipmentStatus getStatus() {
        return status;
    }
    
    public List<ShipmentTracking> getTrackingHistory() {
        return trackingHistory;
    }

    public static Builder builder() {
        return new Builder();
    }
    
    /**
     * Builder para la creación de Shipments de manera fluida.     
     * permitiendo inicializar todos los campos y reconstruir el agregado completo.
     */
    public static class Builder {
        
        private UUID id;
        private String trackingNumber;
        private String senderName;
        private String recipientName;
        private String destinationAddress;
        private String originAddress;
        private LocalDateTime createdAt;
        private double weight;
        private String description;
        private double shippingCost;        
        private ShipmentStatus status;
        private List<ShipmentTracking> trackingHistory;
        
        public Builder() {
            this.createdAt = LocalDateTime.now();
            this.weight = 0.0;
            this.description = "";
            this.originAddress = "";
            this.shippingCost = 0.0;            
        }
        
        public Builder withId(UUID id) {
            this.id = id;
            return this;
        }
        
        public Builder withTrackingNumber(String trackingNumber) {
            this.trackingNumber = trackingNumber;
            return this;
        }
        
        public Builder withSenderName(String senderName) {
            this.senderName = senderName;
            return this;
        }
        
        public Builder withRecipientName(String recipientName) {
            this.recipientName = recipientName;
            return this;
        }
        
        public Builder withDestinationAddress(String destinationAddress) {
            this.destinationAddress = destinationAddress;
            return this;
        }
        
        public Builder withOriginAddress(String originAddress) {
            this.originAddress = originAddress;
            return this;
        }
        
        public Builder withCreatedAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        
        public Builder withWeight(double weight) {
            this.weight = weight;
            return this;
        }
        
        public Builder withDescription(String description) {
            this.description = description;
            return this;
        }
        
        public Builder withShippingCost(double shippingCost) {
            this.shippingCost = shippingCost;
            return this;
        }
        
        public Builder withStatus(ShipmentStatus status) {
            this.status = status;
            return this;
        }
        
        public Builder withTrackingHistory(List<ShipmentTracking> trackingHistory) {
            this.trackingHistory = trackingHistory;
            return this;
        }
        
        public Shipment build() {
            return new Shipment(this);
        }
    }
    
}
