package com.recruitment.backend;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    boolean existsByEmail(String email);
}
