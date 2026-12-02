import numpy as np
import pytesseract
import pytest

from app.services.image_processor import parse_pipeline, preprocess
from app.services.ocr_engine import OCREngineError, OCRTimeoutError, TesseractEngine
from tests.conftest import HAS_TESSERACT

BLANK = np.full((10, 10), 255, np.uint8)


def cinfo(ch, conf):
    return f"<span class='ocrx_cinfo' title='x_bboxes 1 2 3 4; x_conf {conf}'>{ch}</span>"


def fake_hocr(*chars):
    body = "<span class='ocrx_word' title='bbox 0 0 9 9; x_wconf 0'>" + "".join(cinfo(c, v) for c, v in chars) + "</span>"
    return lambda *a, **k: body.encode()


def test_parses_chars_and_averages_confidence(settings, monkeypatch):
    monkeypatch.setattr(pytesseract, "image_to_pdf_or_hocr", fake_hocr(("A", 90), ("B", 60), (" ", 10), ("&amp;", 30)))
    result = TesseractEngine(settings).recognize(BLANK)
    assert result.text == "AB&"
    assert result.confidence == pytest.approx((90 + 60 + 30) / 3 / 100, abs=1e-4)


def test_no_text_gives_zero_confidence(settings, monkeypatch):
    monkeypatch.setattr(pytesseract, "image_to_pdf_or_hocr", fake_hocr())
    result = TesseractEngine(settings).recognize(BLANK)
    assert (result.text, result.confidence) == ("", 0.0)


def test_config_includes_whitelist_psm_and_tessdata(settings):
    cfg = TesseractEngine(settings.model_copy(update={"tessdata_dir": "/models"}))._config()
    assert "--psm 7" in cfg and "tessedit_char_whitelist=ABC" in cfg and '--tessdata-dir "/models"' in cfg


def _raise(exc):
    def f(*a, **k):
        raise exc

    return f


def test_timeout_maps_to_timeout_error(settings, monkeypatch):
    monkeypatch.setattr(pytesseract, "image_to_pdf_or_hocr", _raise(RuntimeError("Tesseract process timeout")))
    with pytest.raises(OCRTimeoutError):
        TesseractEngine(settings).recognize(BLANK)


@pytest.mark.parametrize("exc", [pytesseract.TesseractNotFoundError(), pytesseract.TesseractError(1, "bad lang"), RuntimeError("boom")])
def test_engine_failures_map_to_engine_error(settings, monkeypatch, exc):
    monkeypatch.setattr(pytesseract, "image_to_pdf_or_hocr", _raise(exc))
    with pytest.raises(OCREngineError):
        TesseractEngine(settings).recognize(BLANK)


def test_missing_binary_reported_by_version(settings):
    with pytest.raises(OCREngineError):
        TesseractEngine(settings.model_copy(update={"tesseract_cmd": "/nonexistent/tesseract"})).version()
    pytesseract.pytesseract.tesseract_cmd = "tesseract"  # undo the global set by the engine


@pytest.mark.skipif(not HAS_TESSERACT, reason="tesseract binary not installed")
def test_real_tesseract_reads_clean_synthetic_text(settings, text_image):
    image = preprocess(np.asarray(text_image.convert("RGB")), parse_pipeline(settings.preprocess_steps))
    result = TesseractEngine(settings).recognize(image)
    assert result.text == "AB12CD"
    assert 0 < result.confidence <= 1


@pytest.mark.skipif(not HAS_TESSERACT, reason="tesseract binary not installed")
def test_real_tesseract_timeout_kills_process(settings, text_image):
    engine = TesseractEngine(settings.model_copy(update={"ocr_timeout_seconds": 0.001}))
    with pytest.raises(OCRTimeoutError):
        engine.recognize(np.asarray(text_image.convert("L")))
