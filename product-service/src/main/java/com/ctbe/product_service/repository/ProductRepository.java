package com.ctbe.product_service.repository;

import com.ctbe.product_service.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository
        extends JpaRepository<Product, Long> {

    // Find products by category
    List<Product> findByCategory(String category);

    // Find products by name (ignore uppercase/lowercase)
    List<Product> findByNameContainingIgnoreCase(String keyword);
}