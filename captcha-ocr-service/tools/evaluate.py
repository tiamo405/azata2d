"""Evaluate preprocessing pipelines x image conditions on synthetic data, using the same code path as the API
(PNG bytes -> load_image -> preprocess -> TesseractEngine).

Every sample is regenerated from a fixed seed ("<condition>:<index>"), so runs are reproducible.
Usage (inside the Docker image):
    python -m tools.evaluate --samples 200 --out reports
"""

import argparse
import io
import json
import os
import platform
import random
import time
from concurrent.futures import ProcessPoolExecutor
from datetime import datetime, timezone
from pathlib import Path

from app.core.config import Settings
from app.services.evaluation import Sample, summarize
from app.services.image_processor import parse_pipeline, preprocess
from app.services.image_validator import load_image
from app.services.ocr_engine import OCREngineError, OCRResult, TesseractEngine
from tools.synthetic import Style, find_fonts, random_text, render

TEXT_LENGTH = 6

CONDITIONS: dict[str, Style] = {
    "clean": Style(),
    "noise_0.3": Style(noise=0.3),
    "noise_0.6": Style(noise=0.6),
    "noise_1.0": Style(noise=1.0),
    "rotation_15": Style(rotation=15),
    "blur_1.0": Style(blur=1.0),
    "size_small": Style(width=100, height=32, font_size=18),
    "size_large": Style(width=400, height=128, font_size=72),
    "contrast_low": Style(fg=90, bg=170),
    "contrast_very_low": Style(fg=115, bg=145),
    "inverted": Style(fg=230, bg=25),
    "combined": Style(noise=0.6, rotation=10, blur=0.6, fg=70, bg=190),
}

PIPELINES: dict[str, str] = {
    "none": "",
    "gray": "grayscale",
    "gray_otsu": "grayscale,resize:2,otsu_threshold",
    "otsu_dark": "grayscale,resize:2,otsu_threshold,dark_text",
    "median_otsu": "grayscale,resize:2,denoise_median:3,otsu_threshold,dark_text",
    "median_otsu_close": "grayscale,resize:2,denoise_median:3,otsu_threshold,dark_text,morph_close:2",
    "clahe_otsu": "grayscale,contrast_clahe:2,resize:2,otsu_threshold,dark_text",
    "nlm_otsu": "grayscale,denoise_nlm:15,resize:2,otsu_threshold,dark_text",
    "adaptive": "grayscale,resize:2,denoise_median:3,adaptive_threshold:31,dark_text",
    # Round 2: keep grayscale (Tesseract binarizes internally), vary only scaling and denoising.
    "gray_resize2": "grayscale,resize:2",
    "gray_median": "grayscale,denoise_median:3",
    "gray_median_resize2": "grayscale,denoise_median:3,resize:2",
    "gray_resize2_median": "grayscale,resize:2,denoise_median:3",
    "gray_resize2_median5": "grayscale,resize:2,denoise_median:5",
}

_state: dict = {}


def _init_worker() -> None:
    settings = Settings(_env_file=None, log_json=False)
    _state.update(settings=settings, engine=TesseractEngine(settings), fonts=find_fonts())


def make_sample(condition: str, index: int, fonts: list[str]) -> tuple[str, bytes]:
    rng = random.Random(f"{condition}:{index}")
    text = random_text(rng, TEXT_LENGTH)
    buf = io.BytesIO()
    render(text, rng, CONDITIONS[condition], fonts).save(buf, "PNG")
    return text, buf.getvalue()


def run_combo(args: tuple[str, str, int]) -> dict:
    condition, pipeline_name, n = args
    settings, engine, fonts = _state["settings"], _state["engine"], _state["fonts"]
    pipeline = parse_pipeline(PIPELINES[pipeline_name])
    samples, errors, engine_errors = [], [], []
    for i in range(n):
        truth, data = make_sample(condition, i, fonts)
        start = time.perf_counter()
        try:
            result = engine.recognize(preprocess(load_image(data, settings), pipeline))
        except OCREngineError as exc:  # counted as a wrong, zero-confidence answer (the API returns 503)
            result = OCRResult("", 0.0)
            engine_errors.append(f"{condition}:{i} {exc}")
        elapsed = (time.perf_counter() - start) * 1000
        samples.append(Sample(truth, result.text, result.confidence, elapsed))
        if truth != result.text and len(errors) < 5:
            errors.append(f"{truth}->{result.text}")
    return {"condition": condition, "pipeline": pipeline_name, **summarize(samples), "example_errors": errors,
            "engine_errors": len(engine_errors), "engine_error_examples": engine_errors[:3]}


