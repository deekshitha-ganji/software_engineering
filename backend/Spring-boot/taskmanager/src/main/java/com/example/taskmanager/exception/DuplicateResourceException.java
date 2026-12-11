package com.example.taskmanager.exception;

/** Thrown when a unique rule is violated → HTTP 409 Conflict. */
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) { super(message); }
}