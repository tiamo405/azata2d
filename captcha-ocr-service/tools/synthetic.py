"""Synthetic text-image generator for testing and evaluating the OCR service.

Images are rendered locally from random strings with configurable distortions, so every label is known.
Usage:
    python -m tools.synthetic --out samples/synthetic/clean --count 200 --seed 1
    python -m tools.synthetic --out samples/synthetic/noisy --count 200 --seed 2 --noise 0.6 --rotation 15
    python -m tools.synthetic --out samples/synthetic/vi_game --count 200 --seed 3 --vi-game
"""

import argparse
import csv
import random
import string
from dataclasses import dataclass
from pathlib import Path

from PIL import Image, ImageDraw, ImageFilter, ImageFont

DEFAULT_ALPHABET = string.ascii_uppercase + string.digits
FONT_CANDIDATES = [
    "/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf",
    "/usr/share/fonts/truetype/dejavu/DejaVuSansMono-Bold.ttf",
    "/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf",
]


@dataclass(frozen=True)
class Style:
    width: int = 200
    height: int = 64
    font_size: int = 36
    rotation: float = 0.0  # max per-character rotation, degrees
    noise: float = 0.0  # 0..1: amount of random lines and dots
    blur: float = 0.0  # Gaussian blur radius
    fg: int = 20  # text gray level
    bg: int = 245  # background gray level


def find_fonts(explicit: list[str] | None = None) -> list[str]:
    fonts = [f for f in (explicit or FONT_CANDIDATES) if Path(f).is_file()]
    if not fonts:
        raise FileNotFoundError("no TrueType font found; pass --font or install fonts-dejavu-core")
    return fonts


def random_text(rng: random.Random, length: int, alphabet: str = DEFAULT_ALPHABET) -> str:
    return "".join(rng.choice(alphabet) for _ in range(length))


def render(text: str, rng: random.Random, style: Style, fonts: list[str]) -> Image.Image:
    img = Image.new("L", (style.width, style.height), style.bg)
    font = ImageFont.truetype(rng.choice(fonts), style.font_size)
    slot = style.width / (len(text) + 1)
    for i, ch in enumerate(text):
        # Draw each character on its own transparent tile so it can be rotated independently.
        tile = Image.new("L", (style.font_size * 2, style.font_size * 2), 0)
        ImageDraw.Draw(tile).text((style.font_size, style.font_size), ch, font=font, fill=255, anchor="mm")
        if style.rotation:
            tile = tile.rotate(rng.uniform(-style.rotation, style.rotation), resample=Image.BICUBIC)
        cx = int(slot * (i + 1) + rng.uniform(-slot * 0.1, slot * 0.1))
        cy = int(style.height / 2 + rng.uniform(-style.height * 0.08, style.height * 0.08))
        img.paste(style.fg, (cx - tile.width // 2, cy - tile.height // 2), mask=tile)

    if style.noise:
        draw = ImageDraw.Draw(img)
        for _ in range(int(style.noise * 6)):
            points = [(rng.randint(0, style.width), rng.randint(0, style.height)) for _ in range(2)]
            draw.line(points, fill=rng.randint(60, 160), width=rng.randint(1, 2))
        for _ in range(int(style.noise * style.width * style.height * 0.03)):
            draw.point((rng.randrange(style.width), rng.randrange(style.height)), fill=rng.randint(0, 255))

    if style.blur:
        img = img.filter(ImageFilter.GaussianBlur(style.blur))
    return img


VI_NUMBER_WORDS = ["không", "một", "hai", "ba", "bốn", "năm", "sáu", "bảy", "tám", "chín"]


def vi_game_text(rng: random.Random) -> tuple[str, str]:
    """Avatar game captcha style: 2-3 digits plus one Vietnamese number word, e.g. ("485một", "4851")."""
    digits = [str(rng.randrange(10)) for _ in range(rng.choice((2, 3)))]
    word = rng.randrange(10)
    pos = rng.choice((len(digits), len(digits), rng.randrange(len(digits) + 1)))  # mostly at the end, as seen in the game
    shown = digits[:pos] + [VI_NUMBER_WORDS[word]] + digits[pos:]
    answer = digits[:pos] + [str(word)] + digits[pos:]
    return "".join(shown), "".join(answer)


def render_vi_game(text: str, rng: random.Random, fonts: list[str], specks: int = 36) -> Image.Image:
    """100x20 bold text, binarized the way the game client does (white text on black), plus 1-3 px specks.

    Mirrors a real captured sample: the client maps white/transparent pixels to 1 and everything else to 0.
    """
    w, h = 100, 20
    font_path = next((f for f in fonts if "Bold" in f), fonts[0])
    size = 17
    font = ImageFont.truetype(font_path, size)
    while size > 9 and ImageDraw.Draw(Image.new("L", (1, 1))).textlength(text, font=font) > w - 4:
        size -= 1
        font = ImageFont.truetype(font_path, size)
    img = Image.new("L", (w, h), 0)
    draw = ImageDraw.Draw(img)
    x = rng.randint(0, max(0, int(w - 2 - draw.textlength(text, font=font))))
    draw.text((x, h // 2 + rng.randint(-1, 1)), text, font=font, fill=255, anchor="lm")
    for _ in range(specks):
        sx, sy = rng.randrange(w), rng.randrange(h)
        draw.rectangle((sx, sy, sx + rng.choice((0, 0, 0, 1)), sy + rng.choice((0, 0, 1))), fill=rng.choice((0, 255)))
    return img.point(lambda v: 255 if v >= 128 else 0)


def generate(out: Path, count: int, seed: int, length: int, style: Style, fonts: list[str], vi_game: bool = False) -> Path:
    rng = random.Random(seed)
    out.mkdir(parents=True, exist_ok=True)
    labels = out / "labels.csv"
    with labels.open("w", newline="") as fh:
        writer = csv.writer(fh)
        writer.writerow(["file", "text"])
        for i in range(count):
            name = f"{i:05d}.png"
            if vi_game:
                shown, text = vi_game_text(rng)
                render_vi_game(shown, rng, fonts).save(out / name)
            else:
                text = random_text(rng, length)
                render(text, rng, style, fonts).save(out / name)
            writer.writerow([name, text])
    return labels


def main(argv: list[str] | None = None) -> None:
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument("--out", type=Path, required=True)
    p.add_argument("--count", type=int, default=100)
    p.add_argument("--seed", type=int, default=0)
    p.add_argument("--length", type=int, default=6)
    p.add_argument("--width", type=int, default=Style.width)
    p.add_argument("--height", type=int, default=Style.height)
    p.add_argument("--font-size", type=int, default=Style.font_size)
    p.add_argument("--rotation", type=float, default=0.0)
    p.add_argument("--noise", type=float, default=0.0)
    p.add_argument("--blur", type=float, default=0.0)
    p.add_argument("--fg", type=int, default=Style.fg)
    p.add_argument("--bg", type=int, default=Style.bg)
    p.add_argument("--font", action="append", help="TrueType font path (repeatable)")
    p.add_argument("--vi-game", action="store_true", help="Avatar game style: 100x20 digits + Vietnamese number word; label is the digit answer")
    a = p.parse_args(argv)
    style = Style(a.width, a.height, a.font_size, a.rotation, a.noise, a.blur, a.fg, a.bg)
    labels = generate(a.out, a.count, a.seed, a.length, style, find_fonts(a.font), a.vi_game)
    print(f"wrote {a.count} images and {labels}")


if __name__ == "__main__":
    main()
