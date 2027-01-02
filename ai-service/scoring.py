import json
from pathlib import Path

from semantic import semantic_scores
from skills import find_job_skills, find_skills


def score_resume(job, resume):
    wanted = find_job_skills(job)
    have = set(find_skills(resume))
    required = [s for s in wanted["required"] if s in have]
    preferred = [s for s in wanted["preferred"] if s in have]
    missing = [s for s in wanted["required"] if s not in have]

    required_part = len(required) / max(len(wanted["required"]), 1)
    if wanted["preferred"]:
        preferred_part = len(preferred) / len(wanted["preferred"])
        skill = 100 * (0.8 * required_part + 0.2 * preferred_part)
    else:
        skill = 100 * required_part

    semantic = semantic_scores(job, [resume])[0]
    return {
        "skill_score": round(skill, 2),
        "semantic_score": semantic,
        "total_score": round(0.7 * skill + 0.3 * semantic, 2),
        "matched": required + preferred,
        "missing": missing,
    }


if __name__ == "__main__":
    path = Path(__file__).parent.parent / "sample-data" / "matching.json"
    data = json.loads(path.read_text(encoding="utf-8"))
    results = {k: score_resume(data["job"], v) for k, v in data["resumes"].items()}
    for name, r in sorted(results.items(), key=lambda x: x[1]["total_score"], reverse=True):
        print(name, r["total_score"], "matched:", r["matched"], "missing:", r["missing"])