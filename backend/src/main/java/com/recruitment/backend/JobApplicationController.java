package com.recruitment.backend;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/jobs/{jobId}/applications")
public class JobApplicationController {

    public record ApplicationRequest(@NotNull Long resumeId) {}

    private final JobApplicationRepository applications;
    private final JobRepository jobs;
    private final ResumeRepository resumes;
    private final CandidateRepository candidates;
    private final RecruiterRepository recruiters;

    public JobApplicationController(JobApplicationRepository applications,
            JobRepository jobs, ResumeRepository resumes,
            CandidateRepository candidates, RecruiterRepository recruiters) {
        this.applications = applications;
        this.jobs = jobs;
        this.resumes = resumes;
        this.candidates = candidates;
        this.recruiters = recruiters;
    }

    private Long recruiterId(Principal principal) {
        return recruiters.findByEmail(principal.getName()).orElseThrow().getId();
    }

    private ResponseStatusException error(HttpStatus status) {
        return new ResponseStatusException(status);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Transactional
    public JobApplication apply(@PathVariable Long jobId,
            @Valid @RequestBody ApplicationRequest request, Principal principal) {
        Long owner = recruiterId(principal);
        Job job = jobs.findByIdAndRecruiterId(jobId, owner)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND));
        Resume resume = resumes.findById(request.resumeId())
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND));
        candidates.findByIdAndRecruiterId(resume.getCandidateId(), owner)
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND));

        if (!"OPEN".equals(job.getStatus())
                || applications.countForCandidate(jobId, resume.getCandidateId()) > 0) {
            throw error(HttpStatus.CONFLICT);
        }
        return applications.save(new JobApplication(jobId, resume.getId()));
    }

    @GetMapping
    public List<JobApplication> list(@PathVariable Long jobId, Principal principal) {
        jobs.findByIdAndRecruiterId(jobId, recruiterId(principal))
                .orElseThrow(() -> error(HttpStatus.NOT_FOUND));
        return applications.findByJobId(jobId);
    }
}