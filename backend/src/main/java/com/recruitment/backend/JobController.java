package com.recruitment.backend;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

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

    private Job ownJob(Long id, Principal principal) {
        return jobs.findByIdAndRecruiterId(id, recruiterId(principal))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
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

    @GetMapping("/{id}")
    public Job get(@PathVariable Long id, Principal principal) {
        return ownJob(id, principal);
    }

    @PutMapping("/{id}")
    public Job update(@PathVariable Long id,
            @Valid @RequestBody JobRequest request, Principal principal) {
        Job job = ownJob(id, principal);
        job.update(request.title(), request.description());
        return jobs.save(job);
    }

    @PatchMapping("/{id}/close")
    public Job close(@PathVariable Long id, Principal principal) {
        Job job = ownJob(id, principal);
        job.close();
        return jobs.save(job);
    }
}