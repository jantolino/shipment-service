-- Script de base de datos H2 para las entidades Shipment y ShipmentTracking
-- Basado en los modelos de dominio de la arquitectura hexagonal

-- Tabla para almacenar los envíos
CREATE TABLE IF NOT EXISTS shipments (    
    uuid VARCHAR(100) NOT NULL PRIMARY KEY,
    tracking_number VARCHAR(50) NOT NULL UNIQUE,
    sender_name VARCHAR(100) NOT NULL,
    recipient_name VARCHAR(100) NOT NULL,
    origin_address VARCHAR(255) NOT NULL,
    destination_address VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    weight DOUBLE NOT NULL,
    description VARCHAR(500),
    shipping_cost DOUBLE NOT NULL,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT chk_status CHECK (status IN ('CREATED', 'PROCESSING', 'IN_TRANSIT', 'DELIVERED', 'CANCELLED', 'RETURNED'))
);

-- Crear índices para la tabla shipments
CREATE INDEX IF NOT EXISTS idx_shipment_uuid ON shipments(uuid);
CREATE INDEX IF NOT EXISTS idx_tracking_number ON shipments(tracking_number);
CREATE INDEX IF NOT EXISTS idx_status ON shipments(status);
CREATE INDEX IF NOT EXISTS idx_created_at ON shipments(created_at);
CREATE INDEX IF NOT EXISTS idx_destination ON shipments(destination_address);

-- Tabla para almacenar el historial de seguimiento de envíos
CREATE TABLE IF NOT EXISTS shipment_tracking (
    uuid VARCHAR(100) NOT NULL PRIMARY KEY,
    shipment_id VARCHAR(100) NOT NULL,
    carrier_id VARCHAR(50) NOT NULL,
    estimated_delivery TIMESTAMP NOT NULL,
    delivered_at TIMESTAMP,
    current_location VARCHAR(255) NOT NULL,
    status_reason VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (shipment_id) REFERENCES shipments(uuid)
);

-- Crear índices para la tabla shipment_tracking
CREATE INDEX IF NOT EXISTS idx_tracking_uuid ON shipment_tracking(uuid);
CREATE INDEX IF NOT EXISTS idx_shipment_id ON shipment_tracking(shipment_id);
CREATE INDEX IF NOT EXISTS idx_carrier ON shipment_tracking(carrier_id);

-- Comentarios sobre las decisiones de diseño:
-- 1. Se utiliza el uuid como clave primaria (PK) en ambas tablas (alineado con el modelo de dominio)
-- 2. Se utiliza el mismo formato de identificador en todas las tablas para consistencia
-- 3. Se utilizan índices para campos frecuentemente utilizados en búsquedas
-- 4. El tipo de dato para status es VARCHAR con constraint CHECK para validar los valores del enum
-- 5. Relación 1:N entre shipments y shipment_tracking mediante FK
-- 6. Se agrega un timestamp created_at en shipment_tracking para ordenar cronológicamente
