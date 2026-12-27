# Database Design

```mermaid
erDiagram
    recruiters ||--o{ jobs : creates
    recruiters ||--o{ candidates : manages
    candidates ||--o{ resumes : has
    jobs ||--o{ applications : receives
    resumes ||--o{ applications : "is used in"
    jobs ||--o{ job_skills : requires
    skills ||--o{ job_skills : "listed in"
    resumes ||--o{ resume_skills : contains
    skills ||--o{ resume_skills : "found in"
    applications ||--o{ screening_results : "scored by"
```

## Tables

PK = primary key, FK = foreign key.

| Table | Columns |
|---|---|
| recruiters | id (PK), name, email (unique), password_hash, created_at |
| jobs | id (PK), recruiter_id (FK), title, description, status, created_at |
| candidates | id (PK), recruiter_id (FK), name, email, phone |
| resumes | id (PK), candidate_id (FK), file_path, extracted_text, uploaded_at |
| applications | id (PK), job_id (FK), resume_id (FK), status, applied_at |
| skills | id (PK), name (unique) |
| job_skills | job_id (FK), skill_id (FK), is_required; PK (job_id, skill_id) |
| resume_skills | resume_id (FK), skill_id (FK); PK (resume_id, skill_id) |
| screening_results | id (PK), application_id (FK), skill_score, semantic_score, total_score, explanation, model_version, screened_at |

## Rules

- A resume can be used only once per job: unique (job_id, resume_id).
- The backend allows one application per candidate per job.
- A job and its applicants must belong to the same recruiter.

## Normalisation

- **1NF:** each skill has its own row, not a comma-separated list.
- **2NF:** in job_skills, is_required depends on both the job and the skill.
- **3NF:** candidate details are stored once, not repeated in applications.
- total_score is stored as a record of the result produced by that model version.

## Later additions

Education, experience, projects and certifications tables, linked to resumes.