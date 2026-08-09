# Simple Task Manager — Project Description

## Project Goal

Simple Task Manager is a small full-stack web application created primarily for practicing and refreshing fundamental Java, Spring Boot, Angular, TypeScript, REST API, JPA, and PostgreSQL development skills.

The project should remain intentionally simple.

The main goal is not to build a production-scale task management platform, but to practice the complete full-stack development flow:

Angular Component
→ Angular Service
→ HTTP/JSON
→ Spring REST Controller
→ Service
→ Repository
→ PostgreSQL

Avoid unnecessary complexity and advanced technologies unless explicitly requested.

---

# Technology Stack

## Backend

* Java 25
* Spring Boot
* Maven
* Spring Web
* Spring Data JPA
* Hibernate
* PostgreSQL Driver
* Jakarta Validation
* Lombok

## Database

* PostgreSQL

## Frontend

* Angular
* TypeScript
* HTML
* CSS
* Angular HttpClient
* Angular Reactive Forms
* Angular Router
* RxJS

---

# Project Structure

The repository contains both backend and frontend applications.

```text
task-manager/
├── backend/
└── frontend/
```

Backend structure should follow a simple layered architecture:

```text
backend/
└── src/main/java/com/ivan/taskmanager/
    ├── controller/
    ├── service/
    ├── repository/
    ├── entity/
    ├── dto/
    └── exception/
```

Frontend should use a simple structure such as:

```text
frontend/
└── src/app/
    ├── components/
    ├── pages/
    ├── services/
    └── models/
```

Do not introduce complex architectural patterns unless they become necessary.

---

# Main Entity

The application revolves around a single main entity:

## Task

Fields:

```text
id
title
description
status
priority
dueDate
```

Recommended Java types:

```text
id          → Long
title       → String
description → String
status      → TaskStatus
priority    → TaskPriority
dueDate     → LocalDate
```

---

# Task Status

Create an enum:

```java
public enum TaskStatus {
    TODO,
    IN_PROGRESS,
    DONE
}
```

---

# Task Priority

Create an enum:

```java
public enum TaskPriority {
    LOW,
    MEDIUM,
    HIGH
}
```

Store enums in PostgreSQL as strings rather than numeric ordinal values.

---

# Core Functionality

The application should allow the user to:

* create a task;
* view all tasks;
* view a specific task;
* edit an existing task;
* delete a task;
* change task status;
* assign task priority;
* assign a due date;
* filter tasks by status;
* sort tasks by due date.

The first version is designed for a single local user.

There is no user account system.

---

# Backend Architecture

Use the standard layered architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
PostgreSQL
```

Responsibilities must remain separated.

## Controller

Responsible for:

* receiving HTTP requests;
* validating request data;
* calling the service layer;
* returning HTTP responses.

The controller should not contain business logic.

## Service

Responsible for:

* application logic;
* retrieving tasks;
* creating tasks;
* updating tasks;
* deleting tasks;
* handling missing tasks;
* mapping entities and DTOs where appropriate.

## Repository

Use Spring Data JPA.

Example concept:

```java
public interface TaskRepository extends JpaRepository<Task, Long> {
}
```

Custom repository methods may be added later for filtering.

---

# REST API

Base URL:

```text
/api/tasks
```

Required endpoints:

```text
GET /api/tasks
```

Returns all tasks.

```text
GET /api/tasks/{id}
```

Returns one task by ID.

```text
POST /api/tasks
```

Creates a new task.

```text
PUT /api/tasks/{id}
```

Updates an existing task.

```text
DELETE /api/tasks/{id}
```

Deletes an existing task.

Filtering should eventually support:

```text
GET /api/tasks?status=TODO
GET /api/tasks?status=IN_PROGRESS
GET /api/tasks?status=DONE
```

Sorting by due date can also be implemented after the basic CRUD functionality works.

---

# DTOs

Do not expose JPA entities directly through the final REST API.

Use request and response DTOs.

Recommended DTOs:

```text
TaskRequest
TaskResponse
```

TaskRequest should contain:

```text
title
description
status
priority
dueDate
```

TaskResponse should contain:

```text
id
title
description
status
priority
dueDate
```

Java records may be used for DTOs.

---

# Validation

Use Jakarta Validation.

Task creation and editing should follow these rules:

## title

* required;
* must not be blank;
* maximum length: 100 characters.

## description

* optional;
* maximum length: 1000 characters.

## status

* required.

## priority

* required.

## dueDate

* optional.

Invalid input should result in an appropriate `400 Bad Request` response.

---

# Exception Handling

Create a custom exception:

```text
TaskNotFoundException
```

Use a global exception handler:

```text
@RestControllerAdvice
```

If a task does not exist, the API should return:

```text
404 Not Found
```

instead of exposing an internal stack trace.

For example, requesting:

```text
GET /api/tasks/999
```

when task `999` does not exist should produce a clear API error response.

---

# Database

Use PostgreSQL.

Database name:

```text
task_manager
```

The `tasks` table should conceptually contain:

```text
id
title
description
status
priority
due_date
```

For the initial learning version, Hibernate may manage the schema.

Database migrations with Flyway can be introduced later as a separate learning step.

---

# Frontend

The Angular application should communicate with Spring Boot through REST API requests.

The basic flow should be:

```text
Angular Component
       ↓
