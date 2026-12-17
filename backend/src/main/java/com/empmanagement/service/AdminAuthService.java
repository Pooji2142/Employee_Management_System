
package com.empmanagement.service;

import com.empmanagement.model.AdminUser;
import com.empmanagement.repository.AdminUserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AdminAuthService {

    private final AdminUserRepository adminUserRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AdminAuthService(AdminUserRepository adminUserRepository,
                            BCryptPasswordEncoder passwordEncoder) {
        this.adminUserRepository = adminUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<AdminUser> authenticate(String username, String password) {
        Optional<AdminUser> optionalAdmin = adminUserRepository.findByUsername(username);

        if (optionalAdmin.isPresent() &&
                passwordEncoder.matches(password, optionalAdmin.get().getPassword())) {
            return optionalAdmin;
        }

        return Optional.empty();
    }
}
