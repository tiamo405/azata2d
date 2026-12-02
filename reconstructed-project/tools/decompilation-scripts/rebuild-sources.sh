#!/usr/bin/env bash
# Regenerate src/main/java from the original JAR, end to end:
#   extract -> normalize (ASM, incl. flow-flag folding) -> 5 decompiler runs -> per-class selection -> method splicing -> manual patch.
# Every heavy step runs sequentially with a capped heap (the build machine has no swap). Takes ~6-8 minutes.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$ROOT"
rm -rf src/main/java
rm -rf analysis/extracted && mkdir -p analysis/extracted && (cd analysis/extracted && unzip -q ../original-jar/Avatar_LAPRO.jar)
tools/decompilation-scripts/normalize.sh
tools/decompilation-scripts/decompile-all.sh
for t in cfr vineflower procyon cfr-agg vineflower-vm; do
  echo -n "$t: "; tools/decompilation-scripts/compile-check.sh analysis/decompiler-comparison/$t analysis/decompiler-comparison/$t.ecj.txt
done
python3 -I tools/decompilation-scripts/select-best.py
rm -f analysis/decompiler-comparison/splices.tsv
python3 -I tools/decompilation-scripts/splice-methods.py
rm -rf analysis/auto-src && cp -r src/main/java analysis/auto-src
# manual fixes (each one documented in docs/decompilation-report.md)
patch -s -p1 --no-backup-if-mismatch -d src/main/java < tools/manual-fixes/manual-fixes.patch
./build.sh check
