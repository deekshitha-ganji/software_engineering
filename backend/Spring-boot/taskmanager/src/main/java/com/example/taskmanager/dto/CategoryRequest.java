package com.example.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Incoming payload for creating/updating a category. */
public record CategoryRequest(
        @NotBlank(message = "name must not be blank")
        @Size(max = 80)
        String name
) { }