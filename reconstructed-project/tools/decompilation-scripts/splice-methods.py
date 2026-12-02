#!/usr/bin/env python3
"""Method-level merge: for every method/constructor/static block that still has ECJ errors in src/main/java,
try the same member from the other decompilers' outputs and keep it if that member then compiles cleanly
(and the file gets no new errors elsewhere). Writes analysis/decompiler-comparison/splices.tsv.

usage: splice-methods.py   (from the project root, after select-best.py)
"""
import os
import re
import subprocess

TOOLS = ["vineflower", "cfr", "procyon", "vineflower-vm", "cfr-agg"]
CMP = "analysis/decompiler-comparison"
SRC = "src/main/java"
REPORT = "build/ecj-splice.txt"


def compile_errors():
    subprocess.run(["tools/decompilation-scripts/compile-check.sh", SRC, REPORT], check=True, stdout=subprocess.DEVNULL)
    errs = {}
    for m in re.finditer(r"ERROR in (\S+) \(at line (\d+)\)", open(REPORT, encoding="utf-8", errors="replace").read()):
        errs.setdefault(os.path.relpath(m.group(1), os.path.abspath(SRC)), []).append(int(m.group(2)))
    return errs


def members(src):
    """[(key, start_offset, end_offset)] for members with a body at class-body depth."""
    out, depth, i, n = [], 0, 0, len(src)
    member_start = None
    body_depth = None
    while i < n:
        c = src[i]
        if src.startswith("//", i):
            i = src.find("\n", i); i = n if i < 0 else i; continue
        if src.startswith("/*", i):
            j = src.find("*/", i + 2); i = n if j < 0 else j + 2; continue
        if c in "\"'":
            j = i + 1
            while j < n and src[j] != c:
                j += 2 if src[j] == "\\" else 1
            i = j + 1; continue
        if c == "{":
            depth += 1
            if body_depth is None:
                body_depth = depth          # class body
                member_start = i + 1
            elif depth == body_depth + 1 and member_start is not None:
                header = src[member_start:i]
                key = member_key(header)
                start = member_start
                # find matching close
                d, j = 1, i + 1
                while j < n and d:
                    if src.startswith("//", j):
                        j = src.find("\n", j); j = n if j < 0 else j; continue
                    if src.startswith("/*", j):
                        k = src.find("*/", j + 2); j = n if k < 0 else k + 2; continue
                    if src[j] in "\"'":
                        q, k = src[j], j + 1
                        while k < n and src[k] != q:
                            k += 2 if src[k] == "\\" else 1
                        j = k + 1; continue
                    if src[j] == "{": d += 1
                    elif src[j] == "}": d -= 1
                    j += 1
                if key:
                    out.append((key, start, j))
                depth -= 1
                i = j
                member_start = j
                continue
        elif c == "}":
            depth -= 1
        elif c == ";" and body_depth is not None and depth == body_depth:
            member_start = i + 1
        i += 1
    return out


def member_key(header):
    h = re.sub(r"//[^\n]*|/\*.*?\*/|@\w+", " ", header, flags=re.S).strip()
    if re.fullmatch(r"static", h):
        return "<clinit>"
    m = re.search(r"([\w$]+)\s*\(([^()]*)\)\s*(throws[^{]*)?$", h)
    if not m or "=" in h:
        return None
    params = []
    for p in [x.strip() for x in m.group(2).split(",") if x.strip()]:
        p = re.sub(r"\bfinal\s+", "", p)
        typ = p.rsplit(None, 1)[0] if len(p.split()) > 1 else p
        typ = re.sub(r"\s+", "", typ)
        if p.rstrip().endswith("]") and len(p.split()) > 1:   # C-style "int a[]"
            typ += "[]" * p.split()[-1].count("[")
        params.append(typ)
    return m.group(1) + "(" + ",".join(params) + ")"


def line_of(src, off):
    return src.count("\n", 0, off) + 1


def imports(src):
    return set(re.findall(r"^import [^;]+;", src, flags=re.M))


def with_imports(src, extra):
    have = imports(src)
    add = sorted(extra - have)
    if not add:
        return src
    m = re.search(r"^package [^;]+;\n", src, flags=re.M)
    pos = m.end() if m else 0
    return src[:pos] + "\n" + "\n".join(add) + "\n" + src[pos:]


def chosen_tool(rel):
    for line in open(f"{CMP}/selection.tsv"):
        f = line.split("\t")
        if f[0] == rel:
            return f[1]
    return None


def main():
    log = []
    errs = compile_errors()
    print(f"start: {sum(map(len, errs.values()))} errors in {len(errs)} files")
    for tool in TOOLS:
        trial = {}   # rel -> (new_src, [(key, tool)])
        for rel, lines in errs.items():
            if chosen_tool(rel) == tool or not os.path.exists(f"{CMP}/{tool}/{rel}"):
                continue
            src = open(f"{SRC}/{rel}", encoding="utf-8").read()
            other = open(f"{CMP}/{tool}/{rel}", encoding="utf-8").read()
            omap = {k: other[s:e] for k, s, e in members(other)}
            bad = []
            for k, s, e in members(src):
                if any(line_of(src, s) <= l <= line_of(src, e) for l in lines) and k in omap:
                    bad.append((k, s, e))
            if not bad:
                continue
            new = src
            for k, s, e in sorted(bad, key=lambda b: -b[1]):
                new = new[:s] + omap[k] + new[e:]
            trial[rel] = (src, with_imports(new, imports(other)), [b[0] for b in bad])
        if not trial:
            continue
        for rel, (old, new, keys) in trial.items():
            open(f"{SRC}/{rel}", "w", encoding="utf-8").write(new)
        after = compile_errors()
        kept = 0
        for rel, (old, new, keys) in trial.items():
            before_n, after_lines = len(errs.get(rel, [])), after.get(rel, [])
            # keep members that are now clean; revert the file if it got worse overall
            if len(after_lines) >= before_n:
                open(f"{SRC}/{rel}", "w", encoding="utf-8").write(old)
                continue
            spans = {k: (line_of(new, s), line_of(new, e)) for k, s, e in members(new)}
            for k in keys:
                a, b = spans.get(k, (0, -1))
                ok = not any(a <= l <= b for l in after_lines)
                log.append(f"{rel}\t{k}\t{tool}\t{'clean' if ok else 'improved-file'}")
            kept += 1
        errs = compile_errors()
        print(f"after {tool}: {sum(map(len, errs.values()))} errors in {len(errs)} files (kept splices in {kept} files)")
    with open(f"{CMP}/splices.tsv", "a") as f:
        for l in log:
            f.write(l + "\n")


if __name__ == "__main__":
    main()
