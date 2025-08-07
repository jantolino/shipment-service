package com.crazyimagine.test.domain.enums;

import com.crazyimagine.test.domain.exception.BusinessException;

/**
 * Enum que representa los posibles estados de un envío
 */
public enum ShipmentStatus {
    CREATED,
    PROCESSING,
    IN_TRANSIT,
    DELIVERED,
    CANCELLED,
    RETURNED;

    public static ShipmentStatus getShipmentStatus(String status) {
        
        if (status == null) {
            return null;
        }
        
        for (ShipmentStatus s : ShipmentStatus.values()) {
            if (s.name().equalsIgnoreCase(status)) {
                return s;
            }
        }
        
        throw new BusinessException("Invalid shipment status: " + status);
    }
}
