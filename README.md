# AI-Powered Recruitment & Resume Screening System

## Project Description

The AI-Powered Recruitment & Resume Screening System is a web-based application designed to assist recruiters in evaluating and managing candidate applications efficiently. The system aims to analyse candidate resumes against specific job descriptions (JDs) using Artificial Intelligence, Machine Learning and Natural Language Processing (NLP).

Recruiters will be able to create multiple job postings, provide a job description for each position and upload multiple resumes in PDF or DOCX format. The system will extract technical skills, educational qualifications, certifications, projects and work experience.

Using NLP and machine learning, the application will compare candidate information with the requirements of the selected job. It will generate explainable matching scores, identify matching and missing skills, and rank candidates separately for each job.

A recruiter dashboard will manage job postings, applications, screening results and recruitment analytics. MySQL will manage relational data and apply SQL concepts such as complex joins, subqueries, CTEs, window functions, stored procedures, views, indexing and query optimisation.

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | React.js, JavaScript, HTML, CSS |
| Backend | Java, Spring Boot |
| AI/ML Service | Python, FastAPI |
| AI/ML & NLP | Scikit-learn, Sentence Transformers |
| Database | MySQL |
| Resume Processing | PyMuPDF, python-docx |
| Development Tools | VS Code, Git, GitHub, Postman |

## Main Objectives

1. Automate the initial resume-screening process.
2. Compare resumes with different job descriptions.
3. Generate explainable resume-to-job matching scores.
4. Identify matching and missing skills for each candidate.
5. Rank candidates independently for different job roles.
6. Provide a centralised platform for recruitment management.
7. Apply intermediate-level SQL concepts to recruitment data.

## Project Structure

```
ai-powered-recruitment-resume-screening/
├── frontend/
├── backend/
├── ai-service/
├── database/
├── documentation/
├── sample-data/
├── screenshots/
├── README.md
└── .gitignore
```

## Current Progress

The project is in its initial setup and planning stage. The features described above are planned and not yet implemented.

- Development environment checked (Java 21, Node.js 24, Python 3.12, MySQL 8.0, Git 2.47)
- MySQL database `recruitment_db` created
- Git and GitHub setup in progress

**Next steps:** database design and backend development.

## Expected Outcome

The final application will help recruiters make more informed and consistent screening decisions by presenting candidate-job compatibility, relevant skills, missing requirements and job-specific rankings. It will support recruiters' decisions rather than automatically accepting or rejecting candidates.