package com.recruitment.backend;

import jakarta.persistence.*;

@Entity
@Table(name = "candidates")
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long recruiterId;
    private String name;
    private String email;
    private String phone;

    protected Candidate() {}

    public Candidate(Long recruiterId, String name, String email, String phone) {
        this.recruiterId = recruiterId;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
}
