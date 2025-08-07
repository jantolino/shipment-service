package com.crazyimagine.test.domain.exception;

/**
 * Excepción personalizada para errores de negocio en el dominio.
 * Esta excepción se utiliza para representar errores relacionados con reglas de negocio
 * que no son errores técnicos o de sistema.
 */
public class BusinessException extends RuntimeException {
    
    private final String code;
    private final String message;
    
    /**
     * Constructor con código y mensaje de error.
     * 
     * @param code Código único que identifica el tipo de error de negocio
     * @param message Mensaje descriptivo del error
     */
    public BusinessException(String code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }
    
    /**
     * Constructor simplificado solo con mensaje de error.
     * Usa un código genérico "BUSINESS_ERROR".
     * 
     * @param message Mensaje descriptivo del error
     */
    public BusinessException(String message) {
        this("BUSINESS_ERROR", message);
    }
    
    /**
     * Constructor que permite incluir la causa raíz de la excepción.
     * 
     * @param code Código único que identifica el tipo de error de negocio
     * @param message Mensaje descriptivo del error
     * @param cause Causa raíz de la excepción
     */
    public BusinessException(String code, String message, Throwable cause) {
        super(message, cause);
        this.code = code;
        this.message = message;
    }
    
    /**
     * @return Código único que identifica el tipo de error de negocio
     */
    public String getCode() {
        return code;
    }
    
    /**
     * @return Mensaje descriptivo del error
     */
    @Override
    public String getMessage() {
        return message;
    }
}
