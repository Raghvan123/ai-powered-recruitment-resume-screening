import re

SKILLS = {
    "Java": ["java"],
    "Python": ["python"],
    "JavaScript": ["javascript"],
    "SQL": ["sql"],
    "MySQL": ["mysql"],
    "Spring Boot": ["spring boot", "springboot"],
    "React": ["react", "react.js", "reactjs"],
    "HTML": ["html"],
    "CSS": ["css"],
    "FastAPI": ["fastapi"],
    "Git": ["git"],
    "GitHub": ["github"],
    "Machine Learning": ["machine learning"],
    "NLP": ["nlp", "natural language processing"],
    "Scikit-learn": ["scikit-learn", "sklearn"],
    "Sentence Transformers": ["sentence transformers"],
}


def find_skills(text):
    text = " ".join(text.lower().split())
    found = []
    for skill, names in SKILLS.items():
        for name in names:
            pattern = rf"(?<![a-z0-9]){re.escape(name)}(?![a-z0-9+#])"
            if re.search(pattern, text):
                found.append(skill)
                break
    return found

def find_job_skills(text):
    required, preferred = [], []
    for sentence in re.split(r"[\n;]|\.(?=\s|$)", text):
        optional = re.search(r"preferred|nice to have|bonus|a plus", sentence.lower())
        target = preferred if optional else required
        for skill in find_skills(sentence):
            if skill not in target:
                target.append(skill)
    preferred = [s for s in preferred if s not in required]
    return {"required": required, "preferred": preferred}