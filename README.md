# Employee Management System

This project is a full-stack Employee Management System built with Java 17, Spring Boot, Spring Data JPA, MySQL, React, Vite, React Router, Axios, and Bootstrap 5.

## Overview

The application supports admin-only login and provides CRUD operations for employees. It uses session-based authentication and a clean MVC architecture on the backend with a React frontend.

## Features

- Admin login only
- Dashboard
- Add employee
- View employees
- Search employees
- Update employee
- Delete employee
- Logout
- Session-based authentication
- Form validation
- Exception handling

## Folder Structure

```text
backend/
  src/main/java/com/empmanagement/
    config/
    controller/
    exception/
    model/
    repository/
    service/
    EmployeeManagementApplication.java
  src/main/resources/application.properties

frontend/
  src/
    api/
    components/
    pages/
    App.jsx
    main.jsx
    index.css
```

## Technologies Used

### Backend

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA (Hibernate)
- MySQL
- Maven

### Frontend

- React
- Vite
- React Router
- Axios
- Bootstrap 5

## Backend Setup

1. Install MySQL and create a database named `employee_management_db`.
2. Supply the variables from `backend/.env.example` to the Spring process or deployment platform. Spring Boot does not automatically load a backend `.env` file.
3. Run:

```bash
cd backend
mvn spring-boot:run
```

## Frontend Setup

1. Install dependencies:

```bash
cd frontend
npm install
```

2. Start the development server:

```bash
npm run dev
```

3. Open `http://localhost:5173`.

## Database Setup

Create a MySQL database named `employee_management_db`.

The application will create the tables automatically with Hibernate because `spring.jpa.hibernate.ddl-auto=update` is enabled.

## API Documentation

### Auth

- POST `/api/auth/login`
- POST `/api/auth/logout`
- GET `/api/auth/me`

### Employees

- GET `/api/employees`
- GET `/api/employees/search?keyword=...`
- GET `/api/employees/{id}`
- POST `/api/employees`
- PUT `/api/employees/{id}`
- DELETE `/api/employees/{id}`

## Execution Flow

1. The user opens the React app.
2. React calls the Spring Boot backend via Axios.
3. The Spring MVC controller handles the request.
4. The service layer contains business logic.
5. JPA repositories interact with MySQL.
6. JSON is returned to React and rendered in the UI.

## Common Issues and Fixes

- MySQL not running: start the MySQL server.
- Port conflict: use another port in the configuration.
- CORS issue: ensure the frontend URL is allowed in the backend controller.
- Session not preserved: make sure `withCredentials: true` is enabled in Axios.
