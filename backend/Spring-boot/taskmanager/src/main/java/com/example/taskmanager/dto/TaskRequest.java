package com.example.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/**
 * Incoming payload for creating/updating a task.
 * Notice we expose `categoryId` – the client never sees the Category entity.
 */
public record TaskRequest(
        @NotBlank @Size(max = 100) String title,
        @Size(max = 500) String description,
        LocalDate dueDate,
        @NotNull(message = "categoryId is required") Long categoryId
) { }