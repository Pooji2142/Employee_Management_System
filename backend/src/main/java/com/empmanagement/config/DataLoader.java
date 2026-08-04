package com.empmanagement.config;

import com.empmanagement.model.AdminUser;
import com.empmanagement.repository.AdminUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Loads a default admin user when the application starts.
 * This makes login possible without manual database setup.
 */
@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadAdmin(AdminUserRepository adminUserRepository) {
        return args -> {
            if (adminUserRepository.findByUsername("admin").isEmpty()) {
                AdminUser admin = new AdminUser("admin", "admin123", "System Administrator");
                adminUserRepository.save(admin);
            }
        };
    }
}
