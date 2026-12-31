package com.recruitment.backend;

import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class RankingController {

    private final ScreeningResultRepository results;
    private final JobRepository jobs;
    private final RecruiterRepository recruiters;

    public RankingController(ScreeningResultRepository results,
            JobRepository jobs, RecruiterRepository recruiters) {
        this.results = results;
        this.jobs = jobs;
        this.recruiters = recruiters;
    }

    @GetMapping("/api/jobs/{jobId}/rankings")
    public List<ScreeningResultRepository.Ranking> rankings(
            @PathVariable Long jobId, Principal principal) {
        Long owner = recruiters.findByEmail(principal.getName()).orElseThrow().getId();
        jobs.findByIdAndRecruiterId(jobId, owner)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return results.rankForJob(jobId);
    }
}