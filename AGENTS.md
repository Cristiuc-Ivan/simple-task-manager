# AGENTS.md

## Project Overview

This repository contains **Simple Task Manager**, a small full-stack learning project built to refresh fundamental Java, Spring Boot, Angular, TypeScript, REST API, JPA, and PostgreSQL development skills.

The project is intentionally simple.

The primary goal is to practice and understand the complete application flow:

```text
Angular Component
        ↓
Angular Service
        ↓
HTTP / JSON
        ↓
Spring REST Controller
        ↓
Service
        ↓
Repository
        ↓
PostgreSQL
```

This is not intended to become an enterprise-scale application.

All changes should preserve this learning-oriented scope.

---

# Repository Structure

The repository contains two main applications:

```text
task-manager/
├── AGENTS.md
├── README.md
│
├── backend/
│   ├── pom.xml
│   └── src/
│
└── frontend/
    ├── package.json
    └── src/
```

The backend and frontend should remain clearly separated.

Do not move frontend code into the backend project or backend code into the frontend project.

---

# Technology Stack

## Backend

* Java 25
* Spring Boot
* Maven
* Spring Web
* Spring Data JPA
* Hibernate
* PostgreSQL
* Jakarta Validation
* Lombok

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

# Project Scope

The application manages simple tasks.

A task contains:

```text
id
title
description
status
priority
dueDate
```

Task statuses:

```text
TODO
IN_PROGRESS
DONE
```

Task priorities:

```text
LOW
MEDIUM
HIGH
```

The application should eventually support:

* creating tasks;
* viewing all tasks;
* viewing one task;
* editing tasks;
* deleting tasks;
* changing task status;
* assigning task priority;
* assigning a due date;
* filtering tasks by status;
* sorting tasks by due date.

The application currently targets a single local user.

---

# Important Scope Restrictions

Do not introduce the following technologies or features unless explicitly requested:

* Spring Security;
* JWT;
* authentication;
* authorization;
* users;
* roles;
* OAuth;
* refresh tokens;
* Redis;
* Kafka;
* RabbitMQ;
* WebSocket;
* microservices;
* Spring Cloud;
* Kubernetes;
* external APIs;
* email notifications;
* payment systems;
* advanced caching;
* event-driven architecture;
* complex frontend state-management libraries.

Do not add features merely because they are common in production applications.

The goal is to keep the project understandable for a developer refreshing Junior-level FullStack Java knowledge.

---

# General Agent Behavior

Before making changes:

1. Inspect the existing repository structure.
2. Read the relevant existing files.
3. Understand how the requested change fits the current implementation.
4. Preserve existing working functionality unless modification is necessary.
5. Make the smallest reasonable change that satisfies the request.

Do not implement unrelated improvements without being asked.

Do not automatically continue with future development stages after completing the requested task.

For example, if asked to create a repository layer, do not automatically create:

* service;
* controller;
* DTOs;
* frontend pages;
* authentication;
* tests for unrelated components.

Only implement what is required for the current task and directly necessary supporting changes.

---

# Learning-Oriented Development

This repository is used for learning and revision.

Code should therefore prioritize:

* readability;
* conventional Spring and Angular practices;
* explicit architecture;
* understandable control flow;
* simple solutions.

Avoid clever or highly abstract implementations when a straightforward implementation is sufficient.

Prefer code that a Junior developer can read, explain, and reproduce manually.

When suggesting an implementation, favor concepts useful for interview preparation and fundamental understanding.

---

# Backend Architecture

Use a traditional layered architecture:

```text
Controller
    ↓
Service
    ↓
Repository
    ↓
Database
```

Recommended package structure:

```text
com.ivan.taskmanager
├── controller
├── service
├── repository
├── entity
├── dto
└── exception
```

Additional packages may be introduced only when there is a clear reason.

Do not create unnecessary layers such as:

```text
manager
facade
processor
handler
provider
adapter
port
usecase
```

unless explicitly requested or clearly justified by project complexity.

---

# Controller Rules

Controllers are responsible for HTTP communication.

Controllers may:

* receive requests;
* read path variables;
* read query parameters;
* deserialize request bodies;
* trigger validation;
* call service methods;
* return HTTP responses.

Controllers should not:

* access repositories directly;
* contain database logic;
* contain substantial business logic;
* manually construct complex domain workflows.

Preferred example:

```java
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
}
```

Use constructor injection.

Do not use field injection with:

```java
@Autowired
private TaskService taskService;
```

---

# Service Rules

The service layer contains application and business logic.

Services are responsible for operations such as:

* creating tasks;
* retrieving tasks;
* updating tasks;
* deleting tasks;
* validating task existence;
* coordinating repository operations;
* converting between entities and DTOs where appropriate.

Keep service methods reasonably small and focused.

Do not introduce interfaces for every service automatically.

