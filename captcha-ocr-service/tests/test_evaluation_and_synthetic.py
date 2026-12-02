import csv
import json
import random

import pytest

from app.services.evaluation import Sample, character_accuracy, levenshtein, summarize
from tests.conftest import HAS_TESSERACT
from tools.synthetic import Style, find_fonts, generate, random_text


@pytest.mark.parametrize("a,b,d", [("", "", 0), ("ABC", "ABC", 0), ("ABC", "ABD", 1), ("ABC", "AC", 1), ("ABC", "XABC", 1), ("", "AB", 2)])
def test_levenshtein(a, b, d):
    assert levenshtein(a, b) == d


def test_character_accuracy():
    assert character_accuracy("ABCD", "ABCD") == 1.0
    assert character_accuracy("ABCD", "ABXD") == 0.75
    assert character_accuracy("AB", "WXYZ123") == 0.0  # floored, never negative
    assert character_accuracy("", "") == 1.0


def test_summarize():
    s = summarize([Sample("AB", "AB", 0.9, 10), Sample("AB", "AX", 0.5, 30)])
    assert s["character_accuracy"] == 0.75 and s["full_string_accuracy"] == 0.5
    assert s["mean_confidence"] == 0.7 and s["mean_time_ms"] == 20.0
    assert s["mean_confidence_correct"] == 0.9 and s["mean_confidence_wrong"] == 0.5
    assert summarize([Sample("A", "A", 1.0, 1)])["mean_confidence_wrong"] is None
    with pytest.raises(ValueError):
        summarize([])


def test_generator_is_deterministic_and_labelled(tmp_path):
    style, fonts = Style(noise=0.5, rotation=10), find_fonts()
    for run in ("a", "b"):
        generate(tmp_path / run, count=5, seed=7, length=6, style=style, fonts=fonts)
    rows = list(csv.DictReader((tmp_path / "a" / "labels.csv").open()))
    assert len(rows) == 5 and all(len(r["text"]) == 6 for r in rows)
    assert (tmp_path / "a" / "00000.png").read_bytes() == (tmp_path / "b" / "00000.png").read_bytes()
    assert random_text(random.Random(1), 4) == random_text(random.Random(1), 4)


@pytest.mark.skipif(not HAS_TESSERACT, reason="tesseract binary not installed")
def test_evaluate_cli_writes_reports(tmp_path):
    from tools.evaluate import main

    main(["--samples", "2", "--workers", "1", "--conditions", "clean", "--pipelines", "gray_otsu", "--out", str(tmp_path)])
    data = json.loads((tmp_path / "evaluation.json").read_text())
    assert data["results"][0]["samples"] == 2 and "Full-string" in (tmp_path / "evaluation.md").read_text()


def test_vi_game_generator(tmp_path):
    import csv

    from tools.synthetic import find_fonts, generate, Style

    labels = generate(tmp_path, 5, 3, 6, Style(), find_fonts(), vi_game=True)
    rows = list(csv.DictReader(labels.open()))
    assert len(rows) == 5 and all(r["text"].isdigit() and 3 <= len(r["text"]) <= 4 for r in rows)
    from PIL import Image

    assert Image.open(tmp_path / rows[0]["file"]).size == (100, 20)
