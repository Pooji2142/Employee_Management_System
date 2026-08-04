# Interview Guide

## 1. Overall Architecture

This project follows a layered architecture:

- Frontend: React with Vite
- Backend: Spring Boot MVC
- Persistence: Spring Data JPA with Hibernate
- Database: MySQL

The main flow is:

Browser -> React Component -> Axios -> Spring Boot Controller -> Service -> Repository -> MySQL -> Response back to React

## 2. MVC Flow

- Model: entities such as `Employee` and `AdminUser`
- View: React components rendered in the browser
- Controller: classes such as `EmployeeController` and `AuthController`
- Service: classes such as `EmployeeService` and `AdminAuthService`
- Repository: Spring Data JPA interfaces

## 3. React to Spring Boot Request Flow

1. A user clicks a button or submits a form in React.
2. The component uses Axios to call a REST endpoint.
3. Spring MVC receives the request in the controller.
4. The controller calls the service.
5. The service interacts with the repository.
6. The repository talks to MySQL.
7. The result is converted to JSON and returned.
8. React updates the UI.

## 4. Database Flow

Hibernate maps Java classes to database tables.

Example:

- `Employee` maps to the `employees` table.
- `AdminUser` maps to the `admin_users` table.

## 5. Authentication Flow

The app uses session-based authentication.

- The user logs in using `/api/auth/login`.
- The backend stores the admin object in the HTTP session.
- Protected routes check the session on the frontend and backend.
- Logout invalidates the session.

## 6. CRUD Flow

### Create

- React sends POST to `/api/employees`.
- Controller validates the request body.
- Service saves the entity.
- Repository inserts the row.

### Read

- React sends GET to `/api/employees` or `/api/employees/{id}`.
- The service fetches data from the repository.

### Update

- React sends PUT to `/api/employees/{id}`.
- The service updates the entity.

### Delete

- React sends DELETE to `/api/employees/{id}`.
- The service deletes the entity.

## 7. Why Each Package Exists

- `config`: startup and initialization classes
- `controller`: REST endpoints
- `exception`: centralized error handling
- `model`: entities
- `repository`: database access layer
- `service`: business logic

## 8. Frequently Asked Interview Questions

### What is Spring Boot?

Spring Boot helps you create production-ready Spring applications quickly with minimal configuration.

### What is dependency injection?

Dependency injection is a design pattern where Spring provides dependencies to classes instead of creating them manually.

### What is the difference between @Controller and @RestController?

`@Controller` is used for traditional server-rendered MVC views. `@RestController` is used for REST APIs that return JSON.

### What is JPA?

JPA is the Java Persistence API, a standard for object-relational mapping.

### What is Hibernate?

Hibernate is the most commonly used implementation of JPA.

### Why use service layer?

The service layer isolates business logic from controllers and repositories.

### What is the purpose of DTO?

DTOs help separate API payloads from persistence entities.

## 9. Improvements You Can Mention in Interviews

- Add JWT authentication later
- Add role-based authorization
- Add pagination and sorting
- Add unit and integration tests
- Add Docker support
- Add logging with SLF4J
