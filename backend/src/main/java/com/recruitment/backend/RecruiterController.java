package com.recruitment.backend;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.security.Principal;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

    public record RegisterRequest(
            @NotBlank @Size(max = 100) String name,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 8, max = 64) String password) {}

    private final RecruiterRepository repository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public RecruiterController(RecruiterRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/me")
    public String me(Principal principal) {
        return "Logged in as " + principal.getName();
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request) {
        if (repository.existsByEmail(request.email())) {
            return ResponseEntity.status(409).body("Email already registered");
        }
        repository.save(new Recruiter(request.name(), request.email(),
                encoder.encode(request.password())));
        return ResponseEntity.status(201).body("Recruiter registered");
    }
}