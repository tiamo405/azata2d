"""Drop-in replacement for the upxu.net `deCaptcha` protocol used by the Avatar game client.

Request body: Base64(AES-256-CBC(JSON), key = the client's static 32-char key, IV = 16 zero bytes, PKCS7).
The JSON carries `captchaText`: the captcha binarized row by row, '1' = white/transparent pixel, '0' = anything else
(`u3.java`). Width is not sent; captured captchas are always 100x20. Other fields (userName, memory, platform,
providerAndClientType) are ignored and never stored.
Response body: same encryption of `{"status": 1|0|2, "captcha": "...", "message": "..."}` (read by `vh.java`;
status 2 = collect mode: the client does nothing, so no answer is submitted).
"""

import base64
import binascii
import json
import time
import uuid
from pathlib import Path

import cv2
import numpy as np
from cryptography.hazmat.primitives import padding
from cryptography.hazmat.primitives.ciphers import Cipher, algorithms, modes

_IV = bytes(16)


class UpxuRequestError(ValueError):
    """The body is not a valid encrypted deCaptcha request."""


def encrypt(obj: dict, key: str) -> str:
    padder = padding.PKCS7(128).padder()
    data = padder.update(json.dumps(obj, ensure_ascii=True).encode()) + padder.finalize()
    enc = Cipher(algorithms.AES(key.encode()), modes.CBC(_IV)).encryptor()
    return base64.b64encode(enc.update(data) + enc.finalize()).decode()


def decrypt(body: str, key: str) -> dict:
    try:
        raw = base64.b64decode(body.strip(), validate=True)
        dec = Cipher(algorithms.AES(key.encode()), modes.CBC(_IV)).decryptor()
        data = dec.update(raw) + dec.finalize()
        unpadder = padding.PKCS7(128).unpadder()
        obj = json.loads(unpadder.update(data) + unpadder.finalize())
    except (binascii.Error, ValueError, UnicodeDecodeError) as exc:
        raise UpxuRequestError(f"cannot decrypt request: {exc}") from exc
    if not isinstance(obj, dict):
        raise UpxuRequestError("request JSON is not an object")
    return obj


def bits_to_image(bits: object, width: int) -> np.ndarray:
    """'1' -> white background, '0' -> black text: a gray image the normal preprocessing pipeline accepts."""
    if not isinstance(bits, str) or not bits or len(bits) % width or set(bits) - {"0", "1"}:
        raise UpxuRequestError(f"captchaText must be a non-empty 0/1 string whose length is a multiple of {width}")
    return np.where(np.frombuffer(bits.encode(), np.uint8) == ord("1"), 255, 0).astype(np.uint8).reshape(-1, width)


def save_captcha(image: np.ndarray, directory: str) -> Path:
    """Store a received captcha for labelling (`<unix ms>_<random>.png`); the image holds no user data."""
    path = Path(directory) / f"{int(time.time() * 1000)}_{uuid.uuid4().hex[:6]}.png"
    path.parent.mkdir(parents=True, exist_ok=True)
    cv2.imwrite(str(path), image)
    return path
