package com.example.customer_service.Excepciones;

public class DNIExistenteException extends RuntimeException {
    public DNIExistenteException(String dni) {
        super("Ya existe un Usuario con el DNI: " + dni);
    }
}
