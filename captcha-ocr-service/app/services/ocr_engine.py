"""OCR engines. The API depends only on the `OCREngine` protocol, so another engine can be plugged in."""

import html
import re
from dataclasses import dataclass
from typing import Protocol

import numpy as np
import pytesseract

from app.core.config import Settings


class OCREngineError(RuntimeError):
    """The engine failed or is not installed."""


class OCRTimeoutError(OCREngineError):
    """The engine did not finish within the configured timeout."""


@dataclass(frozen=True)
class OCRResult:
    text: str
    confidence: float  # 0.0 - 1.0


class OCREngine(Protocol):
    name: str

    def version(self) -> str: ...

    def recognize(self, image: np.ndarray) -> OCRResult: ...


class TesseractEngine:
    name = "tesseract"

    def __init__(self, settings: Settings):
        self.settings = settings
        if settings.tesseract_cmd:
            pytesseract.pytesseract.tesseract_cmd = settings.tesseract_cmd

    def _config(self) -> str:
        s = self.settings
        parts = [f"--oem {s.tesseract_oem}", f"--psm {s.tesseract_psm}"]
        if s.tessdata_dir:
            parts.append(f'--tessdata-dir "{s.tessdata_dir}"')
        if s.char_whitelist:
            parts.append(f"-c tessedit_char_whitelist={s.char_whitelist}")
        return " ".join(parts)

    def version(self) -> str:
        try:
            return str(pytesseract.get_tesseract_version())
        except (pytesseract.TesseractNotFoundError, OSError) as exc:
            raise OCREngineError(f"tesseract not available: {exc}") from exc

    def recognize(self, image: np.ndarray) -> OCRResult:
        try:
            # hOCR with per-character boxes: Tesseract 5 reports word confidence 0 whenever a char whitelist
            # is set, but per-character confidences (x_conf) stay meaningful.
            hocr = pytesseract.image_to_pdf_or_hocr(
                image,
                lang=self.settings.tesseract_lang,
                config=self._config() + " -c hocr_char_boxes=1",
                extension="hocr",
                timeout=self.settings.ocr_timeout_seconds,  # pytesseract kills the subprocess on timeout
            )
        except RuntimeError as exc:
            if "timeout" in str(exc).lower():
                raise OCRTimeoutError(f"OCR exceeded {self.settings.ocr_timeout_seconds}s") from exc
            raise OCREngineError(str(exc)) from exc
        except (pytesseract.TesseractNotFoundError, pytesseract.TesseractError, OSError) as exc:
            raise OCREngineError(str(exc)) from exc
        return parse_hocr(hocr.decode("utf-8", "replace"))


_CHAR = re.compile(r"class='ocrx_cinfo' title='[^']*?x_conf ([\d.]+)[^']*'>([^<]*)</span>")


def parse_hocr(hocr: str) -> OCRResult:
    """Join recognized characters (no spaces) and average their confidences."""
    chars = [(html.unescape(ch), float(conf)) for conf, ch in _CHAR.findall(hocr) if ch.strip()]
    if not chars:
        return OCRResult(text="", confidence=0.0)
    confidence = sum(c for _, c in chars) / len(chars) / 100
    return OCRResult(text="".join(ch for ch, _ in chars), confidence=round(min(max(confidence, 0.0), 1.0), 4))