For this project, a concrete class such as:

```text
TaskService
```

is sufficient unless an interface becomes genuinely useful.

---

# Repository Rules

Use Spring Data JPA.

Repositories should extend appropriate Spring Data interfaces.

Example:

```java
public interface TaskRepository extends JpaRepository<Task, Long> {
}
```

Prefer derived query methods when they remain simple.

Example:

```java
List<Task> findByStatus(TaskStatus status);
```

Do not write native SQL for operations that can be expressed clearly with standard Spring Data JPA.

Native queries may be used only when there is a real technical reason.

---

# Entity Rules

JPA entities belong in:

```text
entity
```

The main entity is:

```text
Task
```

Use:

```java
@Entity
@Table(name = "tasks")
```

Use:

```java
@Enumerated(EnumType.STRING)
```

for enums.

Do not store enums using ordinal values.

Use Java date/time classes such as:

```java
LocalDate
```

instead of legacy:

```java
java.util.Date
```

Do not expose entities directly as the final public API model once DTOs are introduced.

---

# DTO Rules

REST communication should use DTOs once the DTO stage of the project is implemented.

Recommended DTOs:

```text
TaskRequest
TaskResponse
```

Java records are preferred for simple immutable DTOs.

Example:

```java
public record TaskResponse(
        Long id,
        String title,
        String description,
        TaskStatus status,
        TaskPriority priority,
        LocalDate dueDate
) {
}
```

Do not create excessive DTO variants unless required.

Avoid unnecessary classes such as:

```text
CreateTaskCommand
CreateTaskPayload
CreateTaskInput
TaskCreateRequestDto
TaskCreationData
```

when a single `TaskRequest` is sufficient.

---

# Mapping Rules

For this small project, simple manual mapping is preferred.

Example concept:

```java
private TaskResponse toResponse(Task task) {
    return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getStatus(),
            task.getPriority(),
            task.getDueDate()
    );
}
```

Do not introduce MapStruct unless explicitly requested.

Manual mapping is intentional because the project is used for learning.

---

# Validation Rules

Use Jakarta Validation.

Use imports from:

```text
jakarta.validation
```

not legacy:

```text
javax.validation
```

Basic validation requirements:

## title

* required;
* not blank;
* maximum length: 100.

## description

* optional;
* maximum length: 1000.

## status

* required.

## priority

* required.

## dueDate

* optional.

Validation should exist on the backend even if equivalent validation exists in Angular.

---

# Exception Handling

Do not return raw internal exceptions to API clients.

Use a custom exception for missing tasks:

```text
TaskNotFoundException
```

Use centralized exception handling with:

```java
@RestControllerAdvice
```

Expected HTTP behavior:

```text
400 Bad Request
```

for invalid request data.

```text
404 Not Found
```

when a requested task does not exist.

```text
500 Internal Server Error
```

only for unexpected server errors.

Do not catch `Exception` everywhere just to prevent errors from propagating.

---

# REST API Conventions

Base resource:

```text
/api/tasks
```

Expected endpoints:

```text
GET    /api/tasks
GET    /api/tasks/{id}
POST   /api/tasks
PUT    /api/tasks/{id}
DELETE /api/tasks/{id}
```

Filtering may use query parameters:

```text
GET /api/tasks?status=TODO
```

Use nouns in REST paths.

Prefer:

```text
/api/tasks
```

over:

```text
/api/getTasks
/api/createTask
/api/deleteTask
```

HTTP methods should express the operation.

---

# HTTP Status Codes

Use appropriate status codes.

Typical expectations:

```text
GET successful        → 200 OK
POST successful       → 201 Created
PUT successful        → 200 OK
DELETE successful     → 204 No Content
Invalid request       → 400 Bad Request
Task not found        → 404 Not Found
```

Do not return `200 OK` for every possible outcome.

---

# PostgreSQL Rules

Use PostgreSQL as the application database.

Database name:

```text
task_manager
```

Do not switch to H2 simply for convenience unless explicitly requested.

For the initial learning stage, Hibernate may manage the database schema.

Flyway may be introduced later as a separate learning step.

Do not introduce Flyway automatically unless requested.

---

# Configuration Rules

Keep environment-specific values out of Java source code.

Database configuration belongs in Spring configuration files.

Never commit real passwords, API keys, secrets, access tokens, or credentials.

If configuration files contain local credentials, ensure they are not committed or replace them with a safe configuration approach before committing.

---

# Frontend Architecture

Keep Angular architecture simple.

Recommended structure:

```text
src/app/
├── components/
├── pages/
├── services/
└── models/
```

Do not introduce complex domain-driven frontend structures for this project.

The main communication flow should remain:

```text
Component
    ↓
Service
    ↓
HttpClient
    ↓
REST API
```

---

# Angular Components

Components should primarily handle:

