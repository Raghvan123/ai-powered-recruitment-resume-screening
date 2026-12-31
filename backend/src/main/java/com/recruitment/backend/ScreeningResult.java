package com.recruitment.backend;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "screening_results")
public class ScreeningResult {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long applicationId;
    private BigDecimal skillScore;
    private BigDecimal semanticScore;
    private BigDecimal totalScore;
    private String explanation;
    private String modelVersion;

    protected ScreeningResult() {}

    public ScreeningResult(Long applicationId, BigDecimal skillScore,
            BigDecimal semanticScore, BigDecimal totalScore,
            String explanation, String modelVersion) {
        this.applicationId = applicationId;
        this.skillScore = skillScore;
        this.semanticScore = semanticScore;
        this.totalScore = totalScore;
        this.explanation = explanation;
        this.modelVersion = modelVersion;
    }
}