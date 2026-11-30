package com.example.customer_service.Feign;

import com.example.customer_service.DTO.CuentaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "product-service")
public interface ProductClient {

    @GetMapping("/products/customer/{customerId}")
    List<CuentaDTO> getProductsByCustomer(@PathVariable("customerId") Long customerId);
}
