package com.recruitment.backend;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    public record JobRequest(
            @NotBlank @Size(max = 150) String title,
            @NotBlank @Size(max = 10000) String description) {}

    private final JobRepository jobs;
    private final RecruiterRepository recruiters;

    public JobController(JobRepository jobs, RecruiterRepository recruiters) {
        this.jobs = jobs;
        this.recruiters = recruiters;
    }

    private Long recruiterId(Principal principal) {
        return recruiters.findByEmail(principal.getName()).orElseThrow().getId();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Job create(@Valid @RequestBody JobRequest request, Principal principal) {
        return jobs.save(new Job(recruiterId(principal),
                request.title(), request.description()));
    }

    @GetMapping
    public List<Job> list(Principal principal) {
        return jobs.findByRecruiterId(recruiterId(principal));
    }
}
