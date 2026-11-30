package com.example.product_service.Servicios;

import com.example.product_service.Excepciones.InvalidAccountRequestException;
import org.springframework.stereotype.Service;
import com.example.product_service.Entidades.Cuenta;
import com.example.product_service.Repositorios.CuentaRepository;
import com.example.product_service.dto.CuentaRequestDTO;
import com.example.product_service.dto.CuentaResponseDTO;
import com.example.product_service.mapper.CuentaMapper;


import java.math.BigDecimal;
import java.util.List;

@Service
public class CuentaService {

    private final CuentaRepository repository;
    private final CuentaMapper mapper;

    public CuentaService(CuentaRepository repository, CuentaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public CuentaResponseDTO create(CuentaRequestDTO request) {
        if (request.customerId() == null || request.customerId() <= 0) {
            throw new InvalidAccountRequestException("El customerId es obligatorio");
        }
        if (request.type() == null) {
            throw new InvalidAccountRequestException("El tipo de cuenta es obligatorio (AHORRO o CORRIENTE)");
        }
        if (request.initialBalance() != null && request.initialBalance().compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidAccountRequestException("El saldo inicial no puede ser negativo");
        }
        Cuenta saved = repository.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    public List<CuentaResponseDTO> findByCustomerId(Long customerId) {
        return repository.findByCustomerId(customerId).stream()
                .map(mapper::toResponse)
                .toList();
    }
}
