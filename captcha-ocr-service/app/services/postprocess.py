"""Text post-processing applied to the raw OCR output, chosen through config (`OCR_POSTPROCESS`).

`vi_digits`: the Avatar game captcha mixes digits with Vietnamese number words ("485một" -> "4851",
"28không" -> "280"). OCR often garbles the word ("485nôt"), so letter runs are matched to the closest
number words by edit distance on accent-stripped text.
"""

import re
import unicodedata

from app.services.evaluation import levenshtein

# Accent-stripped Vietnamese number words.
VI_WORDS = {"khong": "0", "mot": "1", "hai": "2", "ba": "3", "bon": "4", "nam": "5", "sau": "6", "bay": "7", "tam": "8", "chin": "9"}


def strip_accents(text: str) -> str:
    text = unicodedata.normalize("NFD", text.lower().replace("đ", "d"))
    return "".join(ch for ch in text if not unicodedata.combining(ch))


def _letters_to_digits(run: str) -> str:
    """Split a letter run into number words with minimum total edit distance; an unmatched char costs 1."""
    n = len(run)
    best: list[tuple[float, str]] = [(0, "")] + [(float("inf"), "")] * n
    for i in range(1, n + 1):
        cost, out = best[i - 1]
        best[i] = (cost + 1, out)  # drop run[i-1] as noise
        for j in range(max(0, i - 7), i - 1):  # words are 2..5 chars; allow OCR to add or lose a couple
            piece = run[j:i]
            for word, digit in VI_WORDS.items():
                d = levenshtein(piece, word)
                if d < len(word) - 1 or d == 0:  # at least two letters must survive, except exact matches
                    c = best[j][0] + d
                    if c < best[i][0]:
                        best[i] = (c, best[j][1] + digit)
    return best[n][1]


def vi_digits(text: str) -> str:
    plain = strip_accents(text)
    return "".join(tok if tok.isdigit() else _letters_to_digits(tok) for tok in re.findall(r"\d+|[a-z]+", plain))


POSTPROCESSORS = {"": lambda t: t, "none": lambda t: t, "vi_digits": vi_digits}


def get_postprocessor(name: str):
    if name not in POSTPROCESSORS:
        raise ValueError(f"unknown postprocess {name!r}; known: {', '.join(k for k in POSTPROCESSORS if k)}")
    return POSTPROCESSORS[name]
