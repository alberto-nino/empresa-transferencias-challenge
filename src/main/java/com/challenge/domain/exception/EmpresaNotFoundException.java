package com.challenge.domain.exception;

/**
 * Excepcion cuando una empresa no se encuentra
 */
public class EmpresaNotFoundException extends DomainException {

    public EmpresaNotFoundException(String message) {
        super(message);
    }

    public EmpresaNotFoundException(Long id) {
        super("Empresa no encontrada con ID: " + id);
    }

    public EmpresaNotFoundException(String cuit, boolean isCuit) {
        super("Empresa no encontrada con CUIT: " + cuit);
    }
}