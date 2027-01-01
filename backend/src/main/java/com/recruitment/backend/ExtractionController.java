package com.recruitment.backend;

import java.security.Principal;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ExtractionController {

    public record Extraction(String text, List<String> skills,
            Map<String, List<String>> sections) {}

    private final ResumeRepository resumes;
    private final CandidateRepository candidates;
    private final RecruiterRepository recruiters;
    private final RestClient ai;

    public ExtractionController(ResumeRepository resumes,
            CandidateRepository candidates, RecruiterRepository recruiters,
            @Value("${ai.service.url}") String url) {
        this.resumes = resumes;
        this.candidates = candidates;
        this.recruiters = recruiters;
        this.ai = RestClient.builder().baseUrl(url)
                .requestFactory(new SimpleClientHttpRequestFactory()).build();
    }

    @PostMapping("/api/resumes/{id}/extract")
    public Extraction extract(@PathVariable Long id, Principal principal) {
        Long owner = recruiters.findByEmail(principal.getName()).orElseThrow().getId();
        Resume resume = resumes.findById(id)
                .filter(r -> candidates
                        .findByIdAndRecruiterId(r.getCandidateId(), owner).isPresent())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        var body = new LinkedMultiValueMap<String, Object>();
        body.add("file", new FileSystemResource(resume.filePath()));
        try {
            Extraction result = ai.post().uri("/extract")
                    .contentType(MediaType.MULTIPART_FORM_DATA)
                    .body(body).retrieve().body(Extraction.class);
            resume.saveText(result.text());
            resumes.save(resume);
            return result;
        } catch (RestClientException e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY,
                    "AI service could not process the resume");
        }
    }
}
