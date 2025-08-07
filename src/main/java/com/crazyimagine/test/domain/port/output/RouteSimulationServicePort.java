package com.crazyimagine.test.domain.port.output;

import java.time.LocalDateTime;

/**
 * Puerto para la simulación de rutas y estimación de tiempos de entrega.
 * Este puerto permite a la capa de aplicación realizar cálculos para determinar 
 * la ruta y tiempo estimado de entrega para un envío, basándose en la distancia
 * entre origen y destino.
 */
public interface RouteSimulationServicePort {
    
    /**
     * Simula la ruta entre dos ubicaciones y calcula el tiempo estimado de entrega.
     * 
     * @param origin Dirección de origen del envío
     * @param destination Dirección de destino del envío
     * @param weight Peso del paquete en kilogramos
     * @return El tiempo estimado de entrega
     */
    LocalDateTime simulateDeliveryTime(String origin, String destination, double weight);
    
    /**
     * Calcula la distancia aproximada entre dos ubicaciones.
     * 
     * @param origin Dirección de origen
     * @param destination Dirección de destino
     * @return La distancia en kilómetros
     */
    double calculateDistance(String origin, String destination);
    
    /**
     * Genera una lista de puntos intermedios que representan la ruta desde el origen hasta el destino.
     * Estos puntos pueden utilizarse para visualizar la ruta en un mapa o para seguimiento.
     * 
     * @param origin Dirección de origen
     * @param destination Dirección de destino
     * @return Array de ubicaciones intermedias representadas como Strings (podrían ser coordenadas o nombres de lugares)
     */
    String[] generateRouteWaypoints(String origin, String destination);
    
    /**
     * Calcula el costo estimado de envío basado en la distancia y el peso del paquete.
     * 
     * @param origin Dirección de origen
     * @param destination Dirección de destino
     * @param weight Peso del paquete en kilogramos
     * @return El costo estimado del envío
     */
    double estimateShippingCost(String origin, String destination, double weight);
}
