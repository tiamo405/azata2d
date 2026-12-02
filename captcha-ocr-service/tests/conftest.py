import io
import random
import shutil

import numpy as np
import pytest
from fastapi.testclient import TestClient
from PIL import Image

from app.core.config import Settings
from app.main import create_app
from app.services.ocr_engine import OCRResult
from tools.synthetic import Style, find_fonts, render

HAS_TESSERACT = shutil.which("tesseract") is not None


def png_bytes(img: Image.Image, fmt: str = "PNG") -> bytes:
    buf = io.BytesIO()
    img.save(buf, fmt)
    return buf.getvalue()


@pytest.fixture
def settings() -> Settings:
    return Settings(_env_file=None, log_json=False, max_upload_bytes=200_000, game_model_path=None)


@pytest.fixture
def text_image() -> Image.Image:
    return render("AB12CD", random.Random(0), Style(), find_fonts())


class FakeEngine:
    name = "fake"

    def __init__(self, result=OCRResult("SAMPLE123", 0.95), error: Exception | None = None):
        self.result, self.error, self.calls = result, error, []

    def version(self) -> str:
        if self.error:
            raise self.error
        return "1.0"

    def recognize(self, image: np.ndarray) -> OCRResult:
        self.calls.append(image)
        if self.error:
            raise self.error
        return self.result


@pytest.fixture
def make_client(settings):
    def _make(engine=None, **overrides) -> TestClient:
        s = settings.model_copy(update=overrides)
        return TestClient(create_app(s, engine or FakeEngine()), raise_server_exceptions=False)

    return _make
