# Task Manager API

A REST API built with Spring Boot for organising tasks into categories. It supports full CRUD on both resources, filtering tasks by status and category, marking tasks as done, and enforces business rules like unique category names and unique task titles per category.

Built as a learning project following *Spring Boot: A classroom walkthrough — from zero to a working Task Manager API*.

## What It Does

* **Categories** — Create, list, get, update, and delete (cascade deletes its tasks)
* **Tasks** — Create, list, get, update, and delete
* **Filters** — `GET /api/tasks?done=true&categoryId=1`
* **Mark done** — `PATCH /api/tasks/{id}/done`
* **Validation** — Blank names, missing `categoryId`, etc. return structured `400` responses
* **Error handling** — Central `@RestControllerAdvice` returns consistent JSON for `404`, `409`, and `400` errors

## Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Java 21 |
| **Framework** | Spring Boot 3.3.x |
| **Build** | Maven |
| **Persistence** | Spring Data JPA + Hibernate |
| **Database (dev)** | H2 in-memory |
| **Validation** | Jakarta Bean Validation |

## Commands to Run

### Start in development mode
```bash
mvn spring-boot:run
```
The app runs at `http://localhost:8080`.


### Verify it's up
```bash
curl http://localhost:8080/api/categories
```
**Expected:** `[]` (empty array — healthy, no categories yet).

### Browse the H2 database
Open `http://localhost:8080/h2-console` with the following credentials:
* **JDBC URL:** `jdbc:h2:mem:taskdb`
* **User:** `sa`
* **Password:** *(blank)*

### Stop the app
Press `Ctrl + C` in the terminal.

## Project Structure

```text
src/main/java/com/example/taskmanager/
├── TaskManagerApplication.java
├── controller/     CategoryController, TaskController
├── service/        CategoryService, TaskService
├── repository/     CategoryRepository, TaskRepository
├── entity/         Category, Task
├── dto/            *Request, *Response records
├── mapper/         CategoryMapper, TaskMapper
└── exception/      ResourceNotFound, Duplicate, GlobalExceptionHandler
```

## API Quick Reference

### Categories

| Method | Endpoint | Body | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/categories` | `{"name": "Study"}` | Create a new category |
| `GET` | `/api/categories` | — | List all categories |
| `GET` | `/api/categories/{id}` | — | Get a category by ID |
| `PUT` | `/api/categories/{id}` | `{"name": "Work"}` | Update a category name |
| `DELETE` | `/api/categories/{id}` | — | Delete a category and its tasks |

### Tasks

| Method | Endpoint | Body | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/tasks` | `{"title": "Read docs", "description": "Spring Boot", "categoryId": 1}` | Create a new task |
| `GET` | `/api/tasks` | — | List all tasks (supports `?done=` & `?categoryId=`) |
| `GET` | `/api/tasks/{id}` | — | Get a task by ID |
| `PUT` | `/api/tasks/{id}` | `{"title": "Read docs", "description": "Updated", "done": false, "categoryId": 1}` | Update an existing task |
| `PATCH` | `/api/tasks/{id}/done` | — | Mark a task as done |
| `DELETE` | `/api/tasks/{id}` | — | Delete a task |
