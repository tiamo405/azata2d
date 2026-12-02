import csv
from pathlib import Path

import numpy as np
import pytest
from PIL import Image

from app.core.config import Settings
from app.main import create_app
from app.services.game_captcha import GameCaptchaModel, split_shown, text_mask, train
from app.services.upxu import decrypt, encrypt
from fastapi.testclient import TestClient

ROOT = Path(__file__).parent.parent
MODEL = ROOT / "models" / "game_captcha.npz"
KEY = "k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb"
# Captured during the first test run and never used for training: an independent check of the shipped model.
HELD_OUT = ROOT / "samples" / "real"


def held_out():
    rows = list(csv.DictReader((HELD_OUT / "labels.csv").open()))
    return [(HELD_OUT / r["file"], r["text"]) for r in rows]


def client_bits(path: Path) -> str:
    """captchaText exactly as the game client builds it (u3.m): white or fully transparent -> '1', else '0'."""
    rgba = np.asarray(Image.open(path).convert("RGBA")).astype(np.uint32)
    argb = (rgba[..., 3] << 24) | (rgba[..., 0] << 16) | (rgba[..., 1] << 8) | rgba[..., 2]
    return "".join("1" if v in (0xFFFFFFFF, 0) else "0" for v in argb.ravel())


@pytest.fixture(scope="module")
def model():
    return GameCaptchaModel.load(MODEL)


def test_split_shown():
    assert split_shown("485một") == ["4", "8", "5", "một"]
    with pytest.raises(ValueError):
        split_shown("48một")


@pytest.mark.parametrize("path,answer", held_out(), ids=lambda v: getattr(v, "name", v))
def test_held_out_real_captchas(model, path, answer):
    bits = client_bits(path)
    gray = np.where(np.frombuffer(bits.encode(), np.uint8) == ord("1"), 255, 0).astype(np.uint8).reshape(20, 100)
    r = model.recognize(gray)
    assert r.answer == answer and r.mismatch <= Settings(_env_file=None).game_max_mismatch


def test_save_load_roundtrip(model, tmp_path):
    model.save(tmp_path / "m.npz")
    again = GameCaptchaModel.load(tmp_path / "m.npz")
    assert again.classes == model.classes and all((again.templates[c] == model.templates[c]).all() for c in model.classes)


def test_train_from_few_samples(model):
    # Render captchas from the shipped templates, train on them, and recognise one.
    rng = np.random.default_rng(0)
    shown = ["485một", "320không", "761hai", "958ba", "204bốn", "613năm", "879sáu", "142bảy", "536tám", "097chín"] * 2
    samples = []
    for s in shown:
        canvas = np.zeros((20, 100), np.uint8)
        x = 6
        for i, g in enumerate(split_shown(s)):
            t = model.templates[g]
            canvas[:, x : x + t.shape[1]] |= t[:, : 100 - x]
            x += 12 if i < 3 else t.shape[1]
        canvas ^= (rng.random(canvas.shape) < 0.03).astype(np.uint8)
        samples.append((canvas, s))
    trained = train(samples, rounds=2)
    assert trained.decode(samples[0][0])[0].answer == "4851"


def test_decaptcha_uses_template_model(tmp_path):
    settings = Settings(_env_file=None, log_json=False, game_model_path=str(MODEL))
    client = TestClient(create_app(settings))
    path, answer = held_out()[0]
    r = client.post("/api/v1/decaptcha", content=encrypt({"captchaText": client_bits(path)}, KEY).encode())
    reply = decrypt(r.text, KEY)
    assert reply == {"status": 1, "captcha": answer, "message": ""}


def test_decaptcha_refuses_unsure_answer():
    settings = Settings(_env_file=None, log_json=False, game_model_path=str(MODEL))
    client = TestClient(create_app(settings))
    noise = "".join(np.random.default_rng(1).choice(["0", "1"], 2000))
    assert decrypt(client.post("/api/v1/decaptcha", content=encrypt({"captchaText": noise}, KEY).encode()).text, KEY)["status"] == 0
