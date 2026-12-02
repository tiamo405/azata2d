import pytest
from PIL import Image

from app.services.image_validator import (
    FileTooLargeError,
    InvalidImageError,
    UnsupportedFormatError,
    load_image,
)
from tests.conftest import png_bytes


def test_png_and_jpeg_decode_to_rgb(settings, text_image):
    for fmt in ("PNG", "JPEG"):
        arr = load_image(png_bytes(text_image, fmt), settings)
        assert arr.shape == (64, 200, 3) and arr.dtype.name == "uint8"


def test_empty_file(settings):
    with pytest.raises(InvalidImageError, match="empty"):
        load_image(b"", settings)


def test_byte_limit(settings, text_image):
    data = png_bytes(text_image)
    with pytest.raises(FileTooLargeError):
        load_image(data, settings.model_copy(update={"max_upload_bytes": len(data) - 1}))


def test_pixel_limit(settings, text_image):
    with pytest.raises(FileTooLargeError, match="pixels"):
        load_image(png_bytes(text_image), settings.model_copy(update={"max_image_pixels": 100}))


@pytest.mark.parametrize("data", [b"GIF89a....", b"hello world", b"%PDF-1.4"])
def test_other_formats_rejected(settings, data):
    with pytest.raises(UnsupportedFormatError):
        load_image(data, settings)


def test_gif_with_real_content_rejected(settings, text_image):
    with pytest.raises(UnsupportedFormatError):
        load_image(png_bytes(text_image, "GIF"), settings)


def test_truncated_png(settings, text_image):
    data = png_bytes(text_image)
    with pytest.raises(InvalidImageError):
        load_image(data[: len(data) // 2], settings)


def test_png_magic_with_garbage(settings):
    with pytest.raises(InvalidImageError):
        load_image(b"\x89PNG\r\n\x1a\n" + b"\x00" * 100, settings)


def test_transparent_pixels_become_white(settings):
    img = Image.new("RGBA", (10, 10), (0, 0, 0, 0))
    assert load_image(png_bytes(img), settings).min() == 255
