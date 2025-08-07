package com.crazyimagine.test.infrastructure.adapter.output.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.stereotype.Component;

import com.crazyimagine.test.domain.port.output.RouteSimulationServicePort;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Adaptador para el servicio de simulación de rutas.
 * Implementa el puerto de salida RouteSimulationServicePort y provee
 * una simulación básica de cálculos de entrega, distancia y costos.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class RouteSimulationServiceAdapter implements RouteSimulationServicePort {
    
    private final Random random = new Random();
    
    /**
     * {@inheritDoc}
     */
    @Override
    public LocalDateTime simulateDeliveryTime(String origin, String destination, double weight) {
        log.debug("Simulando tiempo de entrega desde {} hasta {}, peso: {}kg", origin, destination, weight);
        // Simulación: entre 1 y 5 días para entrega dependiendo del peso y distancia
        double distance = calculateDistance(origin, destination);
        int daysToAdd = (int) Math.ceil(distance / 100) + (weight > 10 ? 2 : 1);
        // Limitamos entre 1 y 7 días
        daysToAdd = Math.max(1, Math.min(daysToAdd, 7));
        
        return LocalDateTime.now().plusDays(daysToAdd);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double calculateDistance(String origin, String destination) {
        log.debug("Calculando distancia entre {} y {}", origin, destination);
        // Simulación de distancia entre 50 y 1000 km
        // En producción, esto usaría un servicio real de geolocalización
        return 50 + random.nextDouble() * 950;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String[] generateRouteWaypoints(String origin, String destination) {
        log.debug("Generando puntos de ruta entre {} y {}", origin, destination);
        // Simulación: generar entre 2 y 6 waypoints intermedios
        int numberOfWaypoints = 2 + random.nextInt(5);
        String[] waypoints = new String[numberOfWaypoints];
        
        for (int i = 0; i < numberOfWaypoints; i++) {
            // Generamos nombres ficticios de ciudades/ubicaciones intermedias
            waypoints[i] = "Waypoint " + (i + 1);
        }
        
        return waypoints;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double estimateShippingCost(String origin, String destination, double weight) {
        log.debug("Estimando costo de envío desde {} hasta {}, peso: {}kg", origin, destination, weight);
        // Simulación de costo basada en distancia y peso
        double distance = calculateDistance(origin, destination);
        double baseCost = 10.0; // Costo base
        double distanceFactor = distance * 0.05; // $0.05 por km
        double weightFactor = weight * 2.0; // $2 por kg
        
        return baseCost + distanceFactor + weightFactor;
    }
}
