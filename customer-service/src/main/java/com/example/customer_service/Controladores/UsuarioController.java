package com.example.customer_service.Controladores;

import com.example.customer_service.DTO.CuentaDTO;
import com.example.customer_service.DTO.UsuarioRequestDTO;
import com.example.customer_service.DTO.UsuarioResponseDTO;
import com.example.customer_service.Servicios.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<UsuarioResponseDTO> list(@RequestParam(required = false) String surname) {
        if (surname == null || surname.isBlank()) {
            return service.listAll();
        }
        return service.findBySurname(surname);
    }

    @GetMapping("/{id}")
    public UsuarioResponseDTO findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> create(@RequestBody UsuarioRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PutMapping("/{id}")
    public UsuarioResponseDTO update(@PathVariable Long id, @RequestBody UsuarioRequestDTO request) {
        return service.update(id, request);
    }

    @GetMapping("/{id}/products")
    public List<CuentaDTO> findProducts(@PathVariable Long id) {
        return service.findProducts(id);
    }
}
