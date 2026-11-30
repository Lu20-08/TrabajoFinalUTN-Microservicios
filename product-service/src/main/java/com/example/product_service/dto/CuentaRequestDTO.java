package com.example.product_service.dto;

import java.math.BigDecimal;

public record CuentaRequestDTO(Long customerId, AccountType type, BigDecimal initialBalance) {}
