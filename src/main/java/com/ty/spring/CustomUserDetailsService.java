package com.ty.spring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder; // for admin default

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        String normalizedEmail = email.trim().toLowerCase();

        // First check DB
        AppUser appUser = userRepository.findByEmail(normalizedEmail).orElse(null);

        // If not found in DB, allow a fallback hardcoded admin (optional)
        if (appUser == null && "admin@local".equalsIgnoreCase(normalizedEmail)) {
            return User.builder()
                    .username("admin@local")
                    .password(passwordEncoder.encode("admin123"))
                    .roles("ADMIN")
                    .build();
        }

        if (appUser == null) {
            throw new UsernameNotFoundException("User not found: " + normalizedEmail);
        }

        return User.builder()
                .username(appUser.getEmail())
                .password(appUser.getPassword())
                .roles(appUser.getRole().replace("ROLE_", ""))
                .disabled(!appUser.isEnabled())
                .build();
    }
}