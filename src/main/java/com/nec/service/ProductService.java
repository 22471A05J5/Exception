package com.nec.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.nec.entity.Product;
import com.nec.exception.ProductNotFoundException;
import com.nec.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    // Fetch all products
    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    // Get product by ID or throw custom exception
    public Product getProductById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));
    }

    // Save or update a product
    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    // Delete product by ID or throw error
    public void deleteProduct(Long id) {
        Product product = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found with ID: " + id));
        repository.delete(product);
    }
}
