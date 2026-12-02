"""Intake: check that uploaded bytes are a real PNG/JPEG within limits and decode them to an RGB array."""

import io

import numpy as np
from PIL import Image, UnidentifiedImageError

from app.core.config import Settings

_MAGIC = {b"\x89PNG\r\n\x1a\n": "PNG", b"\xff\xd8\xff": "JPEG"}
SUPPORTED_FORMATS = tuple(_MAGIC.values())


class InvalidImageError(ValueError):
    """The upload is not a decodable image."""


class UnsupportedFormatError(InvalidImageError):
    """The upload is not PNG or JPEG."""


class FileTooLargeError(InvalidImageError):
    """The upload exceeds the configured byte or pixel limit."""


def detect_format(data: bytes) -> str | None:
    return next((fmt for magic, fmt in _MAGIC.items() if data.startswith(magic)), None)


def load_image(data: bytes, settings: Settings) -> np.ndarray:
    """Validate raw upload bytes and return an RGB uint8 array (H, W, 3). Nothing is written to disk."""
    if not data:
        raise InvalidImageError("empty file")
    if len(data) > settings.max_upload_bytes:
        raise FileTooLargeError(f"file exceeds {settings.max_upload_bytes} bytes")

    fmt = detect_format(data)
    if fmt is None:
        raise UnsupportedFormatError("only PNG and JPEG images are accepted")

    try:
        with Image.open(io.BytesIO(data)) as im:
            if im.format != fmt:
                raise UnsupportedFormatError(f"content is {im.format}, header says {fmt}")
            width, height = im.size
            if width * height > settings.max_image_pixels:
                raise FileTooLargeError(f"image has {width * height} pixels, limit is {settings.max_image_pixels}")
            im.load()  # forces a full decode, so truncated/corrupt files fail here
            return np.asarray(_to_rgb(im))
    except (UnidentifiedImageError, OSError, SyntaxError, Image.DecompressionBombError) as exc:
        raise InvalidImageError(f"cannot decode image: {exc}") from exc


def _to_rgb(im: Image.Image) -> Image.Image:
    # Flatten transparency onto white so transparent pixels don't turn black.
    if im.mode in ("RGBA", "LA") or (im.mode == "P" and "transparency" in im.info):
        rgba = im.convert("RGBA")
        background = Image.new("RGBA", rgba.size, (255, 255, 255, 255))
        return Image.alpha_composite(background, rgba).convert("RGB")
    return im.convert("RGB")
