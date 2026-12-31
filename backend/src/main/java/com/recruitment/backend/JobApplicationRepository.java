package com.recruitment.backend;

import java.util.List;
import org.springframework.data.jpa.repository.*;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    List<JobApplication> findByJobId(Long jobId);

    @Query("select count(a) from JobApplication a, Resume r "
            + "where a.resumeId = r.id and a.jobId = :jobId "
            + "and r.candidateId = :candidateId")
    long countForCandidate(Long jobId, Long candidateId);
}