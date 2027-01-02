import json
import math
import re
from pathlib import Path

from baseline import tfidf_scores
from scoring import score_resume
from semantic import semantic_scores

folder = Path(__file__).parent.parent / "sample-data"
data = json.loads((folder / "matching.json").read_text(encoding="utf-8"))
text = (folder / "human-ranking.md").read_text(encoding="utf-8")
human = re.findall(r"\d\.\s*(R\d)", text)
names = list(data["resumes"])
assert sorted(human) == sorted(names), "Ranking must list each resume once"

gain = {name: len(human) - 1 - i for i, name in enumerate(human)}


def dcg(order):
    return sum(gain[n] / math.log2(i + 2) for i, n in enumerate(order))


def report(label, scores):
    order = [n for _, n in sorted(zip(scores, names), reverse=True)]
    precision = len(set(order[:3]) & set(human[:3])) / 3
    print(f"{label}: P@3={precision:.2f} NDCG={dcg(order) / dcg(human):.3f} {order}")


resumes = list(data["resumes"].values())
report("TF-IDF", tfidf_scores(data["job"], resumes))
report("Semantic", semantic_scores(data["job"], resumes))
report("Weighted", [score_resume(data["job"], r)["total_score"] for r in resumes])