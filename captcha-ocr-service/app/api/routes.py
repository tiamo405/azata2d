"""HTTP endpoints."""

import logging
import time

from fastapi import APIRouter, File, Request, UploadFile
from fastapi.concurrency import run_in_threadpool
from fastapi.responses import JSONResponse

from app.schemas.request import ErrorResponse, HealthResponse, InfoResponse, OCRResponse
from app.services.image_processor import preprocess
from app.services.image_validator import SUPPORTED_FORMATS, load_image
from app.services.ocr_engine import OCREngineError

log = logging.getLogger("app.api")
router = APIRouter()

_ERRORS = {code: {"model": ErrorResponse} for code in (400, 413, 415, 422, 500, 503, 504)}


@router.get("/health", response_model=HealthResponse, responses={503: {"model": HealthResponse}})
def health(request: Request):
    engine = request.app.state.engine
    try:
        engine.version()
        available = True
    except OCREngineError:
        available = False
    body = HealthResponse(status="ok" if available else "unavailable", engine=engine.name, engine_available=available)
    return JSONResponse(body.model_dump(), status_code=200 if available else 503)


@router.get("/api/v1/info", response_model=InfoResponse)
def info(request: Request) -> InfoResponse:
    settings, engine = request.app.state.settings, request.app.state.engine
    try:
        engine_version = engine.version()
    except OCREngineError:
        engine_version = None
    return InfoResponse(
        name=settings.app_name,
        version=settings.version,
        engine=engine.name,
        engine_version=engine_version,
        preprocess_steps=[f"{n}:{v:g}" if v is not None else n for n, v in request.app.state.pipeline],
        supported_formats=list(SUPPORTED_FORMATS),
        max_upload_bytes=settings.max_upload_bytes,
        ocr_timeout_seconds=settings.ocr_timeout_seconds,
    )


@router.post("/api/v1/ocr", response_model=OCRResponse, responses=_ERRORS)
async def ocr(request: Request, file: UploadFile = File(..., description="PNG or JPEG image")) -> OCRResponse:
    settings, engine, pipeline = request.app.state.settings, request.app.state.engine, request.app.state.pipeline
    start = time.perf_counter()
    # Read at most limit+1 bytes so an oversized upload is rejected without buffering all of it.
    data = await file.read(settings.max_upload_bytes + 1)

    def work():
        return engine.recognize(preprocess(load_image(data, settings), pipeline))

    result = await run_in_threadpool(work)
    elapsed_ms = int((time.perf_counter() - start) * 1000)
    log.info("ocr_done", extra={"bytes": len(data), "chars": len(result.text), "confidence": result.confidence, "processing_time_ms": elapsed_ms})
    return OCRResponse(text=result.text, confidence=result.confidence, processing_time_ms=elapsed_ms)
