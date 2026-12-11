package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.entity.Category;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.exception.DuplicateResourceException;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.mapper.TaskMapper;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Business layer for tasks. All DB work runs inside a transaction so that
 * LAZY associations can be read during DTO mapping, and dirty-checking
 * auto-persists modifications.
 */
@Service
@Transactional(readOnly = true)
public class TaskService {

    private final TaskRepository tasks;
    private final CategoryService categoryService;
    private final TaskMapper mapper;

    public TaskService(TaskRepository tasks,
                       CategoryService categoryService,
                       TaskMapper mapper) {
        this.tasks = tasks;
        this.categoryService = categoryService;
        this.mapper = mapper;
    }

    /** Business rule: title must be unique within a category; new tasks start undone. */
    @Transactional
    public TaskResponse create(TaskRequest request) {
        Category category = categoryService.findCategory(request.categoryId());

        if (tasks.existsByTitleAndCategoryId(request.title(), category.getId())) {
            throw new DuplicateResourceException(
                    "A task with this title already exists in the category");
        }

        Task task = mapper.toEntity(request, category);
        task.setDone(false);
        return mapper.toResponse(tasks.save(task));
    }

    /** GET /api/tasks?done=&categoryId= — both filters optional. */
    public List<TaskResponse> list(Boolean done, Long categoryId) {
        List<Task> found;
        if (done != null && categoryId != null) {
            found = tasks.findByDoneAndCategoryId(done, categoryId);
        } else if (done != null) {
            found = tasks.findByDone(done);
        } else if (categoryId != null) {
            found = tasks.findByCategoryId(categoryId);
        } else {
            found = tasks.findAll();
        }
        return found.stream().map(mapper::toResponse).toList();
    }

    public TaskResponse get(Long id) {
        return mapper.toResponse(findTask(id));
    }

    /** No save(): the entity is managed inside the transaction → dirty checking. */
    @Transactional
    public TaskResponse update(Long id, TaskRequest request) {
        Task task = findTask(id);
        Category category = categoryService.findCategory(request.categoryId());
        mapper.updateEntity(task, request, category);
        return mapper.toResponse(task);
    }

    @Transactional
    public TaskResponse markDone(Long id) {
        Task task = findTask(id);
        task.setDone(true);
        return mapper.toResponse(task);
    }

    @Transactional
    public void delete(Long id) {
        tasks.delete(findTask(id));
    }

    // ---- helpers ----
    private Task findTask(Long id) {
        return tasks.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
    }
}