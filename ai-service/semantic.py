import json
from pathlib import Path

from sentence_transformers import SentenceTransformer, util

from baseline import clean

model = SentenceTransformer("all-MiniLM-L6-v2")


def chunks(text, size=100, overlap=20):
    words = clean(text).split()
    step = size - overlap
    return [" ".join(words[i:i + size])
            for i in range(0, max(len(words) - overlap, 1), step)]


def semantic_scores(job, resumes):
    job_vector = model.encode(clean(job))
    scores = []
    for resume in resumes:
        similarities = util.cos_sim(job_vector, model.encode(chunks(resume)))[0]
        scores.append(round(float(similarities.max()) * 100, 2))
    return scores

if __name__ == "__main__":
    path = Path(__file__).parent.parent / "sample-data" / "matching.json"
    data = json.loads(path.read_text(encoding="utf-8"))
    scores = semantic_scores(data["job"], list(data["resumes"].values()))
    ranked = sorted(zip(data["resumes"], scores), key=lambda x: x[1], reverse=True)
    for position, (name, score) in enumerate(ranked, start=1):
        print(position, name, score)