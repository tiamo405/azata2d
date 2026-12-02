import numpy as np
import pytest

from app.services.image_processor import STEPS, parse_pipeline, preprocess


@pytest.fixture
def rgb(text_image):
    return np.asarray(text_image.convert("RGB"))


def test_parse_pipeline():
    assert parse_pipeline(" grayscale, resize:3 ,,otsu_threshold") == [("grayscale", None), ("resize", 3.0), ("otsu_threshold", None)]


@pytest.mark.parametrize("spec,match", [("nope", "unknown"), ("resize:big", "numeric")])
def test_parse_pipeline_errors(spec, match):
    with pytest.raises(ValueError, match=match):
        parse_pipeline(spec)


@pytest.mark.parametrize("name", sorted(STEPS))
def test_every_step_runs_on_rgb_and_gray(name, rgb):
    for img in (rgb, preprocess(rgb, [("grayscale", None)])):
        out = STEPS[name](img, None)
        assert out.dtype == np.uint8 and out.size > 0


def test_resize_scales_dimensions(rgb):
    assert preprocess(rgb, parse_pipeline("grayscale,resize:2")).shape == (128, 400)


@pytest.mark.parametrize("step", ["otsu_threshold", "adaptive_threshold", "fixed_threshold"])
def test_thresholds_are_binary(step, rgb):
    assert set(np.unique(STEPS[step](rgb, None))) <= {0, 255}


def test_dark_text_inverts_dark_background():
    dark = np.full((10, 10), 10, np.uint8)
    assert STEPS["dark_text"](dark, None).mean() > 127
    light = np.full((10, 10), 240, np.uint8)
    assert STEPS["dark_text"](light, None).mean() > 127


def test_morph_close_removes_dark_dots_on_white():
    img = np.full((20, 20), 255, np.uint8)
    img[5, 5] = 0  # single dark noise pixel on white
    assert STEPS["morph_close"](img, 3)[5, 5] == 255
