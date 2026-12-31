package com.recruitment.backend;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.*;

public interface ScreeningResultRepository extends JpaRepository<ScreeningResult, Long> {

    interface Ranking {
        Long getApplicationId();
        String getCandidateName();
        BigDecimal getTotalScore();
        String getExplanation();
        Long getRankPosition();
    }

    @Query(nativeQuery = true, value = """
        SELECT applicationId, candidateName, totalScore, explanation,
               RANK() OVER (ORDER BY totalScore DESC) AS rankPosition
        FROM (
            SELECT a.id AS applicationId, c.name AS candidateName,
                   s.total_score AS totalScore, s.explanation AS explanation,
                   ROW_NUMBER() OVER (PARTITION BY a.id
                       ORDER BY s.screened_at DESC, s.id DESC) AS rn
            FROM screening_results s
            JOIN applications a ON a.id = s.application_id
            JOIN resumes r ON r.id = a.resume_id
            JOIN candidates c ON c.id = r.candidate_id
            WHERE a.job_id = :jobId
        ) latest
        WHERE rn = 1
        ORDER BY rankPosition
        """)
    List<Ranking> rankForJob(Long jobId);
}