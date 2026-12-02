#!/usr/bin/env bash
# Compile a source tree with ECJ as Java 1.4 against CLDC 1.1 / MIDP 2.0 / WMA; print per-file error counts.
# usage: compile-check.sh <srcDir> <reportFile>
set -uo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
SRC="$1"; REP="$2"
mkdir -p "$(dirname "$REP")"
BOOT="$ROOT/lib/cldcapi11.jar:$ROOT/lib/midpapi20.jar:$ROOT/lib/jsr120-wma-api.jar"
nice -n 10 java -Xmx1g -XX:+UseSerialGC -jar "$ROOT/tools/lib/ecj.jar" -source 1.4 -target 1.4 -bootclasspath "$BOOT" -nowarn -proceedOnError \
  -d none -encoding UTF-8 "$SRC" > "$REP" 2>&1
grep -oE '^[0-9]+\. ERROR in [^ ]+' "$REP" | awk '{print $4}' | sort | uniq -c | sort -rn > "$REP.per-file"
echo "$(grep -cE '^[0-9]+\. ERROR' "$REP") errors in $(wc -l < "$REP.per-file") files"
