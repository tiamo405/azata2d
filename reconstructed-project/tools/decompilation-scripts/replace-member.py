#!/usr/bin/env python3
"""Replace the member of src/main/java/vn/lapro/<Class>.java that contains <line> by the same member
from analysis/decompiler-comparison/<tool>/. Prints the member key and its new line range.

usage: replace-member.py <Class> <line> <tool>
"""
import importlib.util
import sys

spec = importlib.util.spec_from_file_location("sp", "tools/decompilation-scripts/splice-methods.py")
sp = importlib.util.module_from_spec(spec)
spec.loader.exec_module(sp)

cls, line, tool = sys.argv[1], int(sys.argv[2]), sys.argv[3]
path = f"src/main/java/vn/lapro/{cls}.java"
src = open(path, encoding="utf-8").read()
other = open(f"{sp.CMP}/{tool}/vn/lapro/{cls}.java", encoding="utf-8").read()
omap = {k: other[s:e] for k, s, e in sp.members(other)}
for k, s, e in sp.members(src):
    if sp.line_of(src, s) <= line <= sp.line_of(src, e):
        new = sp.with_imports(src[:s] + omap[k] + src[e:], sp.imports(other))
        open(path, "w", encoding="utf-8").write(new)
        for k2, s2, e2 in sp.members(new):
            if k2 == k:
                print(f"{cls}.{k} <- {tool}: lines {sp.line_of(new, s2)}-{sp.line_of(new, e2)}")
        break
else:
    sys.exit(f"no member at line {line}")
