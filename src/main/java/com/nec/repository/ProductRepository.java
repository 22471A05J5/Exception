package com.nec.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.nec.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
