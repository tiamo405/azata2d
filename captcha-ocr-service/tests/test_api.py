from app.services.ocr_engine import OCREngineError, OCRTimeoutError
from tests.conftest import FakeEngine, png_bytes


def post(client, data, name="x.png", ctype="image/png"):
    return client.post("/api/v1/ocr", files={"file": (name, data, ctype)})


def test_ocr_success(make_client, text_image):
    engine = FakeEngine()
    r = post(make_client(engine), png_bytes(text_image))
    assert r.status_code == 200
    body = r.json()
    assert body["success"] is True and body["text"] == "SAMPLE123" and body["confidence"] == 0.95
    assert isinstance(body["processing_time_ms"], int)
    assert engine.calls[0].ndim == 2  # default pipeline delivered a preprocessed grayscale image
    assert "x-request-id" in r.headers


def test_jpeg_accepted(make_client, text_image):
    assert post(make_client(), png_bytes(text_image, "JPEG"), "x.jpg", "image/jpeg").status_code == 200


def test_unsupported_format(make_client):
    r = post(make_client(), b"not an image", "x.txt", "text/plain")
    assert r.status_code == 415 and r.json() == {"success": False, "error": "unsupported_format", "detail": "only PNG and JPEG images are accepted"}


def test_spoofed_content_type_is_ignored(make_client):
    assert post(make_client(), b"GIF89a fake", "x.png", "image/png").status_code == 415


def test_corrupt_png(make_client, text_image):
    data = png_bytes(text_image)
    r = post(make_client(), data[: len(data) // 2])
    assert r.status_code == 400 and r.json()["error"] == "invalid_image"


def test_empty_file(make_client):
    assert post(make_client(), b"").json()["error"] == "invalid_image"


def test_file_too_large(make_client, text_image):
    r = post(make_client(max_upload_bytes=100), png_bytes(text_image))
    assert r.status_code == 413 and r.json()["error"] == "file_too_large"


def test_oversized_body_rejected_before_parsing(make_client):
    r = post(make_client(max_upload_bytes=1000), b"\x89PNG\r\n\x1a\n" + b"\x00" * 50_000)
    assert r.status_code == 413 and r.json()["detail"].startswith("request body exceeds")


def test_missing_content_length_rejected(make_client):
    def chunks():
        yield b"--x\r\n"

    r = make_client().post("/api/v1/ocr", content=chunks(), headers={"content-type": "multipart/form-data; boundary=x"})
    assert r.status_code == 411 and r.json()["error"] == "length_required"


def test_missing_file_field(make_client):
    r = make_client().post("/api/v1/ocr")
    assert r.status_code == 422 and r.json()["error"] == "validation_error"


def test_ocr_timeout(make_client, text_image):
    r = post(make_client(FakeEngine(error=OCRTimeoutError("slow"))), png_bytes(text_image))
    assert r.status_code == 504 and r.json()["error"] == "ocr_timeout"


def test_engine_failure_hides_details(make_client, text_image):
    r = post(make_client(FakeEngine(error=OCREngineError("secret path /x"))), png_bytes(text_image))
    assert r.status_code == 503 and r.json() == {"success": False, "error": "ocr_engine_error", "detail": "OCR engine failed"}


def test_unexpected_error_is_500(make_client, text_image):
    r = post(make_client(FakeEngine(error=ValueError("bug"))), png_bytes(text_image))
    assert r.status_code == 500 and r.json()["error"] == "internal_error"


def test_health(make_client):
    assert make_client().get("/health").json() == {"status": "ok", "engine": "fake", "engine_available": True}
    r = make_client(FakeEngine(error=OCREngineError("missing"))).get("/health")
    assert r.status_code == 503 and r.json()["engine_available"] is False


def test_info(make_client):
    body = make_client().get("/api/v1/info").json()
    assert body["engine"] == "fake" and body["engine_version"] == "1.0"
    assert body["preprocess_steps"] == ["grayscale", "denoise_median:3"]
    assert body["supported_formats"] == ["PNG", "JPEG"] and body["max_upload_bytes"] == 200_000


def test_docs_and_openapi(make_client):
    client = make_client()
    assert client.get("/docs").status_code == 200
    assert "/api/v1/ocr" in client.get("/openapi.json").json()["paths"]
