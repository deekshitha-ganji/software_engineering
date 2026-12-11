package com.example.taskmanager.mapper;

import com.example.taskmanager.dto.TaskRequest;
import com.example.taskmanager.dto.TaskResponse;
import com.example.taskmanager.entity.Category;
import com.example.taskmanager.entity.Task;
import org.springframework.stereotype.Component;

/** Converts between Task entity and its DTOs. */
@Component
public class TaskMapper {

    public Task toEntity(TaskRequest request, Category category) {
        return new Task(request.title(), request.description(),
                        request.dueDate(), category);
    }

    public void updateEntity(Task task, TaskRequest request, Category category) {
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setDueDate(request.dueDate());
        task.setCategory(category);
    }

    /**
     * Reads task.category.* — LAZY loading works here because the caller
     * is inside an @Transactional method.
     */
    public TaskResponse toResponse(Task task) {
        Category c = task.getCategory();
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.isDone(),
                task.getDueDate(),
                c != null ? c.getId() : null,
                c != null ? c.getName() : null
        );
    }
}