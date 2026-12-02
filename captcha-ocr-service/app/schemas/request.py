"""Pydantic request/response models for the public API."""

from typing import Literal

from pydantic import BaseModel, Field


class OCRResponse(BaseModel):
    success: Literal[True] = True
    text: str = Field(examples=["SAMPLE123"])
    confidence: float = Field(ge=0.0, le=1.0, examples=[0.95])
    processing_time_ms: int = Field(ge=0, examples=[120])


class ErrorResponse(BaseModel):
    success: Literal[False] = False
    error: str = Field(description="Machine-readable error code", examples=["unsupported_format"])
    detail: str = Field(examples=["only PNG and JPEG images are accepted"])


class HealthResponse(BaseModel):
    status: Literal["ok", "unavailable"]
    engine: str
    engine_available: bool


class InfoResponse(BaseModel):
    name: str
    version: str
    engine: str
    engine_version: str | None
    preprocess_steps: list[str]
    supported_formats: list[str]
    max_upload_bytes: int
    ocr_timeout_seconds: float
