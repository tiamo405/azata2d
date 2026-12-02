"""Service configuration, read from environment variables (prefix OCR_) or a .env file."""

from functools import lru_cache

from pydantic import Field
from pydantic_settings import BaseSettings, SettingsConfigDict


class Settings(BaseSettings):
    model_config = SettingsConfigDict(env_prefix="OCR_", env_file=".env", extra="ignore")

    app_name: str = "captcha-ocr-service"
    version: str = "0.1.0"

    # Input limits
    max_upload_bytes: int = Field(1_048_576, gt=0)
    max_image_pixels: int = Field(4_000_000, gt=0)  # guards against decompression bombs

    # OCR engine
    ocr_timeout_seconds: float = Field(10.0, gt=0)
    tesseract_cmd: str | None = None  # path to the tesseract binary; None = look it up on PATH
    tesseract_lang: str = "eng"
    tesseract_psm: int = Field(7, ge=0, le=13)  # 7 = treat the image as a single text line
    tesseract_oem: int = Field(1, ge=0, le=3)  # 1 = LSTM engine only
    tessdata_dir: str | None = None  # folder with custom *.traineddata (e.g. ./models)
    char_whitelist: str = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789"

    # Preprocessing: comma-separated steps, each "name" or "name:value" (see services/image_processor.py)
    preprocess_steps: str = "grayscale,denoise_median:3"  # best overall in docs/ocr-evaluation.md

    # Logging
    log_level: str = "INFO"
    log_json: bool = True


@lru_cache
def get_settings() -> Settings:
    return Settings()
