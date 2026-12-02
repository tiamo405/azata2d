"""Service configuration, read from environment variables (prefix OCR_) or a .env file."""

from functools import lru_cache
from typing import Literal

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

    # Post-processing of the OCR text: "" (none) or "vi_digits" (see services/postprocess.py)
    postprocess: str = ""

    # upxu.net-compatible endpoint (POST /api/v1/decaptcha), see services/upxu.py
    upxu_key: str = Field("k5NZbgYM1FCYJfFzBqkWiuRIpKQ2rWgb", min_length=32, max_length=32)  # static key shipped in the game JAR
    upxu_width: int = Field(100, gt=0)  # captchaText carries no width; every captured captcha is 100x20
    # Only answers matching this are returned as solved (status 1); the game locks the account after wrong answers.
    upxu_answer_pattern: str = r"^\d{4}$"
    # "solve": OCR and answer. "collect": only save captchas and reply status 2 (client neither answers nor
    # switches to manual), so the game keeps issuing new captchas without any wrong answer being submitted.
    upxu_mode: Literal["solve", "collect"] = "solve"
    upxu_collect_dir: str | None = None  # when set, every received captcha is saved there as PNG
    # Template model for the game captcha (tools/train_game_captcha.py). When the file exists, /api/v1/decaptcha uses
    # it instead of Tesseract. Answers whose mismatch exceeds the limit are refused (status 0 -> player types).
    game_model_path: str | None = "models/game_captcha.npz"
    game_max_mismatch: int = Field(180, gt=0)  # 5-fold CV: correct answers <= 170, the one error was 186

    # Logging
    log_level: str = "INFO"
    log_json: bool = True


@lru_cache
def get_settings() -> Settings:
    return Settings()
