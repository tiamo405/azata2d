"""Recognizer for the Avatar game captcha by glyph template matching.

Every captcha is 3 digits followed by one Vietnamese number word ("485một" -> "4851"), drawn in one fixed bitmap
font (2 colours, no anti-aliasing) at a random horizontal offset, with neighbouring glyphs overlapping a little and
~5% of pixels flipped as noise. A glyph therefore always has the same pixels, so instead of general OCR we:

1. learn one binary template per digit and per word from labelled captchas (`train`), by aligning every sample with
   the current templates and taking a per-pixel majority vote, a few rounds;
2. decode by beam search over (glyph, x, y) placements, scoring the union of the placed templates by how many pixels
   differ from the captcha (`decode`). The answer is only trusted when that mismatch count is low.
"""

from dataclasses import dataclass
from pathlib import Path

import cv2
import numpy as np

WORDS = ["không", "một", "hai", "ba", "bốn", "năm", "sáu", "bảy", "tám", "chín"]
DIGITS = [str(d) for d in range(10)]
HEIGHT = 20
DIGIT_WIDTH = 13  # learned digit template width; digits advance ~12 px and overlap their neighbour by ~1 px
DIGIT_PITCH = 12


@dataclass(frozen=True)
class Result:
    answer: str  # e.g. "4851"
    shown: str  # e.g. "485một"
    mismatch: int  # pixels where the rendered templates differ from the captcha (lower is better)


def text_mask(gray: np.ndarray) -> np.ndarray:
    """1 where the captcha has text (dark), 0 for background. Expects the 2-colour game image as grayscale."""
    if gray.ndim == 3:
        gray = cv2.cvtColor(gray, cv2.COLOR_RGB2GRAY)
    return (gray < 128).astype(np.uint8)


def _text_start(mask: np.ndarray) -> int:
    """First column of the text, ignoring noise specks (blobs < 8 px)."""
    n, labels, stats, _ = cv2.connectedComponentsWithStats(mask, connectivity=8)
    big = np.isin(labels, np.flatnonzero(stats[:, cv2.CC_STAT_AREA] >= 8)[1:])
    cols = np.flatnonzero((mask.astype(bool) & big).sum(0) >= 5)
    return int(cols[0]) if cols.size else 0


def _place(canvas: np.ndarray, tpl: np.ndarray, x: int, dy: int) -> None:
    w = tpl.shape[1]
    x0, x1 = max(x, 0), min(x + w, canvas.shape[1])
    if x1 <= x0:
        return
    shifted = np.roll(tpl[:, x0 - x : x1 - x], dy, axis=0)
    if dy > 0:
        shifted[:dy] = 0
    elif dy < 0:
        shifted[dy:] = 0
    canvas[:, x0:x1] |= shifted


