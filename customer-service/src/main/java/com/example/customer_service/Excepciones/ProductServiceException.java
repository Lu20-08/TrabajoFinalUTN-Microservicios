package com.example.customer_service.Excepciones;

public class ProductServiceException extends RuntimeException {
    public ProductServiceException(Long customerId, Throwable cause) {
        super("No se encontraron los Productos del Cliente " + customerId, cause);
    }
}
