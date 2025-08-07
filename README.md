# Shipment Service

Servicio para la gestión de envíos logísticos

## Descripción

El Shipment Service proporciona una API RESTful para gestionar el ciclo de vida completo de los envíos, desde su creación hasta su entrega final. Implementa una arquitectura hexagonal (puertos y adaptadores) para asegurar la independencia del dominio y facilitar pruebas unitarias.

### Características principales

- Creación y gestión de envíos con información completa
- Seguimiento del estado de los envíos (CREATED, PROCESSING, IN_TRANSIT, DELIVERED, CANCELLED, RETURNED)
- Registro de actualizaciones de ubicación y estado
- Filtrado avanzado por estado, destino y rangos de fecha
- Sistema de logging estructurado con formato JSON
- Integración con Spring Boot y JPA para persistencia
- Documentación de API con OpenAPI/Swagger

## Arquitectura

El proyecto implementa arquitectura hexagonal (puertos y adaptadores) con las siguientes capas:

- **Domain**: Contiene el modelo de dominio, reglas de negocio y puertos primarios/secundarios
- **Application**: Implementa los casos de uso que orquestan las operaciones de dominio
- **Infrastructure**: Contiene adaptadores para UI (controladores REST) y persistencia (JPA)

## Requisitos previos

- Java 17 o superior
- Maven 3.8.0 o superior
- Base de datos H2 (incluida)

## Instalación

1. Clonar el repositorio:
   ```bash
   git clone [URL_DEL_REPOSITORIO]   
   ```

2. Compilar el proyecto:
   ```bash
   mvn clean package
   ```

3. Ejecutar el servicio:
   ```bash
   java -jar target/shipment-service.jar
   ```

## Configuración

El archivo `application.yml` permite personalizar:

- Puerto del servidor
- Configuración de la base de datos
- Niveles de logging

Ejemplo de configuración personalizada:

```bash
java -jar target/shipment-service.jar --server.port=9090 --spring.profiles.active=prod
```

## API REST

Una vez iniciado el servicio, la API está disponible en:

```
http://localhost:8080/shipment-service/api/shipments
```

La documentación Swagger está disponible en:

```
http://localhost:8080/shipment-service/swagger-ui.html
```

### Endpoints principales

- `POST /shipments` - Crear un nuevo envío
- `GET /shipments/{id}` - Obtener un envío por ID
- `GET /shipments` - Listar envíos con filtros
- `PUT /shipments/{id}/status` - Actualizar estado de un envío
- `POST /shipments/{id}/tracking` - Añadir registro de seguimiento