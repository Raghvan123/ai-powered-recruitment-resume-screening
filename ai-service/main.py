import pymupdf
from fastapi import FastAPI, HTTPException, UploadFile

app = FastAPI(title="Resume AI Service")


@app.get("/health")
def health():
    return {"status": "AI service is running"}


@app.post("/extract")
def extract(file: UploadFile):
    data = file.file.read()
    try:
        with pymupdf.open(stream=data, filetype="pdf") as document:
            text = "\n".join(page.get_text() for page in document).strip()
    except Exception:
        raise HTTPException(status_code=400, detail="Could not read the PDF")

    if not text:
        raise HTTPException(status_code=422, detail="No text found in the PDF")
    return {"text": text}