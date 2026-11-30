package com.example.customer_service.Repositorios;

import com.example.customer_service.Entidades.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findBySurnameContainingIgnoreCase(String surname);
    boolean existsByDni(String dni);
}