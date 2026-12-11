package com.example.taskmanager.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Task entity – owning side of the relationship (holds the FK column category_id).
 */
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(length = 500)
    private String description;

    @Column(nullable = false)
    private boolean done = false;

    private LocalDate dueDate;

    /**
     * Many tasks → one category. LAZY: load the category only when accessed.
     * @JoinColumn names the foreign-key column in `tasks`.
     */
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    protected Task() { } // required by JPA

    public Task(String title, String description, LocalDate dueDate, Category category) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.category = category;
    }

    // ---- getters & setters ----
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isDone() { return done; }
    public void setDone(boolean done) { this.done = done; }
    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}