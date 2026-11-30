package com.example.product_service.Repositorios;

import com.example.product_service.Entidades.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {
    List<Cuenta> findByCustomerId(Long customerId);
}
