package com.recruitment.backend;

import jakarta.persistence.*;

@Entity
@Table(name = "applications")
public class JobApplication {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long jobId;
    private Long resumeId;
    private String status = "APPLIED";

    protected JobApplication() {}

    public JobApplication(Long jobId, Long resumeId) {
        this.jobId = jobId;
        this.resumeId = resumeId;
    }

    public Long getId() { return id; }
    public Long getJobId() { return jobId; }
    public Long getResumeId() { return resumeId; }
    public String getStatus() { return status; }
}
