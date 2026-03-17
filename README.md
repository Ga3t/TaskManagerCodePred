# Task Manager API

## Overview

This project is a RESTful Task Manager API built with Java and Spring Boot.
It allows users to create, read, update, and delete tasks, as well as retrieve them with pagination.

The application was developed as a recruitment assignment with a focus on clean architecture, best practices, and production-ready design.

---

## Tech Stack

* Java 21
* Spring Boot
* Spring Data JPA
* PostgreSQL
* Maven
* Hibernate

---

## Architecture

The project follows a layered architecture:

* **Controller** – handles HTTP requests and responses
* **Service** – contains business logic
* **Repository** – data access layer
* **Entity** – database model
* **DTO** – request/response objects
* **Mapper** – converts between Entity and DTO
* **Exception Handling** – centralized error handling

---

## Features

* Create a task
* Get all tasks (with pagination)
* Get task by ID
* Update task
* Delete task
* Validation of input data
* Global exception handling
* Clean separation of concerns

---

## API Endpoints

### Create Task

`POST /api/tasks`

Request body:

```json
{
  "title": "Task title",
  "description": "Task description",
  "status": "NEW"
}
```

---

###  Get All Tasks

`GET /api/tasks?pageSize=10&pageNo=0`

---

###  Get Task by ID

`GET /api/tasks/{id}`

---

###  Update Task

`PUT /api/tasks/{id}`

---

###  Delete Task

`DELETE /api/tasks/{id}`

---

##  Running the Application

### Running with Docker (Recommended)
Build and run containers
 ` docker-compose up --build ` 

App: http://localhost:8080

PostgreSQL: localhost:5432

Environment configuration

The application is configured via environment variables:

SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/taskmanager
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
SPRING_JPA_HIBERNATE_DDL_AUTO=update

### Clone repository

```bash
git clone https://github.com/Ga3t/TaskManagerCodePred
```

#### 1. Configure database

Update `application.yml`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tasks_db
spring.datasource.username=your_username
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

#### 3. Run the application

```bash
mvn spring-boot:run
```

---

## Validation & Error Handling

* Uses Bean Validation (`@NotBlank`, `@NotNull`)
* Centralized exception handling via `@RestControllerAdvice`
* Returns structured error responses

Example error response:

```json
{
  "timestamp": "2026-03-17T12:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Task not found",
  "path": "/api/tasks/1"
}
```

---

## Pagination Response Example

```json
{
  "tasks": [...],
  "pageSize": 10,
  "pageNo": 0,
  "last": false,
  "totalElements": 100
}
```

---
