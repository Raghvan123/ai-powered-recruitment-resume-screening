import json
from pathlib import Path

from sentence_transformers import SentenceTransformer, util

from baseline import clean

model = SentenceTransformer("all-MiniLM-L6-v2")


def semantic_scores(job, resumes):
    job_vector = model.encode(clean(job))
    resume_vectors = model.encode([clean(r) for r in resumes])
    similarities = util.cos_sim(job_vector, resume_vectors)[0]
    return [round(float(s) * 100, 2) for s in similarities]


if __name__ == "__main__":
    path = Path(__file__).parent.parent / "sample-data" / "matching.json"
    data = json.loads(path.read_text(encoding="utf-8"))
    scores = semantic_scores(data["job"], list(data["resumes"].values()))
    ranked = sorted(zip(data["resumes"], scores), key=lambda x: x[1], reverse=True)
    for position, (name, score) in enumerate(ranked, start=1):
        print(position, name, score)