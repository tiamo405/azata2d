"""Train (and cross-validate) the Avatar game captcha template model.

Usage (inside the Docker image, from the service folder):
    python -m tools.train_game_captcha --data samples/game --out models/game_captcha.npz --cv 5
The data folder holds PNG captchas and labels.csv with columns file,shown,answer (e.g. x.png,485một,4851).
"""

import argparse
import csv
import random
from pathlib import Path

import cv2

from app.services.game_captcha import text_mask, train


def load(data: Path) -> list[tuple]:
    rows = list(csv.DictReader((data / "labels.csv").open(encoding="utf-8")))
    return [(text_mask(cv2.imread(str(data / r["file"]), cv2.IMREAD_GRAYSCALE)), r["shown"], r["answer"]) for r in rows]


def cross_validate(samples: list[tuple], folds: int, seed: int = 0) -> list[tuple[str, str, int]]:
    """Returns (truth, predicted, mismatch) for every sample, each predicted by a model that never saw it."""
    order = samples[:]
    random.Random(seed).shuffle(order)
    out = []
    for k in range(folds):
        model = train([(m, s) for i, (m, s, _) in enumerate(order) if i % folds != k])
        for mask, _, answer in order[k::folds]:
            r = model.decode(mask)[0]
            out.append((answer, r.answer, r.mismatch))
    return out


def main(argv: list[str] | None = None) -> None:
    p = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    p.add_argument("--data", type=Path, default=Path("samples/game"))
    p.add_argument("--out", type=Path, default=Path("models/game_captcha.npz"))
    p.add_argument("--cv", type=int, default=0, help="k-fold cross-validation before training on everything")
    a = p.parse_args(argv)
    samples = load(a.data)
    print(f"{len(samples)} labelled captchas")
    if a.cv:
        res = cross_validate(samples, a.cv)
        ok = [m for t, g, m in res if t == g]
        bad = sorted((m, t, g) for t, g, m in res if t != g)
        print(f"{a.cv}-fold CV: {len(ok)}/{len(res)} = {len(ok) / len(res):.1%}")
        print(f"mismatch of correct answers: max {max(ok)}, p99 {sorted(ok)[int(len(ok) * 0.99) - 1]}")
        print("wrong (mismatch, truth, got):", bad)
        for limit in (250, 300, 350, 400, 450):
            sent = [(t, g) for t, g, m in res if m <= limit]
            wrong = sum(t != g for t, g in sent)
            print(f"  max_mismatch={limit}: answers {len(sent)}/{len(res)}, wrong among them {wrong}")
    model = train([(m, s) for m, s, _ in samples])
    a.out.parent.mkdir(parents=True, exist_ok=True)
    model.save(a.out)
    print(f"saved {len(model.templates)} templates to {a.out}")


if __name__ == "__main__":
    main()