* user interaction;
* displaying data;
* calling Angular services;
* form handling;
* navigation.

Components should not contain raw HTTP calls.

Do not write:

```typescript
this.http.get(...)
```

directly inside task page components when a `TaskService` can own the HTTP communication.

---

# Angular Services

Use a dedicated service:

```text
TaskService
```

It should own communication with:

```text
/api/tasks
```

Expected methods:

```text
getAll()
getById(id)
create(task)
update(id, task)
delete(id)
```

Use typed return values.

Example concept:

```typescript
getAll(): Observable<Task[]> {
  return this.http.get<Task[]>(this.apiUrl);
}
```

Avoid:

```typescript
Observable<any>
```

when a meaningful type can be used.

---

# TypeScript Rules

Use explicit domain types.

Prefer:

```typescript
Task
TaskStatus
TaskPriority
CreateTaskRequest
```

over generic objects.

Avoid `any` unless absolutely necessary.

Use TypeScript enums or string union types consistently.

Do not mix several different representations of the same backend enum without a reason.

---

# Angular Forms

Use Reactive Forms.

Practice and prefer:

```text
FormGroup
FormControl
Validators
```

Do not replace Reactive Forms with template-driven forms unless explicitly requested.

Client-side validation should cover the most important backend validation constraints.

Backend validation remains authoritative.

---

# Angular Routing

Expected routes:

```text
/tasks
/tasks/new
/tasks/:id/edit
```

Use Angular Router.

Prefer standard Angular navigation mechanisms:

```text
RouterLink
Router
ActivatedRoute
```

Do not implement manual URL parsing.

---

# RxJS Rules

Use RxJS where Angular APIs naturally require it.

Do not introduce unnecessarily complex RxJS chains.

Prefer readable observable flows.

Avoid nested subscriptions where a simple alternative exists, but do not over-engineer basic CRUD operations solely to demonstrate RxJS operators.

---

# Styling Rules

The UI should be clean but simple.

Prioritize:

* readability;
* spacing;
* basic responsiveness;
* understandable forms;
* clear buttons;
* clear task status and priority.

Do not spend excessive effort building a custom design system.

Do not introduce large UI frameworks without explicit request.

---

# Testing Rules

Tests should focus on meaningful behavior.

Backend testing priorities:

1. service business logic;
2. validation-sensitive behavior;
3. not-found behavior;
4. important REST endpoints.

Do not create tests merely to increase test count.

Tests should be easy to understand.

Use descriptive test names.

Example:

```java
shouldReturnTaskWhenTaskExists()
```

or:

```java
createTask_shouldSaveAndReturnTask()
```

Do not test Spring or Java framework behavior that the application itself does not own.

---

# Code Style

Follow standard Java conventions.

Use:

```text
PascalCase
```

for classes.

Use:

```text
camelCase
```

for fields, variables, and methods.

Use meaningful names.

Prefer:

```java
Task task
TaskResponse response
findTaskById()
```

over:

```java
Task t
Object data
process()
```

unless the short variable is obvious in a tiny scope.

---

# Lombok Rules

Lombok is available but should be used conservatively.

Acceptable examples include:

```java
@Getter
@Setter
@NoArgsConstructor
```

Avoid adding Lombok annotations merely to make classes look shorter.

Do not use:

```java
@Data
```

automatically on JPA entities.

Be especially careful with generated:

```text
equals()
hashCode()
toString()
```

on JPA entities.

The developer should remain able to understand what Lombok generates.

---

# Dependency Injection

Use constructor injection.

Preferred:

```java
private final TaskRepository taskRepository;

public TaskService(TaskRepository taskRepository) {
    this.taskRepository = taskRepository;
}
```

Avoid field injection.

Do not add `@Autowired` to a single constructor unnecessarily.

---

# Dependency Management

Do not add new Maven or npm dependencies unless they are necessary for the requested feature.

Before adding a dependency:

1. check whether the current stack already provides the functionality;
2. prefer standard Java, Spring, Angular, or TypeScript solutions;
3. explain why the dependency is needed.

Do not introduce libraries solely to avoid writing a few lines of straightforward code.

---

# Refactoring Rules

Refactoring is welcome when it improves:

* readability;
* correctness;
* duplication;
* separation of responsibilities.

Do not perform large unrelated refactors during a small feature request.

For example, if the requested task is:

```text
Add filtering by task status
```

do not simultaneously:

* rename every package;
* replace DTOs;
* introduce MapStruct;
* restructure the entire Angular application;
* change database technology.

Keep commits and changes focused.

---

# Existing Code

Existing code is the source of truth for the current implementation state.

Before changing something:

1. inspect it;
2. understand why it exists;
3. check usages;
4. preserve compatible behavior where possible.

Do not rewrite working code simply because another implementation style is preferred.

