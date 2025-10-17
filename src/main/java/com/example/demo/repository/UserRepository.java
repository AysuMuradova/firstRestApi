package com.example.demo.repository;

import com.example.demo.model.AppUser;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserRepository extends JpaRepository<AppUser, Long> {
   // AppUser findByUsername(@NotBlank String username);
}
