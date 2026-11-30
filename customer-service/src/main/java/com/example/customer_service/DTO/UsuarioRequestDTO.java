package com.example.customer_service.DTO;

public record UsuarioRequestDTO(String name, String surname, String dni,
                                String phoneNumber, String mailAddress) {
}