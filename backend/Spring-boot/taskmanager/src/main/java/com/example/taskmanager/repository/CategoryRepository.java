package com.example.taskmanager.repository;

import com.example.taskmanager.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data generates the implementation at startup.
 * Generic types: <entity type, primary key type>.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
    boolean existsByNameIgnoreCase(String name);
}