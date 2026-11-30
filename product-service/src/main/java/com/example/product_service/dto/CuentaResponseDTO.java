package com.example.product_service.dto;

import java.math.BigDecimal;

public record CuentaResponseDTO(Long id, AccountType type, BigDecimal balance, Long customerId) {}
