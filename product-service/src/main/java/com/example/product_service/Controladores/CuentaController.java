package com.example.product_service.Controladores;

import com.example.product_service.Servicios.CuentaService;
import com.example.product_service.dto.CuentaRequestDTO;
import com.example.product_service.dto.CuentaResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class CuentaController {

    private final CuentaService service;

    public CuentaController(CuentaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CuentaResponseDTO> create(@RequestBody CuentaRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<CuentaResponseDTO>> findByCustomer(@PathVariable Long customerId) {
        return ResponseEntity.ok(service.findByCustomerId(customerId));
    }
}