package com.example.customer_service.DTO;

import java.math.BigDecimal;

public record CuentaDTO(Long id, String type, BigDecimal balance, Long customerId) {}
