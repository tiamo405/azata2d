"""Configurable OpenCV preprocessing.

A pipeline is a comma-separated list of steps, each written as `name` or `name:value`, for example
`grayscale,contrast_clahe:2.0,resize:2,otsu_threshold,morph_open:2`. Steps run in the order given,
so pipelines can be swapped through config and compared without code changes.
"""

from typing import Callable

import cv2
import numpy as np

Step = Callable[[np.ndarray, float | None], np.ndarray]


def _gray(img: np.ndarray) -> np.ndarray:
    return img if img.ndim == 2 else cv2.cvtColor(img, cv2.COLOR_RGB2GRAY)


def _odd(value: float) -> int:
    k = max(1, int(value))
    return k if k % 2 else k + 1


def grayscale(img, _=None):
    return _gray(img)


def resize(img, scale=None):
    scale = 2.0 if scale is None else scale
    if scale <= 0:
        raise ValueError("resize scale must be > 0")
    interpolation = cv2.INTER_CUBIC if scale > 1 else cv2.INTER_AREA
    return cv2.resize(img, None, fx=scale, fy=scale, interpolation=interpolation)


def denoise_median(img, ksize=None):
    return cv2.medianBlur(img, _odd(ksize or 3))


def denoise_gaussian(img, ksize=None):
    k = _odd(ksize or 3)
    return cv2.GaussianBlur(img, (k, k), 0)


def denoise_nlm(img, strength=None):
    return cv2.fastNlMeansDenoising(_gray(img), None, h=float(strength or 10))


def contrast_clahe(img, clip=None):
    return cv2.createCLAHE(clipLimit=float(clip or 2.0), tileGridSize=(8, 8)).apply(_gray(img))


def contrast_stretch(img, _=None):
    return cv2.normalize(_gray(img), None, 0, 255, cv2.NORM_MINMAX)


def otsu_threshold(img, _=None):
    return cv2.threshold(_gray(img), 0, 255, cv2.THRESH_BINARY + cv2.THRESH_OTSU)[1]


def fixed_threshold(img, level=None):
    return cv2.threshold(_gray(img), float(level or 127), 255, cv2.THRESH_BINARY)[1]


def adaptive_threshold(img, block=None):
    return cv2.adaptiveThreshold(_gray(img), 255, cv2.ADAPTIVE_THRESH_GAUSSIAN_C, cv2.THRESH_BINARY, _odd(block or 31), 10)


def invert(img, _=None):
    return cv2.bitwise_not(img)


def dark_text(img, _=None):
    """Make text dark on a light background (what Tesseract expects): invert when most pixels are dark."""
    gray = _gray(img)
    return cv2.bitwise_not(gray) if gray.mean() < 127 else gray


def client_binarize(img, _=None):
    """Binarize like the Avatar game client: pure white (or transparent, flattened to white) -> 255, anything else -> 0."""
    white = (img == 255).all(axis=2) if img.ndim == 3 else img == 255
    return np.where(white, 255, 0).astype(np.uint8)


def remove_specks(img, min_area=None):
    """Erase dark connected blobs smaller than `min_area` px (salt noise), painting them with the background.

    Expects dark text on a light background, so run `dark_text` first.
    """
    gray = _gray(img)
    mask = (gray < 128).astype(np.uint8)
    n, labels, stats, _ = cv2.connectedComponentsWithStats(mask, connectivity=8)
    small = np.flatnonzero(stats[:, cv2.CC_STAT_AREA] < int(min_area or 4))
    small = small[small != 0]  # label 0 is the background
    out = gray.copy()
    out[np.isin(labels, small)] = 255
    return out


def pad(img, size=None):
    """Add a white border; Tesseract misses glyphs that touch the image edge."""
    s = int(size or 10)
    return cv2.copyMakeBorder(_gray(img), s, s, s, s, cv2.BORDER_CONSTANT, value=255)


def _morph(op):
    def step(img, ksize=None):
        kernel = np.ones((int(ksize or 2),) * 2, np.uint8)
        return cv2.morphologyEx(img, op, kernel)

    return step


STEPS: dict[str, Step] = {
    "grayscale": grayscale,
    "resize": resize,
    "denoise_median": denoise_median,
    "denoise_gaussian": denoise_gaussian,
    "denoise_nlm": denoise_nlm,
    "contrast_clahe": contrast_clahe,
    "contrast_stretch": contrast_stretch,
    "otsu_threshold": otsu_threshold,
    "fixed_threshold": fixed_threshold,
    "adaptive_threshold": adaptive_threshold,
    "invert": invert,
    "dark_text": dark_text,
    "client_binarize": client_binarize,
    "remove_specks": remove_specks,
    "pad": pad,
    "morph_open": _morph(cv2.MORPH_OPEN),
    "morph_close": _morph(cv2.MORPH_CLOSE),
    "dilate": _morph(cv2.MORPH_DILATE),
    "erode": _morph(cv2.MORPH_ERODE),
}


def parse_pipeline(spec: str) -> list[tuple[str, float | None]]:
    """Parse `"grayscale,resize:2"` into `[("grayscale", None), ("resize", 2.0)]`, rejecting unknown steps."""
    pipeline = []
    for raw in filter(None, (part.strip() for part in spec.split(","))):
        name, _, value = raw.partition(":")
        if name not in STEPS:
            raise ValueError(f"unknown preprocessing step {name!r}; known: {', '.join(STEPS)}")
        try:
            pipeline.append((name, float(value) if value else None))
        except ValueError:
            raise ValueError(f"step {name!r} needs a numeric value, got {value!r}") from None
    return pipeline


def preprocess(img: np.ndarray, pipeline: list[tuple[str, float | None]]) -> np.ndarray:
    for name, value in pipeline:
        img = STEPS[name](img, value)
    return img
