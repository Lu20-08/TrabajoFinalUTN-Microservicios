package com.example.customer_service.DTO;

public record UsuarioResponseDTO(Long id, String name, String surname, String dni,
                                 String phoneNumber, String mailAddress) {
}