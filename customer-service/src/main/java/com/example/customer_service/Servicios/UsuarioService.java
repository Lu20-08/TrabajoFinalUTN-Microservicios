package com.example.customer_service.Servicios;

import com.example.customer_service.Feign.ProductClient;
import com.example.customer_service.DTO.CuentaDTO;
import com.example.customer_service.DTO.UsuarioRequestDTO;
import com.example.customer_service.DTO.UsuarioResponseDTO;
import com.example.customer_service.Entidades.Usuario;
import com.example.customer_service.Excepciones.DNIExistenteException;
import com.example.customer_service.Excepciones.ProductServiceException;
import com.example.customer_service.Excepciones.UsuarioNoEncontradoException;
import com.example.customer_service.Mappers.UsuarioMapper;
import com.example.customer_service.Repositorios.UsuarioRepository;
import feign.FeignException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;
    private final ProductClient productClient;

    public UsuarioService(UsuarioRepository repository, UsuarioMapper mapper,
                          ProductClient productClient) {
        this.repository = repository;
        this.mapper = mapper;
        this.productClient = productClient;
    }

    public List<UsuarioResponseDTO> listAll() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }

    public List<UsuarioResponseDTO> findBySurname(String surname) {
        return repository.findBySurnameContainingIgnoreCase(surname).stream()
                .map(mapper::toResponse).toList();
    }

    public UsuarioResponseDTO findById(Long id) {
        return mapper.toResponse(getOrThrow(id));
    }

    public UsuarioResponseDTO create(UsuarioRequestDTO request) {
        if (repository.existsByDni(request.dni())) {
            throw new DNIExistenteException(request.dni());
        }
        Usuario saved = repository.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    public UsuarioResponseDTO update(Long id, UsuarioRequestDTO request) {
        Usuario existing = getOrThrow(id);
        if (!existing.getDni().equals(request.dni()) && repository.existsByDni(request.dni())) {
            throw new DNIExistenteException(request.dni());
        }
        existing.setName(request.name());
        existing.setSurname(request.surname());
        existing.setDni(request.dni());
        existing.setPhoneNumber(request.phoneNumber());
        existing.setMailAddress(request.mailAddress());
        return mapper.toResponse(repository.save(existing));
    }

    public List<CuentaDTO> findProducts(Long id) {
        getOrThrow(id); // si el usuario no existe, lanza 404
        try {
            return productClient.getProductsByCustomer(id);
        } catch (FeignException e) {
            throw new ProductServiceException(id, e);
        }
    }

    private Usuario getOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new UsuarioNoEncontradoException(id));
    }
}