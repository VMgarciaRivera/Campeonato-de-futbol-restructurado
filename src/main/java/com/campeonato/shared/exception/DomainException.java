package com.campeonato.shared.exception;

// Excepción de dominio para reglas de negocio.
public class DomainException extends RuntimeException {
    public DomainException(String message) {
        super(message);
    }
}