class GameCaptchaModel:
    def __init__(self, templates: dict[str, np.ndarray]):
        self.templates = templates

    # ---- persistence -------------------------------------------------------------------------------------------
    def save(self, path: str | Path) -> None:
        np.savez_compressed(path, **{f"t{i}": self.templates[k] for i, k in enumerate(self.classes)}, classes=np.array(self.classes))

    @classmethod
    def load(cls, path: str | Path) -> "GameCaptchaModel":
        with np.load(path) as z:
            classes = [str(c) for c in z["classes"]]
            return cls({k: z[f"t{i}"].astype(np.uint8) for i, k in enumerate(classes)})

    @property
    def classes(self) -> list[str]:
        return [c for c in DIGITS + WORDS if c in self.templates]

    # ---- recognition -------------------------------------------------------------------------------------------
    def decode(self, mask: np.ndarray, labels: list[str] | None = None, beam: int = 30) -> tuple[Result, list[tuple[int, int]]]:
        """Best (glyphs, placements) for `mask`. With `labels` the glyphs are fixed and only positions are searched."""
        start = _text_start(mask)
        width = mask.shape[1]
        # state: (partial mismatch, canvas, glyphs, positions, cursor)
        states = [(0, np.zeros_like(mask), [], [], start)]
        for step in range(4):
            if labels:
                cands = [labels[step]]
            else:
                cands = [c for c in (DIGITS if step < 3 else WORDS) if c in self.templates]
            xs_of = (lambda cur: range(max(cur - 8, -2), cur + 7)) if step == 0 else (lambda cur: range(cur - 4, cur + 4))
            nxt = []
            for _, canvas, glyphs, pos, cur in states:
                for c in cands:
                    tpl = self.templates[c]
                    for x in xs_of(cur):
                        for dy in (-1, 0, 1):
                            cv = canvas.copy()
                            _place(cv, tpl, x, dy)
                            right = min(x + tpl.shape[1], width)
                            score = int(np.count_nonzero(cv[:, :right] != mask[:, :right]))
                            advance = DIGIT_PITCH if step < 3 else tpl.shape[1]
                            nxt.append((score, cv, glyphs + [c], pos + [(x, dy)], x + advance))
            nxt.sort(key=lambda s: s[0])
            states = nxt[:beam]
        best = min(states, key=lambda s: int(np.count_nonzero(s[1] != mask)))
        glyphs = best[2]
        result = Result(
            answer="".join(glyphs[:3]) + str(WORDS.index(glyphs[3])),
            shown="".join(glyphs),
            mismatch=int(np.count_nonzero(best[1] != mask)),
        )
        return result, best[3]

    def recognize(self, gray: np.ndarray) -> Result:
        return self.decode(text_mask(gray))[0]


def split_shown(shown: str) -> list[str]:
    """"485một" -> ["4", "8", "5", "một"]."""
    if len(shown) < 4 or not shown[:3].isdigit() or shown[3:] not in WORDS:
        raise ValueError(f"not a game captcha label: {shown!r}")
    return [shown[0], shown[1], shown[2], shown[3:]]


def train(samples: list[tuple[np.ndarray, str]], rounds: int = 6) -> GameCaptchaModel:
    """Learn templates from (text mask, shown text) pairs, e.g. (mask, "485một")."""
    samples = [(m, split_shown(s)) for m, s in samples]

    def vote(crops: dict[str, list[np.ndarray]]) -> dict[str, np.ndarray]:
        out = {}
        for c, cs in crops.items():
            w = min(x.shape[1] for x in cs)
            out[c] = (np.mean([x[:, :w] for x in cs], axis=0) > 0.5).astype(np.uint8)
        return out

    # Initial guess: digits at a fixed pitch from the text start, the word is the rest.
    crops: dict[str, list[np.ndarray]] = {}
    for mask, glyphs in samples:
        x0 = _text_start(mask)
        cols = np.flatnonzero(mask.sum(0) >= 3)
        x_end = int(cols[-1]) + 1 if cols.size else mask.shape[1]
        for i, g in enumerate(glyphs):
            x = x0 + DIGIT_PITCH * i
            w = DIGIT_WIDTH if i < 3 else max(x_end - x, 8)
            crop = np.zeros((HEIGHT, w), np.uint8)
            part = mask[:, x : x + w]
            crop[:, : part.shape[1]] = part
            crops.setdefault(g, []).append(crop)
    model = GameCaptchaModel(vote(crops))

    for _ in range(rounds):
        crops = {}
        for mask, glyphs in samples:
            _, positions = model.decode(mask, labels=glyphs, beam=10)
            for g, (x, dy) in zip(glyphs, positions):
                w = model.templates[g].shape[1]
                shifted = np.roll(mask, -dy, axis=0)
                crop = np.zeros((HEIGHT, w), np.uint8)
                part = shifted[:, max(x, 0) : x + w]
                crop[:, max(-x, 0) : max(-x, 0) + part.shape[1]] = part[:, : w - max(-x, 0)]
                crops.setdefault(g, []).append(crop)
        model = GameCaptchaModel(vote(crops))
    return model
