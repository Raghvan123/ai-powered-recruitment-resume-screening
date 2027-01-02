import io

import docx
import pymupdf
from sections import find_sections
from fastapi import FastAPI, HTTPException, UploadFile
from skills import find_job_skills, find_skills
from pydantic import BaseModel

app = FastAPI(title="Resume AI Service")


def read_pdf(data):
    with pymupdf.open(stream=data, filetype="pdf") as document:
        return "\n".join(page.get_text() for page in document)


def read_docx(data):
    document = docx.Document(io.BytesIO(data))
    lines = [p.text for p in document.paragraphs]
    for table in document.tables:
        for row in table.rows:
            lines.extend(cell.text for cell in row.cells)
    return "\n".join(lines)


@app.get("/health")
def health():
    return {"status": "AI service is running"}


@app.post("/extract")
def extract(file: UploadFile):
    name = (file.filename or "").lower()
    if name.endswith(".pdf"):
        reader = read_pdf
    elif name.endswith(".docx"):
        reader = read_docx
    else:
        raise HTTPException(status_code=400, detail="Only PDF or DOCX is allowed")

    try:
        text = reader(file.file.read()).strip()
    except Exception:
        raise HTTPException(status_code=400, detail="Could not read the file")

    if not text:
        raise HTTPException(status_code=422, detail="No text found in the file")
    return {
        "text": text,
        "skills": find_skills(text),
        "sections": find_sections(text),
    }

class JobText(BaseModel):
    description: str


@app.post("/job-skills")
def job_skills(job: JobText):
    return find_job_skills(job.description)

from scoring import score_resume


class ScoreRequest(BaseModel):
    job: str
    resume: str


@app.post("/score")
def score(request: ScoreRequest):
    return score_resume(request.job, request.resume)