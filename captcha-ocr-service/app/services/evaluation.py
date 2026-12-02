"""Accuracy metrics for comparing OCR output against ground-truth labels."""

from dataclasses import dataclass
from statistics import mean


def levenshtein(a: str, b: str) -> int:
    prev = list(range(len(b) + 1))
    for i, ca in enumerate(a, 1):
        cur = [i]
        for j, cb in enumerate(b, 1):
            cur.append(min(prev[j] + 1, cur[j - 1] + 1, prev[j - 1] + (ca != cb)))
        prev = cur
    return prev[-1]


def character_accuracy(truth: str, predicted: str) -> float:
    """1 - edit distance / len(truth), floored at 0. Counts insertions, deletions and substitutions."""
    if not truth:
        return 1.0 if not predicted else 0.0
    return max(0.0, 1 - levenshtein(truth, predicted) / len(truth))


@dataclass(frozen=True)
class Sample:
    truth: str
    predicted: str
    confidence: float
    time_ms: float


def summarize(samples: list[Sample]) -> dict:
    if not samples:
        raise ValueError("no samples to summarize")
    times = sorted(s.time_ms for s in samples)
    right = [s.confidence for s in samples if s.truth == s.predicted]
    wrong = [s.confidence for s in samples if s.truth != s.predicted]
    return {
        "samples": len(samples),
        "character_accuracy": round(mean(character_accuracy(s.truth, s.predicted) for s in samples), 4),
        "full_string_accuracy": round(mean(s.truth == s.predicted for s in samples), 4),
        "mean_confidence": round(mean(s.confidence for s in samples), 4),
        "mean_confidence_correct": round(mean(right), 4) if right else None,
        "mean_confidence_wrong": round(mean(wrong), 4) if wrong else None,
        "mean_time_ms": round(mean(times), 1),
        "p95_time_ms": round(times[min(len(times) - 1, int(0.95 * len(times)))], 1),
    }
