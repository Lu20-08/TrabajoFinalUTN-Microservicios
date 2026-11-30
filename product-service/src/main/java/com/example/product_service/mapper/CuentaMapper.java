package com.example.product_service.mapper;

import com.example.product_service.dto.AccountType;
import com.example.product_service.dto.CuentaRequestDTO;
import com.example.product_service.dto.CuentaResponseDTO;
import com.example.product_service.Entidades.Cuenta;
import com.example.product_service.Entidades.CuentaAhorro;
import com.example.product_service.Entidades.CuentaCorriente;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class CuentaMapper {

    public Cuenta toEntity(CuentaRequestDTO dto) {
        Cuenta cuenta = dto.type() == AccountType.CORRIENTE
                ? new CuentaCorriente()
                : new CuentaAhorro();
        cuenta.setCustomerId(dto.customerId());
        if (dto.initialBalance() != null && dto.initialBalance().compareTo(BigDecimal.ZERO) > 0) {
            cuenta.deposit(dto.initialBalance());
        }
        return cuenta;
    }

    public CuentaResponseDTO toResponse(Cuenta cuenta) {
        AccountType type = cuenta instanceof CuentaCorriente
                ? AccountType.CORRIENTE
                : AccountType.AHORRO;
        return new CuentaResponseDTO(cuenta.getId(), type, cuenta.getBalance(), cuenta.getCustomerId());
    }
}
