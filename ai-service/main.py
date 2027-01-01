from fastapi import FastAPI

app = FastAPI(title="Resume AI Service")


@app.get("/health")
def health():
    return {"status": "AI service is running"}