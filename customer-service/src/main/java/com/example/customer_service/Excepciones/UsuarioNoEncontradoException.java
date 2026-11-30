package com.example.customer_service.Excepciones;

public class UsuarioNoEncontradoException extends RuntimeException {
    public UsuarioNoEncontradoException(Long id) {
        super("No se encontró un Usuario con el ID: " + id);
    }
}
