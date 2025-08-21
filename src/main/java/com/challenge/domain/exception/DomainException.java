package com.challenge.domain.exception;

/**
 * Excepción personalizada para errores de negocio del dominio
 */
public class DomainException extends RuntimeException {

    public DomainException(String message) {
        super(message);
    }

    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}
