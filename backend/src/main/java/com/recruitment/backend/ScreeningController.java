package com.recruitment.backend;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ScreeningController {

    public record Score(double skill_score, double semantic_score,
            double total_score, List<String> matched, List<String> missing) {}

    private final JobApplicationRepository applications;
    private final JobRepository jobs;
    private final ResumeRepository resumes;
    private final ScreeningResultRepository results;
    private final RecruiterRepository recruiters;
    private final RestClient ai;

    public ScreeningController(JobApplicationRepository applications,
            JobRepository jobs, ResumeRepository resumes,
            ScreeningResultRepository results, RecruiterRepository recruiters,
            @Value("${ai.service.url}") String url) {
        this.applications = applications;
        this.jobs = jobs;
        this.resumes = resumes;
        this.results = results;
        this.recruiters = recruiters;
        this.ai = RestClient.builder().baseUrl(url)
                .requestFactory(new SimpleClientHttpRequestFactory()).build();
    }

    @PostMapping("/api/applications/{id}/screen")
    public Score screen(@PathVariable Long id, Principal principal) {
        Long owner = recruiters.findByEmail(principal.getName()).orElseThrow().getId();
        var application = applications.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Job job = jobs.findByIdAndRecruiterId(application.getJobId(), owner)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        Resume resume = resumes.findById(application.getResumeId()).orElseThrow();
        if (resume.text() == null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Extract the resume first");
        }

        Score score = ai.post().uri("/score")
                .body(Map.of("job", job.getDescription(), "resume", resume.text()))
                .retrieve().body(Score.class);

        results.save(new ScreeningResult(id,
                BigDecimal.valueOf(score.skill_score()),
                BigDecimal.valueOf(score.semantic_score()),
                BigDecimal.valueOf(score.total_score()),
                "Matched: " + score.matched() + ". Missing: " + score.missing(),
                "\"skills70-minilm30-chunked"));
        return score;
    }
}
