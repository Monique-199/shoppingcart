package com.example.KERUBO.repository;

import com.example.KERUBO.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
