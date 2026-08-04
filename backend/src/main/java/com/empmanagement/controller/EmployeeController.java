package com.empmanagement.controller;

import com.empmanagement.model.Employee;
import com.empmanagement.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * REST controller for employee CRUD operations.
 * This layer receives HTTP requests and delegates business work to the service layer.
 */
@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", employees);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    public ResponseEntity<Map<String, Object>> searchEmployees(@RequestParam(required = false) String keyword) {
        List<Employee> employees = employeeService.searchEmployees(keyword);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("data", employees);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getEmployeeById(@PathVariable Long id) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        Map<String, Object> response = new HashMap<>();
        if (employee.isPresent()) {
            response.put("success", true);
            response.put("data", employee.get());
            return ResponseEntity.ok(response);
        }

        response.put("success", false);
        response.put("message", "Employee not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createEmployee(@Valid @RequestBody Employee employee) {
        Employee createdEmployee = employeeService.createEmployee(employee);
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Employee created successfully");
        response.put("data", createdEmployee);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee employeeDetails) {
        Employee updatedEmployee = employeeService.updateEmployee(id, employeeDetails);
        Map<String, Object> response = new HashMap<>();
        if (updatedEmployee != null) {
            response.put("success", true);
            response.put("message", "Employee updated successfully");
            response.put("data", updatedEmployee);
            return ResponseEntity.ok(response);
        }

        response.put("success", false);
        response.put("message", "Employee not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteEmployee(@PathVariable Long id) {
        boolean deleted = employeeService.deleteEmployee(id);
        Map<String, Object> response = new HashMap<>();
        if (deleted) {
            response.put("success", true);
            response.put("message", "Employee deleted successfully");
            return ResponseEntity.ok(response);
        }

        response.put("success", false);
        response.put("message", "Employee not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}
