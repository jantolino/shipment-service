package com.crazyimagine.test.infrastructure.adapter.output.persistence.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA para el almacenamiento del historial de seguimiento de envíos.
 * Se mapea directamente a la tabla "shipment_tracking" definida en schema.sql.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "shipment_tracking")
public class ShipmentTrackingEntity {
    
    @Id
    @Column(name = "uuid", length = 100, nullable = false, unique = true)
    private String uuid;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "shipment_id", referencedColumnName = "uuid", nullable = false)
    private ShipmentEntity shipment;
    
    @Column(name = "carrier_id", length = 50, nullable = false)
    private String carrierId;
    
    @Column(name = "estimated_delivery", nullable = false)
    private LocalDateTime estimatedDelivery;
    
    @Column(name = "delivered_at")
    private LocalDateTime deliveredAt;
    
    @Column(name = "current_location", length = 255, nullable = false)
    private String currentLocation;
    
    @Column(name = "status_reason", length = 500)
    private String statusReason;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
}
