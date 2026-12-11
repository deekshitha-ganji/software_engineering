package com.example.taskmanager.dto;

import java.time.LocalDate;

/**
 * Outgoing shape for a task. Flatten category info so the client
 * doesn't need a second request.
 */
public record TaskResponse(
        Long id,
        String title,
        String description,
        boolean done,
        LocalDate dueDate,
        Long categoryId,
        String categoryName
) { }