package com.example.taskmanager.mapper;

import com.example.taskmanager.dto.CategoryRequest;
import com.example.taskmanager.dto.CategoryResponse;
import com.example.taskmanager.entity.Category;
import org.springframework.stereotype.Component;

/** Converts between Category entity and its DTOs. */
@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request) {
        return new Category(request.name());
    }

    public void updateEntity(Category category, CategoryRequest request) {
        category.setName(request.name());
    }

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(category.getId(), category.getName());
    }
}