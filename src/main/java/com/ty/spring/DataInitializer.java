package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // Create a hardcoded admin user if it doesn't exist
        if (!userRepository.existsByEmail("admin@local")) {
            AppUser admin = new AppUser();
            admin.setEmail("admin@local");
            admin.setUsername("admin@local");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            admin.setEnabled(true);
            userRepository.save(admin);
            System.out.println("✅ Admin user created: admin@local / admin123");
        }

        // Create a test "Normal User" in the DB if one doesn't exist
        if (!userRepository.existsByEmail("user@example.com")) {
            AppUser user = new AppUser();
            user.setEmail("user@example.com");
            user.setUsername("user@example.com");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setRole("ROLE_USER");
            user.setEnabled(true);
            userRepository.save(user);
            System.out.println("✅ Database User created: user@example.com / user123");
        }
    }
}