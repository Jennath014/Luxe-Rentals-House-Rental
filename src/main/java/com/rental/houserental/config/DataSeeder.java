package com.rental.houserental.config;

import com.rental.houserental.entity.User;
import com.rental.houserental.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) {
        // Seed default admin if not already present
        if (!userRepository.existsByEmail("admin@luxerentals.com")) {
            User admin = new User("Admin", "admin@luxerentals.com", "admin123", "ADMIN");
            userRepository.save(admin);
            System.out.println("=== Default admin account created: admin@luxerentals.com / admin123 ===");
        }
    }
}
