package com.recruitment.backend;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByRecruiterId(Long recruiterId);
    Optional<Job> findByIdAndRecruiterId(Long id, Long recruiterId);
}