import shutil
import subprocess
from pathlib import Path

import numpy as np
import pytest

from app.core.config import Settings
from app.services.image_processor import parse_pipeline, preprocess, remove_specks
from app.services.image_validator import load_image
from app.services.ocr_engine import OCRResult, TesseractEngine
from app.services.postprocess import get_postprocessor, vi_digits
from tests.conftest import FakeEngine, png_bytes

REAL_SAMPLE = Path(__file__).parent / "data" / "vi_game_4851.png"  # captured from the game client, answer 4851
VI_GAME = dict(
    tesseract_lang="vie",
    tesseract_psm=7,
    char_whitelist="0123456789abcghikmnstuyáíăảôốộ",
    preprocess_steps="client_binarize,dark_text,remove_specks:4,resize:2,pad:10",
    postprocess="vi_digits",
)


@pytest.mark.parametrize(
    "raw,digits",
    [
        ("485một", "4851"),
        ("28không", "280"),
        ("485nôt", "4851"),  # garbled word, real OCR output on the captured sample
        ("485nốt", "4851"),
        ("45môt", "451"),
        ("bảy9ba", "793"),
        ("12CHÍN", "129"),
        ("7tám3", "783"),
        ("8bốn", "84"),
        ("sáu", "6"),
        ("485t", "485"),  # a lone stray letter is dropped
        ("", ""),
    ],
)
def test_vi_digits(raw, digits):
    assert vi_digits(raw) == digits


def test_get_postprocessor():
    assert get_postprocessor("")("485một") == "485một"
    assert get_postprocessor("vi_digits")("485một") == "4851"
    with pytest.raises(ValueError, match="unknown postprocess"):
        get_postprocessor("nope")


def test_remove_specks_keeps_text_and_drops_dots():
    img = np.full((20, 40), 255, np.uint8)
    img[5:15, 5:12] = 0  # a 70 px glyph
    img[2, 30] = img[17, 35] = 0  # two 1 px specks
    out = remove_specks(img, 4)
    assert (out[5:15, 5:12] == 0).all() and out[2, 30] == 255 and out[17, 35] == 255


def test_client_binarize_matches_game_client():
    rgb = np.array([[[255, 255, 255], [254, 255, 255], [0, 0, 0], [200, 30, 30]]], np.uint8)
    from app.services.image_processor import client_binarize

    assert client_binarize(rgb).tolist() == [[255, 0, 0, 0]]


def test_api_applies_postprocess(make_client, text_image):
    client = make_client(FakeEngine(OCRResult("485nôt", 0.8)), postprocess="vi_digits")
    r = client.post("/api/v1/ocr", files={"file": ("x.png", png_bytes(text_image), "image/png")})
    assert r.status_code == 200 and r.json()["text"] == "4851"


def _has_vie() -> bool:
    if not shutil.which("tesseract"):
        return False
    return "vie" in subprocess.run(["tesseract", "--list-langs"], capture_output=True, text=True).stdout.split()


@pytest.mark.skipif(not _has_vie(), reason="tesseract with the vie language is not installed")
def test_real_game_captcha():
    s = Settings(_env_file=None, **VI_GAME)
    img = preprocess(load_image(REAL_SAMPLE.read_bytes(), s), parse_pipeline(s.preprocess_steps))
    assert vi_digits(TesseractEngine(s).recognize(img).text) == "4851"
