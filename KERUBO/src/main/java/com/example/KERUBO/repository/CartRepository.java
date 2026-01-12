package com.example.KERUBO.repository;

import com.example.KERUBO.model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart, Long> {
}