Angular Service
       ↓
HttpClient
       ↓
Spring REST API
```

---

# Angular Model

Create a TypeScript model representing a task.

Conceptually:

```typescript
export interface Task {
  id: number;
  title: string;
  description: string;
  status: TaskStatus;
  priority: TaskPriority;
  dueDate: string | null;
}
```

Create corresponding enums for status and priority.

---

# Angular Service

Create a TaskService responsible for communication with the backend.

It should eventually provide methods equivalent to:

```text
getAll()
getById(id)
create(task)
update(id, task)
delete(id)
```

Use Angular `HttpClient`.

Methods should return typed RxJS `Observable` values.

HTTP requests should not be written directly inside UI components.

---

# Angular Pages

Keep the frontend small.

The application should have three main pages.

## Task List

Route:

```text
/tasks
```

Displays existing tasks.

For each task show at least:

```text
title
status
priority
due date
```

Available actions:

```text
Edit
Delete
```

The page should also provide a way to create a new task.

---

## Create Task

Route:

```text
/tasks/new
```

Form fields:

```text
Title
Description
Status
Priority
Due Date
```

Use Angular Reactive Forms.

Client-side validation should match the most important backend validation rules.

---

## Edit Task

Route:

```text
/tasks/{id}/edit
```

Load the existing task from the backend and populate the form.

Submitting the form should update the task.

---

# Angular Forms

Use Reactive Forms rather than template-driven forms.

Practice:

```text
FormGroup
FormControl
Validators
form submission
validation messages
```

The frontend should prevent obviously invalid forms from being submitted.

Backend validation must still exist because frontend validation cannot be trusted as the only validation layer.

---

# Angular Routing

The application should support:

```text
/tasks
/tasks/new
/tasks/{id}/edit
```

Use Angular Router.

Practice:

```text
RouterLink
Router
ActivatedRoute
route parameters
programmatic navigation
```

---

# UI Requirements

The UI should remain simple and functional.

Do not spend significant development time on design.

A basic clean layout is sufficient.

The focus of this project is application architecture and full-stack communication, not advanced UI design.

---

# Development Order

Implement the project incrementally.

Recommended sequence:

```text
1. Configure Spring Boot project

2. Configure PostgreSQL connection

3. Create Task entity

4. Create TaskStatus enum

5. Create TaskPriority enum

6. Create TaskRepository

7. Create TaskService

8. Create REST Controller

9. Implement backend CRUD

10. Test REST API manually

11. Introduce DTOs

12. Introduce validation

13. Add TaskNotFoundException

14. Add global exception handling

15. Create Angular project

16. Create TypeScript Task model

17. Create Angular TaskService

18. Connect Angular to Spring Boot API

19. Create task list page

20. Create task form

21. Implement task creation

22. Implement task editing

23. Implement task deletion

24. Add task status filtering

25. Add sorting by due date

26. Refactor and add basic tests
```

Prefer implementing and verifying one layer before moving to the next.

---

# Important Project Constraints

Do NOT introduce the following features unless explicitly requested:

* Spring Security;
* JWT;
* user registration;
* authentication;
* authorization;
* roles;
* OAuth;
* refresh tokens;
* Redis;
* Kafka;
* WebSocket;
* microservices;
* Kubernetes;
* Spring Cloud;
* external APIs;
* email notifications;
* complex state management libraries.

Do not turn the project into an enterprise application.

The purpose of the project is to refresh fundamental full-stack development skills.

---

# Coding Guidelines

Keep the code simple, readable, and appropriate for a Junior Java Developer portfolio.

Prefer:

* constructor dependency injection;
* small classes;
* meaningful method names;
* clear separation between layers;
* DTOs for REST communication;
* enums instead of magic strings;
* standard Spring conventions;
* typed TypeScript interfaces;
* typed Angular HTTP requests;
* simple implementations over unnecessary abstractions.

Avoid:

* overengineering;
* unnecessary design patterns;
* premature abstractions;
* giant service classes;
* business logic inside controllers;
* database access directly from controllers;
* `any` in TypeScript unless absolutely necessary;
* exposing internal exceptions to API clients.

---

# Codex Working Instructions

When working on this repository:

1. Inspect the existing project structure and code before making changes.
2. Preserve already implemented functionality unless a change is necessary.
3. Follow the architecture and scope described above.
4. Do not add unrelated dependencies or technologies.
5. Keep implementations simple enough that a developer refreshing Junior-level knowledge can understand them.
6. When making significant changes, explain what was changed and why.
7. Prefer incremental changes rather than implementing the entire application at once.
8. Do not automatically implement future stages unless specifically requested.
9. If existing code differs from this specification, adapt to the existing project where reasonable rather than rewriting everything unnecessarily.
10. Treat this document as the intended direction of the project, not as permission to implement all remaining functionality automatically.

The final goal is a small but complete full-stack Task Manager that demonstrates the fundamental workflow of:

```text
Angular + TypeScript
        ↓
REST API
        ↓
Java + Spring Boot
        ↓
Spring Data JPA
        ↓
PostgreSQL
```
