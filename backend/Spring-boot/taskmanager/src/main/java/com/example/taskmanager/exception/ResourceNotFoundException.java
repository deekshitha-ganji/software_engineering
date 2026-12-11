package com.example.taskmanager.exception;

/** Thrown when an entity with a given id does not exist → HTTP 404. */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) { super(message); }
}