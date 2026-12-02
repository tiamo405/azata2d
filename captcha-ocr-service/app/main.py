"""FastAPI application factory: wiring, error mapping and request logging."""

import logging
import time
import uuid
from pathlib import Path

from fastapi import FastAPI, Request
from fastapi.exceptions import RequestValidationError
from fastapi.responses import JSONResponse

from app.api.routes import router
from app.core.config import Settings, get_settings
from app.core.logging import setup_logging
from app.services.image_processor import parse_pipeline
from app.services.image_validator import FileTooLargeError, InvalidImageError, UnsupportedFormatError
from app.services.game_captcha import GameCaptchaModel
from app.services.postprocess import get_postprocessor
from app.services.ocr_engine import OCREngine, OCREngineError, OCRTimeoutError, TesseractEngine

log = logging.getLogger("app")


def _error(status: int, code: str, detail: str) -> JSONResponse:
    return JSONResponse({"success": False, "error": code, "detail": detail}, status_code=status)


def create_app(settings: Settings | None = None, engine: OCREngine | None = None) -> FastAPI:
    settings = settings or get_settings()
    setup_logging(settings.log_level, settings.log_json)

    app = FastAPI(title=settings.app_name, version=settings.version, description="Self-hosted OCR service for text images.")
    app.state.settings = settings
    app.state.pipeline = parse_pipeline(settings.preprocess_steps)  # fail at startup on a bad pipeline
    app.state.postprocess = get_postprocessor(settings.postprocess)
    model_path = Path(settings.game_model_path) if settings.game_model_path else None
    app.state.game_model = GameCaptchaModel.load(model_path) if model_path and model_path.is_file() else None
    app.state.engine = engine or TesseractEngine(settings)
    app.include_router(router)

    # Multipart overhead (boundaries, part headers) on top of the file itself.
    body_limit = settings.max_upload_bytes + 16_384

    @app.middleware("http")
    async def access_log(request: Request, call_next):
        request_id = request.headers.get("x-request-id") or uuid.uuid4().hex
        start = time.perf_counter()
        if request.method == "POST":
            # Reject oversized bodies before the multipart parser buffers them (it spools >1 MB to a temp file).
            length = request.headers.get("content-length")
            if length is None or not length.isdigit():
                response = _error(411, "length_required", "Content-Length header is required")
            elif int(length) > body_limit:
                response = _error(413, "file_too_large", f"request body exceeds {body_limit} bytes")
            else:
                response = await call_next(request)
        else:
            response = await call_next(request)
        response.headers["x-request-id"] = request_id
        log.info(
            "request",
            extra={
                "request_id": request_id,
                "method": request.method,
                "path": request.url.path,
                "status": response.status_code,
                "duration_ms": round((time.perf_counter() - start) * 1000, 1),
            },
        )
        return response

    # Order matters only for subclasses: FastAPI picks the most specific handler.
    @app.exception_handler(UnsupportedFormatError)
    async def _unsupported(_, exc):
        return _error(415, "unsupported_format", str(exc))

    @app.exception_handler(FileTooLargeError)
    async def _too_large(_, exc):
        return _error(413, "file_too_large", str(exc))

    @app.exception_handler(InvalidImageError)
    async def _invalid(_, exc):
        return _error(400, "invalid_image", str(exc))

    @app.exception_handler(OCRTimeoutError)
    async def _timeout(_, exc):
        log.warning("ocr_timeout", extra={"detail": str(exc)})
        return _error(504, "ocr_timeout", str(exc))

    @app.exception_handler(OCREngineError)
    async def _engine(_, exc):
        log.error("ocr_engine_error", extra={"detail": str(exc)})
        return _error(503, "ocr_engine_error", "OCR engine failed")

    @app.exception_handler(RequestValidationError)
    async def _validation(_, exc):
        return _error(422, "validation_error", "; ".join(f"{'.'.join(map(str, e['loc']))}: {e['msg']}" for e in exc.errors()))

    @app.exception_handler(Exception)
    async def _unexpected(_, exc):
        log.exception("unhandled_error")
        return _error(500, "internal_error", "internal server error")

    return app


app = create_app()
