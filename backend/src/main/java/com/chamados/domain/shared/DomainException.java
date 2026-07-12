package com.chamados.domain.shared;

/**
 * Base exception for domain rule violations. Kept free of any HTTP/Spring concept -
 * translation to a status code happens in the web layer's exception handler.
 */
public class DomainException extends RuntimeException {

    public DomainException(String message) {
        super(message);
    }
}
