# TaskForge — Week 4 Spring Boot REST API

Personal Task & Habit Tracker REST API built with **Spring Boot 3.3.5**, **Spring Data JPA**, **Bean Validation**, **Springdoc OpenAPI (Swagger UI)**, and an **H2** in-memory database.

## Setup & Prerequisites
- Java 17 or newer
- Maven 3.9+ (or Maven wrapper)

## How to Run the Application
```bash
mvn spring-boot:run
```
- API Base URL: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- H2 Console: `http://localhost:8080/h2-console` (`JDBC URL: jdbc:h2:mem:taskforgedb`, `User Name: sa`, `Password: <empty>`)

## How to Run Tests
```bash
mvn test
```

## API Endpoints & Example Requests

### Tasks
- `POST /tasks` — Create a task (validates non-blank `title` and non-null `priority`)
  ```json
  {
    "title": "Add Swagger UI and Tests",
    "category": "Internship",
    "priority": "HIGH",
    "dueDate": "2026-12-20"
  }
  ```
- `GET /tasks` — List all tasks
- `GET /tasks?category=Internship` — Filter tasks by category
- `PUT /tasks/{id}/complete` — Mark a task completed (`404` JSON error if ID does not exist)

### Habits
- `POST /habits` — Create a habit (validates non-blank `name`)
  ```json
  {
    "name": "Practice Java Daily"
  }
  ```
- `GET /habits` — List all habits
- `PUT /habits/{id}/mark-done` — Mark habit done for today and update streak
- `GET /habits/{id}/streak` — Get habit streak details (`404` JSON error if ID does not exist)
