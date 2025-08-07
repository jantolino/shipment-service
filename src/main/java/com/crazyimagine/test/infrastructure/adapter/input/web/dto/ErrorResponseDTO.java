package com.crazyimagine.test.infrastructure.adapter.input.web.dto;

import java.time.LocalDateTime;
import java.util.Map;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for error responses in the REST API.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Error response details")
public class ErrorResponseDTO {
    
    @Schema(description = "HTTP status code", example = "400")
    private int status;
    
    @Schema(description = "Error message", example = "Validation failed")
    private String message;
    
    @Schema(description = "Map of field-specific errors")
    private Map<String, String> errors;
    
    @Schema(description = "Request path", example = "/api/shipments")
    private String path;
    
    @Schema(description = "Timestamp when the error occurred", example = "2025-08-06T23:15:30")
    private LocalDateTime timestamp;
}