If existing code conflicts with this document, prefer the simplest change that brings the project toward these guidelines without unnecessarily rewriting unrelated parts.

---

# Do Not Hide Important Logic

Because this project is educational, important application behavior should remain visible in the code.

Do not move basic project logic behind unnecessary third-party abstractions.

Examples of concepts that should remain understandable from the source:

* DTO mapping;
* repository calls;
* service logic;
* validation;
* HTTP handling;
* Angular HTTP communication;
* form submission.

---

# Comments

Do not over-comment obvious code.

Avoid comments such as:

```java
// Gets all tasks
public List<TaskResponse> getAllTasks()
```

Use comments when they explain:

* non-obvious decisions;
* unusual constraints;
* important reasoning.

Prefer self-explanatory code over excessive comments.

---

# Error Fixing

When fixing a bug:

1. determine the root cause;
2. make the smallest correct fix;
3. check related behavior;
4. add or update a test when the bug represents meaningful application behavior.

Do not suppress errors without understanding them.

Do not disable validation, compiler checks, or tests simply to make the project build.

---

# Build Verification

For backend changes, verify that the backend builds successfully.

Typical Maven command on Windows:

```powershell
.\mvnw.cmd test
```

or:

```powershell
.\mvnw.cmd clean test
```

For frontend changes, use the existing Angular/npm scripts defined in `package.json`.

At minimum, changes should not introduce obvious compilation or type errors.

---

# Git Guidelines

Keep changes logically focused.

Recommended commit style:

```text
feat(backend): add task repository
feat(backend): implement task creation
feat(frontend): add task list page
fix(backend): return 404 when task is missing
refactor(frontend): extract task API calls into service
test(backend): add task service tests
docs: update project setup instructions
```

Common prefixes:

```text
feat
fix
refactor
test
docs
chore
```

Scopes such as:

```text
backend
frontend
```

may be used when they make the commit clearer.

Do not create overly broad commit descriptions such as:

```text
update project
changes
fix stuff
work
```

---

# README Updates

Update `README.md` when a change materially affects:

* setup instructions;
* available functionality;
* REST endpoints;
* project structure;
* required software;
* application startup procedure.

Do not update README for every tiny internal refactor.

---

# Security

Never expose or commit:

* PostgreSQL passwords;
* access tokens;
* private keys;
* API keys;
* personal credentials.

Do not add secrets to:

```text
application.properties
application.yml
TypeScript source files
README.md
AGENTS.md
```

if those files are committed.

---

# Forbidden Shortcuts

Do not solve learning tasks by bypassing the intended architecture.

Examples:

Do not access the database directly from a controller.

Do not put all backend logic inside one class.

Do not call backend endpoints directly from every Angular component.

Do not replace PostgreSQL with an in-memory array to avoid database configuration.

Do not remove DTOs once they are intentionally introduced.

Do not disable backend validation because Angular already validates the form.

Do not generate huge amounts of boilerplate unrelated to the requested task.

---

# Preferred Implementation Philosophy

When several valid approaches exist, prefer the one that is:

1. correct;
2. conventional;
3. simple;
4. readable;
5. easy to explain during a Junior interview.

For this repository:

```text
simple and explicit
```

is usually better than:

```text
abstract and clever
```

---

# Agent Response Expectations

After completing a requested code change, provide a concise summary containing:

* what was changed;
* which important files were affected;
* any important technical decision;
* how the change can be tested.

If there is a problem preventing verification, state it clearly.

Do not claim that code was tested successfully unless the relevant command was actually executed successfully.

---

# Teaching Mode

When the user asks for explanation rather than implementation:

* explain the concept before proposing unnecessary code changes;
* use the existing project as the example when possible;
* keep explanations appropriate for Junior Java / Angular interview preparation;
* distinguish framework behavior from application code.

When the user explicitly wants to implement something manually, do not take over the whole task.

Provide guidance proportional to the request.

---

# Current Development Philosophy

The intended development sequence is incremental:

```text
Spring Boot setup
        ↓
PostgreSQL connection
        ↓
Task entity
        ↓
Repository
        ↓
Service
        ↓
Controller
        ↓
Backend CRUD
        ↓
DTOs
        ↓
Validation
        ↓
Exception handling
        ↓
Angular setup
        ↓
Angular models
        ↓
Angular service
        ↓
Task list
        ↓
Create form
        ↓
Edit form
        ↓
Delete
        ↓
Filtering
        ↓
Sorting
        ↓
Tests and refactoring
```

Do not jump several stages ahead unless explicitly requested.

---

# Final Principle

This project exists to rebuild fundamental FullStack development skills.

Every change should help preserve a codebase that the developer can:

* understand;
* explain;
* debug;
* modify manually;
* discuss confidently during a Junior developer interview.

Do not sacrifice those goals for unnecessary sophistication.
