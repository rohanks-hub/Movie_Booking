package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;



@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // This method handles the logic to save a user safely
    public AppUser registerNewUser(String email, String rawPassword) {
        // 1. Check if email already exists
        if (userRepository.existsByEmail(email)) {
            throw new IllegalStateException("Email already in use");
        }

        // 2. Create and Encrypt
        AppUser user = new AppUser();
        user.setEmail(email);
        user.setUsername(email); // populate username column if present
        user.setPassword(passwordEncoder.encode(rawPassword)); // Encrypt password
        user.setRole("ROLE_USER");
        user.setEnabled(true);
        
        // 3. Save to DB
        return userRepository.save(user);
    }
}