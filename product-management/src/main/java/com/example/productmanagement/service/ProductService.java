package com.example.productmanagement.service;

import com.example.productmanagement.model.Category;
import com.example.productmanagement.model.Product;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Service class for managing products.
 * Uses in-memory storage for demonstration purposes.
 */
@Service
public class ProductService {

    private final List<Product> products = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @PostConstruct
    public void init() {
        // Initialize with some sample products (categories will be set by controller)
    }

    /**
     * Get all products.
     * @return List of all products
     */
    public List<Product> findAll() {
        return products;
    }

    /**
     * Find a product by ID.
     * @param id the product ID
     * @return Optional containing the product if found
     */
    public Optional<Product> findById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();
    }

    /**
     * Save a product.
     * @param product the product to save
     * @return the saved product
     */
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(idGenerator.getAndIncrement());
            products.add(product);
        } else {
            products.stream()
                    .filter(p -> p.getId().equals(product.getId()))
                    .findFirst()
                    .ifPresent(p -> {
                        p.setName(product.getName());
                        p.setPrice(product.getPrice());
                        p.setImage(product.getImage());
                        p.setCategory(product.getCategory());
                    });
        }
        return product;
    }

    /**
     * Delete a product by ID.
     * @param id the product ID
     * @return true if deleted, false if not found
     */
    public boolean deleteById(Long id) {
        return products.removeIf(p -> p.getId().equals(id));
    }
}
