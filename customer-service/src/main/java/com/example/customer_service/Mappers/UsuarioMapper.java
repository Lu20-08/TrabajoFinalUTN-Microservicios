package com.example.customer_service.Mappers;

import com.example.customer_service.DTO.UsuarioRequestDTO;
import com.example.customer_service.DTO.UsuarioResponseDTO;
import com.example.customer_service.Entidades.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toEntity(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setName(dto.name());
        usuario.setSurname(dto.surname());
        usuario.setDni(dto.dni());
        usuario.setPhoneNumber(dto.phoneNumber());
        usuario.setMailAddress(dto.mailAddress());
        return usuario;
    }

    public UsuarioResponseDTO toResponse(Usuario usuario) {
        return new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getName(),
                usuario.getSurname(),
                usuario.getDni(),
                usuario.getPhoneNumber(),
                usuario.getMailAddress());
    }
}
