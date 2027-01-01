import json
import re
from pathlib import Path

from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics.pairwise import cosine_similarity


def clean(text):
    text = text.lower()
    text = re.sub(r"\S+@\S+|https?://\S+|\+?\d[\d\s-]{8,}\d", " ", text)
    return " ".join(text.split())


def tfidf_scores(job, resumes):
    documents = [clean(job)] + [clean(r) for r in resumes]
    matrix = TfidfVectorizer(stop_words="english").fit_transform(documents)
    similarities = cosine_similarity(matrix[0:1], matrix[1:])[0]
    return [round(float(s) * 100, 2) for s in similarities]


if __name__ == "__main__":
    path = Path(__file__).parent.parent / "sample-data" / "matching.json"
    data = json.loads(path.read_text(encoding="utf-8"))
    scores = tfidf_scores(data["job"], list(data["resumes"].values()))
    ranked = sorted(zip(data["resumes"], scores), key=lambda x: x[1], reverse=True)
    for position, (name, score) in enumerate(ranked, start=1):
        print(position, name, score)