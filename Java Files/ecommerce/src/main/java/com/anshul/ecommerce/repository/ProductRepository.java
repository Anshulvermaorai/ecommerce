package com.anshul.ecommerce.repository;

import com.anshul.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // This automatically creates a "WHERE name LIKE %keyword%" query!
    List<Product> findByNameContainingIgnoreCase(String name);
}