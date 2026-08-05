package com.empmanagement;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Entry point of the Spring Boot application.
 * This class boots the whole backend container and enables component scanning.
 */
@SpringBootApplication
public class EmployeeManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(EmployeeManagementApplication.class, args);
    }
}

/**
 * A small health endpoint that helps verify that the backend is alive.
 * The frontend uses this during the initial connection test.
 */
@RestController
class HealthController {

    @GetMapping("/api/health")
    public String health() {
        return "Employee Management backend is running";
    }
}
