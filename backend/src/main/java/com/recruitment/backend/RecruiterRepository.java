package com.recruitment.backend;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    boolean existsByEmail(String email);
    Optional<Recruiter> findByEmail(String email);
}