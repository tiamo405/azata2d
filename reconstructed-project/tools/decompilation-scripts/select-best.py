#!/usr/bin/env python3
"""Pick, per class, the decompiler output with the fewest ECJ errors (ties: vineflower > cfr > procyon),
copy it into src/main/java and write analysis/decompiler-comparison/selection.tsv.

usage: select-best.py   (run from the project root, after decompile-all.sh and compile-check.sh)
"""
import os
import re
import shutil
import sys

TOOLS = ["vineflower", "cfr", "procyon", "vineflower-vm", "cfr-agg"]
CMP = "analysis/decompiler-comparison"
DST = "src/main/java"
MARKERS = {
    "vineflower": [r"\$VF: Couldn't be decompiled", r"<unrepresentable>", r"\$VF: Irreducible"],
    "cfr": [r"Unable to fully structure code", r"This method has failed to decompile", r"\*\* GOTO", r"Exception decompiling"],
    "procyon": [r"This method could not be decompiled", r"\bgoto\b"],
}
MARKERS["vineflower-vm"] = MARKERS["vineflower"]
MARKERS["cfr-agg"] = MARKERS["cfr"]


def errors(tool):
    d = {}
    with open(f"{CMP}/{tool}.ecj.txt.per-file") as f:
        for line in f:
            n, path = line.split()
            d[os.path.relpath(path, os.path.abspath(f"{CMP}/{tool}"))] = int(n)
    return d


def main():
    err = {t: errors(t) for t in TOOLS}
    files = sorted(os.path.relpath(os.path.join(r, f), f"{CMP}/cfr")
                   for r, _, fs in os.walk(f"{CMP}/cfr") for f in fs if f.endswith(".java"))
    if os.path.isdir(DST):
        shutil.rmtree(DST)
    rows = []
    for rel in files:
        cand = []
        for rank, t in enumerate(TOOLS):
            p = f"{CMP}/{t}/{rel}"
            if not os.path.exists(p):
                continue
            src = open(p, encoding="utf-8").read()
            marks = sum(len(re.findall(m, src)) for m in MARKERS[t])
            name = os.path.basename(rel)[:-5]
            # a crashed decompiler may leave an empty file: zero compile errors but no class at all
            e = err[t].get(rel, 0) if re.search(r"\b(class|interface)\s+" + re.escape(name) + r"\b", src) else 10**6
            cand.append((e, marks, rank, t))
        cand.sort()
        e, marks, _, t = cand[0]
        os.makedirs(os.path.dirname(f"{DST}/{rel}"), exist_ok=True)
        shutil.copyfile(f"{CMP}/{t}/{rel}", f"{DST}/{rel}")
        rows.append((rel, t, e, marks, " ".join(f"{c[3]}={c[0]}" for c in sorted(cand, key=lambda c: c[2]))))
    with open(f"{CMP}/selection.tsv", "w") as f:
        f.write("file\tchosen\terrors\tmarkers\tall\n")
        for r in rows:
            f.write("\t".join(map(str, r)) + "\n")
    clean = sum(1 for r in rows if r[2] == 0)
    by = {t: sum(1 for r in rows if r[1] == t) for t in TOOLS}
    print(f"{len(rows)} classes, {clean} with 0 errors in chosen version; chosen: {by}")


if __name__ == "__main__":
    sys.exit(main())
