package com.crazyimagine.test.infrastructure.adapter.output.persistence.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.crazyimagine.test.domain.enums.ShipmentStatus;

/**
 * Entidad JPA para el almacenamiento de los envíos en la base de datos.
 * Se mapea directamente a la tabla "shipments" definida en schema.sql.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "shipments")
public class ShipmentEntity {
    
    @Id
    @Column(name = "uuid", length = 100, nullable = false, unique = true)
    private String uuid;
    
    @Column(name = "tracking_number", length = 50, nullable = false, unique = true)
    private String trackingNumber;
    
    @Column(name = "sender_name", length = 100, nullable = false)
    private String senderName;
    
    @Column(name = "recipient_name", length = 100, nullable = false)
    private String recipientName;
    
    @Column(name = "origin_address", length = 255, nullable = false)
    private String originAddress;
    
    @Column(name = "destination_address", length = 255, nullable = false)
    private String destinationAddress;
    
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "weight", nullable = false)
    private Double weight;
    
    @Column(name = "description", length = 500)
    private String description;
    
    @Column(name = "shipping_cost", nullable = false)
    private Double shippingCost;
    
    @Column(name = "status", length = 20, nullable = false)
    @Enumerated(EnumType.STRING)
    private ShipmentStatus status;
    
    @OneToMany(mappedBy = "shipment", cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
    private List<ShipmentTrackingEntity> trackingHistory = new ArrayList<>();
}
