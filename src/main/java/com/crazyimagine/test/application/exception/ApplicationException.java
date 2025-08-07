package com.crazyimagine.test.application.exception;

/**
 * Excepción base para errores de la capa de aplicación. Esta excepción se utiliza para representar
 * errores relacionados con la capa de aplicación que no son errores de dominio o de
 * infraestructura.
 */
public class ApplicationException extends RuntimeException {

  private final String code;
  private final String message;

  /**
   * Constructor con código y mensaje de error.
   *
   * @param code Código único que identifica el tipo de error de aplicación
   * @param message Mensaje descriptivo del error
   */
  public ApplicationException(String code, String message) {
    super(message);
    this.code = code;
    this.message = message;
  }

  /**
   * Constructor simplificado solo con mensaje de error. Usa un código genérico "APPLICATION_ERROR".
   *
   * @param message Mensaje descriptivo del error
   */
  public ApplicationException(String message) {
    this("APPLICATION_ERROR", message);
  }

  /**
   * Constructor con código, mensaje y causa.
   *
   * @param code Código único que identifica el tipo de error de aplicación
   * @param message Mensaje descriptivo del error
   * @param cause Excepción original que causó este error
   */
  public ApplicationException(String code, String message, Throwable cause) {
    super(message, cause);
    this.code = code;
    this.message = message;
  }

  /**
   * Obtiene el código de error asociado a esta excepción.
   *
   * @return El código de error único
   */
  public String getCode() {
    return code;
  }

  /**
   * Obtiene el mensaje descriptivo del error.
   *
   * @return Mensaje de error
   */
  @Override
  public String getMessage() {
    return message;
  }
}
