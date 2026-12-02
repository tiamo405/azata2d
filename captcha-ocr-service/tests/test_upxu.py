import numpy as np
import pytest

from app.services.ocr_engine import OCRResult
from app.services.upxu import UpxuRequestError, bits_to_image, decrypt, encrypt
from tests.conftest import FakeEngine

KEY = "k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb"


def bits(w=100, h=20):
    return "1" * (w * h)


def post(client, body: str):
    return client.post("/api/v1/decaptcha", content=body.encode(), headers={"msgType": "deCaptcha", "Content-Type": "application/json; charset=utf-8"})


def test_encrypt_decrypt_roundtrip():
    obj = {"captchaText": "0101", "userName": "x", "memory": 1}
    assert decrypt(encrypt(obj, KEY), KEY) == obj


@pytest.mark.parametrize("body", ["", "not base64!!", "AAAA", encrypt({"a": 1}, "x" * 32)])
def test_decrypt_rejects_garbage(body):
    with pytest.raises(UpxuRequestError):
        decrypt(body, KEY)


def test_bits_to_image():
    img = bits_to_image("10" * 50 + "01" * 50, 100)
    assert img.shape == (2, 100) and img.dtype == np.uint8
    assert img[0, 0] == 255 and img[0, 1] == 0 and img[1, 0] == 0


@pytest.mark.parametrize("value", [None, "", "1" * 99, "12" * 100, 5])
def test_bits_to_image_rejects(value):
    with pytest.raises(UpxuRequestError):
        bits_to_image(value, 100)


@pytest.mark.parametrize("raw,status,captcha", [("485nôt", 1, "4851"), ("455", 0, ""), ("", 0, "")])
def test_decaptcha_endpoint(make_client, raw, status, captcha):
    engine = FakeEngine(OCRResult(raw, 0.9))
    r = post(make_client(engine, postprocess="vi_digits"), encrypt({"captchaText": bits(), "userName": "u"}, KEY))
    assert r.status_code == 200
    reply = decrypt(r.text, KEY)
    assert reply["status"] == status and reply["captcha"] == captcha
    assert engine.calls[0].shape == (20, 100)


def test_decaptcha_bad_request_is_encrypted_400(make_client):
    r = post(make_client(), encrypt({"captchaText": "abc"}, KEY))
    assert r.status_code == 400 and decrypt(r.text, KEY)["status"] == 0


def test_collect_mode_saves_and_replies_status_2(make_client, tmp_path):
    engine = FakeEngine(OCRResult("485một", 0.9))
    client = make_client(engine, postprocess="vi_digits", upxu_mode="collect", upxu_collect_dir=str(tmp_path))
    r = post(client, encrypt({"captchaText": "0" * 2000}, KEY))
    assert r.status_code == 200 and decrypt(r.text, KEY)["status"] == 2
    assert engine.calls == []  # no OCR, nothing to submit
    saved = list(tmp_path.glob("*.png"))
    assert len(saved) == 1
