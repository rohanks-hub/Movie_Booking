package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
public class RegistrationController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // 1. Show Registration Form
    @GetMapping("/register")
    public String showRegistrationForm() {
        return "register";
    }

    // 2. Process Registration
    @PostMapping("/register")
    public String registerUser(@RequestParam Map<String, String> params, Model model) {
        // Accept either email or username field; make all optional to prevent 400 errors
        String rawEmail = params.getOrDefault("email", params.getOrDefault("username", "")).trim();
        String password = params.getOrDefault("password", "").trim();

        if (rawEmail.isEmpty()) {
            model.addAttribute("error", "Email is required.");
            return "register";
        }

        if (password.isEmpty()) {
            model.addAttribute("error", "Password is required.");
            return "register";
        }

        String normalizedEmail = rawEmail.toLowerCase();

        // Check if user exists
        if (userRepository.existsByEmail(normalizedEmail)) {
            model.addAttribute("error", "Email already exists!");
            return "register";
        }

        // Create new user
        AppUser newUser = new AppUser();
        newUser.setEmail(normalizedEmail);
        newUser.setPassword(passwordEncoder.encode(password)); // Encrypt!
        newUser.setUsername(normalizedEmail); // keep username column populated
        newUser.setRole("ROLE_USER"); // Default role
        newUser.setEnabled(true); // ensure account active

        userRepository.save(newUser);

        model.addAttribute("message", "Registration successful. Please login.");
        return "login"; // show login page
    }
}