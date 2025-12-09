package com.ty.spring;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {
    // This empty interface is MAGICAL. 
    // By extending JpaRepository, you automatically get:
    // .save(), .findAll(), .findById(), .delete(), etc.
}