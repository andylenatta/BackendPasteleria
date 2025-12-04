package com.example.BackendPasteleria.repository;

import com.example.BackendPasteleria.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
