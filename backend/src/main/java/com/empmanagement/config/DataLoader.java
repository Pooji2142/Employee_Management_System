
package com.empmanagement.config;

import com.empmanagement.model.AdminUser;
import com.empmanagement.repository.AdminUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadAdmin(
            AdminUserRepository adminUserRepository,
            BCryptPasswordEncoder passwordEncoder,
            @Value("${ADMIN_USERNAME:admin}") String adminUsername,
            @Value("${ADMIN_PASSWORD}") String adminPassword) {

        return args -> {
            AdminUser admin = adminUserRepository.findByUsername(adminUsername)
                    .orElse(null);

            if (admin == null) {
                admin = new AdminUser(
                        adminUsername,
                        passwordEncoder.encode(adminPassword),
                        "System Administrator"
                );
                adminUserRepository.save(admin);
            } else if (!admin.getPassword().startsWith("$2")) {
                admin.setPassword(passwordEncoder.encode(adminPassword));
                adminUserRepository.save(admin);
            }
        };
    }
}
