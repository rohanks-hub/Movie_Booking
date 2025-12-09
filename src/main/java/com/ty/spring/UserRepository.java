package com.ty.spring;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Notice we are using <AppUser, Long> now
public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByEmail(String email);
    boolean existsByEmail(String email);
}