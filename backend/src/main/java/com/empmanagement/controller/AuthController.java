package com.empmanagement.controller;

import com.empmanagement.model.AdminUser;
import com.empmanagement.service.AdminAuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * Authentication controller for admin login and session management.
 */
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class AuthController {

    private final AdminAuthService adminAuthService;

    public AuthController(AdminAuthService adminAuthService) {
        this.adminAuthService = adminAuthService;
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest loginRequest, HttpSession session) {
        Map<String, Object> response = new HashMap<>();

        if (adminAuthService.authenticate(loginRequest.username(), loginRequest.password()).isPresent()) {
            AdminUser admin = adminAuthService.authenticate(loginRequest.username(), loginRequest.password()).get();
            session.setAttribute("admin", admin);
            response.put("success", true);
            response.put("message", "Login successful");
            response.put("data", Map.of("username", admin.getUsername(), "fullName", admin.getFullName()));
            return ResponseEntity.ok(response);
        }

        response.put("success", false);
        response.put("message", "Invalid credentials");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, Object>> logout(HttpSession session) {
        session.invalidate();
        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Logout successful");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getLoggedInUser(HttpSession session) {
        AdminUser admin = (AdminUser) session.getAttribute("admin");
        Map<String, Object> response = new HashMap<>();

        if (admin == null) {
            response.put("success", false);
            response.put("message", "No active session");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }

        response.put("success", true);
        response.put("data", Map.of("username", admin.getUsername(), "fullName", admin.getFullName()));
        return ResponseEntity.ok(response);
    }

    public record LoginRequest(@NotBlank String username, @NotBlank String password) {
    }
}
