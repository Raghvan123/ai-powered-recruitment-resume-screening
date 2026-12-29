package com.recruitment.backend;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    List<Candidate> findByRecruiterId(Long recruiterId);
    java.util.Optional<Candidate> findByIdAndRecruiterId(Long id, Long recruiterId);
}