package com.recruitment.backend;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.security.Principal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    public record CandidateRequest(
            @NotBlank @Size(max = 100) String name,
            @Email @Size(max = 255) String email,
            @Size(max = 30) String phone) {}

    private final CandidateRepository candidates;
    private final RecruiterRepository recruiters;

    public CandidateController(CandidateRepository candidates,
            RecruiterRepository recruiters) {
        this.candidates = candidates;
        this.recruiters = recruiters;
    }

    private Long recruiterId(Principal principal) {
        return recruiters.findByEmail(principal.getName()).orElseThrow().getId();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Candidate create(@Valid @RequestBody CandidateRequest request,
            Principal principal) {
        return candidates.save(new Candidate(recruiterId(principal),
                request.name(), request.email(), request.phone()));
    }

    @GetMapping
    public List<Candidate> list(Principal principal) {
        return candidates.findByRecruiterId(recruiterId(principal));
    }
}