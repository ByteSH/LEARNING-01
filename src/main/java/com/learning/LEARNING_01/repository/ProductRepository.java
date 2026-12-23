package com.learning.LEARNING_01.repository;

import com.learning.LEARNING_01.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
