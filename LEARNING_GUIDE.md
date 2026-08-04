# Learning Guide

## Recommended Order to Study

1. Start with the backend entry point and configuration.
2. Study the model classes.
3. Understand the repository interfaces.
4. Move to the service layer.
5. Study the controllers.
6. Understand the frontend routing and pages.
7. Learn how Axios talks to the backend.
8. Follow the login flow and CRUD flow end to end.

## Folder Explanation

### backend/src/main/java/com/empmanagement/config

Contains startup configuration and data initialization logic.

### backend/src/main/java/com/empmanagement/controller

Contains REST controllers for authentication and employee management.

### backend/src/main/java/com/empmanagement/exception

Contains centralized exception handling.

### backend/src/main/java/com/empmanagement/model

Contains JPA entity classes such as `Employee` and `AdminUser`.

### backend/src/main/java/com/empmanagement/repository

Contains database access interfaces.

### backend/src/main/java/com/empmanagement/service

Contains business logic.

### frontend/src/components

Contains reusable UI components like navigation and route guards.

### frontend/src/pages

Contains page-level React components.

### frontend/src/api

Contains Axios configuration.

## API Explanation

### Auth API

- `POST /api/auth/login`: authenticates the admin user.
- `POST /api/auth/logout`: invalidates the session.
- `GET /api/auth/me`: checks current session.

### Employee API

- `GET /api/employees`: fetch all employees.
- `GET /api/employees/search`: search employees by keyword.
- `GET /api/employees/{id}`: fetch one employee.
- `POST /api/employees`: create one employee.
- `PUT /api/employees/{id}`: update one employee.
- `DELETE /api/employees/{id}`: delete one employee.

## React Component Explanation

- `App.jsx`: main router and session state container.
- `LoginPage.jsx`: admin login form.
- `DashboardPage.jsx`: dashboard summary UI.
- `EmployeeListPage.jsx`: employee listing and search UI.
- `EmployeeFormPage.jsx`: add/update form.
- `NavigationBar.jsx`: top navigation.
- `ProtectedRoute.jsx`: guards private routes.

## Database Tables

- `employees`: stores employee records.
- `admin_users`: stores admin login credentials.

## Step-by-Step Feature Flow

### Login

1. User enters username and password.
2. React sends data to `/api/auth/login`.
3. Backend validates credentials.
4. The admin object is stored in the session.
5. The UI navigates to the dashboard.

### Add Employee

1. The user opens the Add Employee page.
2. React shows a form.
3. The user submits the form.
4. Axios posts to `/api/employees`.
5. Spring Boot validates the request.
6. The employee is saved to MySQL.
7. The UI redirects to the employees page.

### View Employees

1. React calls `/api/employees`.
2. Backend returns all employees.
3. The list is rendered in the browser.

### Search Employees

1. The user types in the search field.
2. React calls `/api/employees/search`.
3. Backend filters by name or email.
4. Matching employees are displayed.

### Update Employee

1. The user clicks Edit for an employee.
2. The form is prefilled.
3. The user changes values and submits.
4. The backend updates the record.

### Delete Employee

1. The user clicks Delete.
2. A confirmation dialog appears.
3. The backend deletes the employee.
4. The page refreshes the list.
