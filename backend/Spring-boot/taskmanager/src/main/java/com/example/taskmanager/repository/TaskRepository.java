package com.example.taskmanager.repository;

import com.example.taskmanager.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * Derived queries: the method name IS the query.
 * read carefully: findBy[Done][And][CategoryId] →
 *   WHERE done = ? [AND category_id = ?]
 */
public interface TaskRepository extends JpaRepository<Task, Long> {

    // Filters used by GET /api/tasks
    List<Task> findByDone(boolean done);
    List<Task> findByCategoryId(Long categoryId);
    List<Task> findByDoneAndCategoryId(boolean done, Long categoryId);

    // Paginated variant (page numbers start at 0)
    Page<Task> findByDone(boolean done, Pageable pageable);

    // Business rule: title must be unique within a category
    boolean existsByTitleAndCategoryId(String title, Long categoryId);

    // Custom JPQL: unfinished tasks due before a date
    @Query("SELECT t FROM Task t WHERE t.done = false AND t.dueDate < :today")
    List<Task> findOverdue(@Param("today") LocalDate today);
}