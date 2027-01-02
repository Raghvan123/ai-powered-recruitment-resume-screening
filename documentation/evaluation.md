# Evaluation

One job, six made-up resumes, ranked by one person before seeing any scores.

| Method | P@3 | NDCG |
|---|---|---|
| TF-IDF | 0.67 | 0.965 |
| Semantic | 0.67 | 0.958 |
| Weighted (70% skills, 30% semantic) | 0.67 | 0.958 |

## Limitations
- The dataset is too small to say which method is better.
- The weights are a design choice and have not been tuned.
- Skill matching only finds skills in a fixed list.