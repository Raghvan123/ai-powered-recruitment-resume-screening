package com.recruitment.backend;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.security.Principal;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class ResumeController {

    private final ResumeRepository resumes;
    private final CandidateRepository candidates;
    private final RecruiterRepository recruiters;

    public ResumeController(ResumeRepository resumes,
            CandidateRepository candidates, RecruiterRepository recruiters) {
        this.resumes = resumes;
        this.candidates = candidates;
        this.recruiters = recruiters;
    }

    @PostMapping("/api/candidates/{candidateId}/resumes")
    @ResponseStatus(HttpStatus.CREATED)
    public Resume upload(@PathVariable Long candidateId,
            @RequestParam("file") MultipartFile file,
            Principal principal) throws IOException {

        Long recruiterId = recruiters.findByEmail(principal.getName())
                .orElseThrow().getId();
        candidates.findByIdAndRecruiterId(candidateId, recruiterId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        String name = String.valueOf(file.getOriginalFilename()).toLowerCase();
        String extension = name.endsWith(".pdf") ? ".pdf"
                : name.endsWith(".docx") ? ".docx" : null;
        if (file.isEmpty() || extension == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        }

        Path folder = Path.of("uploads");
        Files.createDirectories(folder);
        Path target = folder.resolve(UUID.randomUUID() + extension);
        try (InputStream in = file.getInputStream()) {
            Files.copy(in, target);
        }
        return resumes.save(new Resume(candidateId, target.toString()));
    }
}