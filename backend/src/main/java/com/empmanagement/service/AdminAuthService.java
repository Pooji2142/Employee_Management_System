package com.empmanagement.service;

import com.empmanagement.model.AdminUser;
import com.empmanagement.repository.AdminUserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Authentication service for admin login.
 * In this project we keep the authentication simple and session-based.
 */
@Service
public class AdminAuthService {

    private final AdminUserRepository adminUserRepository;

    public AdminAuthService(AdminUserRepository adminUserRepository) {
        this.adminUserRepository = adminUserRepository;
    }

    public Optional<AdminUser> authenticate(String username, String password) {
        Optional<AdminUser> optionalAdmin = adminUserRepository.findByUsername(username);
        if (optionalAdmin.isPresent() && password.equals(optionalAdmin.get().getPassword())) {
            return optionalAdmin;
        }
        return Optional.empty();
    }
}
