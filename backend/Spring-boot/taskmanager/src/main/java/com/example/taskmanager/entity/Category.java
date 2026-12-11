package com.example.taskmanager.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Category entity – one side of the 1-to-many relationship.
 * Inverse side: the FK lives in the `tasks` table, so we mark this with mappedBy.
 */
@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 80)
    private String name;

    /**
     * mappedBy = "category" → the owning side is Task.category.
     * cascade = ALL → deleting a category also deletes its tasks.
     * orphanRemoval = true → removing a task from this list deletes the row.
     */
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Task> tasks = new ArrayList<>();

    /** JPA requires a no-arg constructor (can be protected). */
    protected Category() { }

    public Category(String name) {
        this.name = name;
    }

    // ---- getters & setters ----
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Task> getTasks() { return tasks; }
}