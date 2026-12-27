# System Architecture

```mermaid
flowchart LR
    U[Recruiter] --> R[React frontend]
    R -->|REST / JSON| S[Spring Boot backend]
    S -->|SQL| D[(MySQL)]
    S -->|Resume and job text| P[FastAPI AI service]
    P -->|Skills, scores, explanations| S
    S --> F[Resume file storage]
```

## Responsibilities

- **React:** screens for jobs, uploads, rankings and analytics.
- **Spring Boot:** login, access control, business rules, file storage and all database access.
- **FastAPI:** text extraction, skill extraction and matching. It does not access the database.
- **MySQL:** recruiters, jobs, candidates, applications and results.

## Screening flow

1. The recruiter uploads a resume for a job.
2. Spring Boot validates and stores the file.
3. Spring Boot sends the file and job description to FastAPI.
4. FastAPI extracts the text, then returns skills, a score and an explanation.
5. Spring Boot saves the results in MySQL.
6. React displays the candidates ranked for that job.

## Security

- Recruiters can access only their own data.
- Passwords are stored as hashes.
- The AI service is reachable only by the backend.