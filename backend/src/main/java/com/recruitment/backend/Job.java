package com.recruitment.backend;

import jakarta.persistence.*;

@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long recruiterId;
    private String title;
    private String description;
    private String status = "OPEN";

    protected Job() {}

    public Job(Long recruiterId, String title, String description) {
        this.recruiterId = recruiterId;
        this.title = title;
        this.description = description;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }

    public void update(String title, String description) {
    this.title = title;
    this.description = description;
}

    public void close() { this.status = "CLOSED"; }
}
