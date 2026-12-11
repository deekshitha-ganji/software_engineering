package com.example.taskmanager.service;

import com.example.taskmanager.dto.CategoryRequest;
import com.example.taskmanager.dto.CategoryResponse;
import com.example.taskmanager.entity.Category;
import com.example.taskmanager.exception.DuplicateResourceException;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.mapper.CategoryMapper;
import com.example.taskmanager.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/** Business rules live here — controllers and repositories stay dumb. */
@Service
@Transactional(readOnly = true)   // default: reads
public class CategoryService {

    private final CategoryRepository categories;
    private final CategoryMapper mapper;

    public CategoryService(CategoryRepository categories, CategoryMapper mapper) {
        this.categories = categories;
        this.mapper = mapper;
    }

    @Transactional
    public CategoryResponse create(CategoryRequest request) {
        if (categories.existsByNameIgnoreCase(request.name())) {
            throw new DuplicateResourceException("Category already exists: " + request.name());
        }
        Category saved = categories.save(mapper.toEntity(request));
        return mapper.toResponse(saved);
    }

    public List<CategoryResponse> list() {
        return categories.findAll().stream().map(mapper::toResponse).toList();
    }

    public CategoryResponse get(Long id) {
        return mapper.toResponse(findCategory(id));
    }

    @Transactional
    public CategoryResponse update(Long id, CategoryRequest request) {
        Category category = findCategory(id);
        mapper.updateEntity(category, request);   // dirty-checked, no save needed
        return mapper.toResponse(category);
    }

    @Transactional
    public void delete(Long id) {
        categories.delete(findCategory(id));
    }

    /** Shared lookup used by TaskService and controllers. */
    public Category findCategory(Long id) {
        return categories.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found: " + id));
    }
}