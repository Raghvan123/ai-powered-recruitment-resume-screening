package com.recruitment.backend;

import jakarta.persistence.*;

@Entity
@Table(name = "resumes")
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long candidateId;
    private String filePath;

    protected Resume() {}

    public Resume(Long candidateId, String filePath) {
        this.candidateId = candidateId;
        this.filePath = filePath;
    }

    public Long getId() { return id; }
    public Long getCandidateId() { return candidateId; }
}