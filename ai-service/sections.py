HEADINGS = {
    "education": "education",
    "certification": "certifications",
    "certifications": "certifications",
    "project": "projects",
    "projects": "projects",
    "experience": "experience",
    "work experience": "experience",
    # these only mark where another section ends
    "summary": None,
    "skills": None,
    "technical skills": None,
    "languages": None,
}


def find_sections(text):
    sections = {name: [] for name in HEADINGS.values() if name}
    current = None
    for line in text.splitlines():
        line = line.strip()
        heading, _, rest = line.partition(":")
        key = heading.strip().lower()
        if key in HEADINGS:
            current = HEADINGS[key]
            line = rest.strip()
        if current and line:
            sections[current].append(line)
    return sections