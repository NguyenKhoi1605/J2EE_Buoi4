package com.example.productmanagement.service;

import com.example.productmanagement.model.Category;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service class for managing categories.
 * Uses in-memory storage for demonstration purposes.
 */
@Service
public class CategoryService {

    private final List<Category> categories = new ArrayList<>();

    @PostConstruct
    public void init() {
        // Initialize with some sample categories
        categories.add(new Category(1L, "Electronics"));
        categories.add(new Category(2L, "Clothing"));
        categories.add(new Category(3L, "Books"));
        categories.add(new Category(4L, "Home & Garden"));
        categories.add(new Category(5L, "Sports"));
    }

    /**
     * Get all categories.
     * @return List of all categories
     */
    public List<Category> findAll() {
        return categories;
    }

    /**
     * Find a category by ID.
     * @param id the category ID
     * @return Optional containing the category if found
     */
    public Optional<Category> findById(Long id) {
        return categories.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    /**
     * Save a category.
     * @param category the category to save
     * @return the saved category
     */
    public Category save(Category category) {
        if (category.getId() == null) {
            category.setId(getNextId());
            categories.add(category);
        } else {
            categories.stream()
                    .filter(c -> c.getId().equals(category.getId()))
                    .findFirst()
                    .ifPresent(c -> {
                        c.setName(category.getName());
                    });
        }
        return category;
    }

    /**
     * Delete a category by ID.
     * @param id the category ID
     * @return true if deleted, false if not found
     */
    public boolean deleteById(Long id) {
        return categories.removeIf(c -> c.getId().equals(id));
    }

    private Long getNextId() {
        return categories.stream()
                .mapToLong(Category::getId)
                .max()
                .orElse(0L) + 1;
    }
}