def pct(x: float | None) -> str:
    return "–" if x is None else f"{x * 100:.1f}"


def to_markdown(results: list[dict], meta: dict) -> str:
    conds = list(dict.fromkeys(r["condition"] for r in results))
    pipes = list(dict.fromkeys(r["pipeline"] for r in results))
    by = {(r["condition"], r["pipeline"]): r for r in results}
    out = [f"Generated {meta['generated_at']} — {meta['samples_per_combo']} samples per cell, "
           f"text length {TEXT_LENGTH}, alphabet A-Z0-9, Tesseract {meta['tesseract']}, {meta['workers']} workers.", ""]

    out += ["## Overall (mean over all conditions)", "",
            "| Pipeline | Steps | Full-string % | Char % | Conf. correct | Conf. wrong | Mean ms | p95 ms |",
            "|---|---|---|---|---|---|---|---|"]
    def avg(p, key):
        vals = [by[c, p][key] for c in conds if by[c, p][key] is not None]
        return sum(vals) / len(vals) if vals else None
    for p in sorted(pipes, key=lambda p: -avg(p, "full_string_accuracy")):
        out.append(f"| {p} | `{PIPELINES[p] or '(none)'}` | {pct(avg(p, 'full_string_accuracy'))} | {pct(avg(p, 'character_accuracy'))} | "
                   f"{pct(avg(p, 'mean_confidence_correct'))} | {pct(avg(p, 'mean_confidence_wrong'))} | "
                   f"{avg(p, 'mean_time_ms'):.0f} | {avg(p, 'p95_time_ms'):.0f} |")

    for key, title in [("full_string_accuracy", "Full-string accuracy %"), ("character_accuracy", "Character accuracy %")]:
        out += ["", f"## {title} by condition", "", "| Condition | " + " | ".join(pipes) + " |", "|---" * (len(pipes) + 1) + "|"]
        for c in conds:
            best = max(by[c, p][key] for p in pipes)
            cells = [f"**{pct(by[c, p][key])}**" if by[c, p][key] == best else pct(by[c, p][key]) for p in pipes]
            out.append(f"| {c} | " + " | ".join(cells) + " |")

    crashed = [r for r in results if r["engine_errors"]]
    out += ["", "## Engine errors (Tesseract failed on the image)", ""]
    out += [f"- {r['condition']} / {r['pipeline']}: {r['engine_errors']} of {r['samples']} ({'; '.join(r['engine_error_examples'])})" for r in crashed] or ["- none"]
    out += ["", "## Example errors (truth->predicted, first 5 per cell)", ""]
    for p in pipes:
        out.append(f"- **{p}**: " + "; ".join(f"{c}: {', '.join(by[c, p]['example_errors']) or '—'}" for c in conds))
    return "\n".join(out) + "\n"


def main(argv: list[str] | None = None) -> None:
    ap = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    ap.add_argument("--samples", type=int, default=200)
    ap.add_argument("--workers", type=int, default=max(1, (os.cpu_count() or 2) - 2))
    ap.add_argument("--out", type=Path, default=Path("reports"))
    ap.add_argument("--conditions", default=",".join(CONDITIONS))
    ap.add_argument("--pipelines", default=",".join(PIPELINES))
    a = ap.parse_args(argv)

    os.environ["OMP_THREAD_LIMIT"] = "1"  # one Tesseract thread per worker process; parallelism comes from the pool
    combos = [(c, p, a.samples) for c in a.conditions.split(",") for p in a.pipelines.split(",")]
    start = time.perf_counter()
    with ProcessPoolExecutor(a.workers, initializer=_init_worker) as pool:
        results = list(pool.map(run_combo, combos))
    _init_worker()
    meta = {
        "generated_at": datetime.now(timezone.utc).isoformat(timespec="seconds"),
        "samples_per_combo": a.samples,
        "workers": a.workers,
        "wall_time_s": round(time.perf_counter() - start, 1),
        "tesseract": _state["engine"].version(),
        "python": platform.python_version(),
        "engine_settings": {k: v for k, v in Settings(_env_file=None).model_dump().items() if k.startswith(("tesseract", "char"))},
    }
    a.out.mkdir(parents=True, exist_ok=True)
    (a.out / "evaluation.json").write_text(json.dumps({"meta": meta, "conditions": {k: vars(v) for k, v in CONDITIONS.items()},
                                                       "pipelines": PIPELINES, "results": results}, indent=2))
    (a.out / "evaluation.md").write_text(to_markdown(results, meta))
    print(f"{len(combos)} combos x {a.samples} samples in {meta['wall_time_s']}s -> {a.out}/evaluation.md")


if __name__ == "__main__":
    main()
