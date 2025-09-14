package com.twg.springboot.ExamSeatingArrangement.config;

import com.twg.springboot.ExamSeatingArrangement.entity.Admin;
import com.twg.springboot.ExamSeatingArrangement.repository.AdminRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(AdminRepository adminRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Check if admin already exists
            if (adminRepository.findByEmail("admin@mail.com").isEmpty()) {
                Admin admin = new Admin(
                        "SuperAdmin",
                        "admin@mail.com",
                        passwordEncoder.encode("admin123"), // encode the password
                        "ADMIN"
                );
                adminRepository.save(admin);
                System.out.println("Admin user created: admin@mail.com / admin123");
            }
        };
    }
}
