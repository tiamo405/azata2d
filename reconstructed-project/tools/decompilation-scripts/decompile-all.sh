#!/usr/bin/env bash
# Decompile the normalized jar with CFR, Vineflower and Procyon into analysis/decompiler-comparison/<tool>/
# Runs the tools one after another with a capped heap (no swap on the build machine: parallel JVMs froze it).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$ROOT"
D=tools/decompilers
JAR=analysis/normalized.jar
LIBS="lib/cldcapi11.jar:lib/midpapi20.jar:lib/jsr120-wma-api.jar"
OUT=analysis/decompiler-comparison
HEAP="${DECOMPILE_HEAP:-2g}"
JAVA="nice -n 10 java -Xmx$HEAP -XX:+UseSerialGC"
TOOLS="${*:-cfr vineflower procyon cfr-agg vineflower-vm}"

for t in $TOOLS; do
  rm -rf "$OUT/$t"; mkdir -p "$OUT/$t"
  echo "[$(date +%T)] $t ..."
  case $t in
    cfr) $JAVA -jar $D/cfr-0.152.jar "$JAR" --extraclasspath "$LIBS" --outputdir "$OUT/cfr" \
           --silent true --comments true --override false --sugarenums false --decodestringswitch false \
           > "$OUT/cfr.log" 2>&1 ;;
    vineflower) $JAVA -jar $D/vineflower-1.10.1.jar --thread-count=2 -rsy=1 -rbr=1 -ind="    " -log=WARN \
           --pattern-matching=false --override-annotation=false --decompile-switch-expressions=false \
           --decompile-generics=false --decompile-preview=false --ternary-in-if=false \
           $(echo "$LIBS" | tr ':' '\n' | sed 's/^/-e=/') "$JAR" "$OUT/vineflower" > "$OUT/vineflower.log" 2>&1 ;;
    procyon) $JAVA -jar $D/procyon-decompiler-0.6.0.jar -o "$OUT/procyon" -ref "$LIBS" "$JAR" > "$OUT/procyon.log" 2>&1 ;;
    # variants used only as extra candidates for method-level splicing
    cfr-agg) $JAVA -jar $D/cfr-0.152.jar "$JAR" --extraclasspath "$LIBS" --outputdir "$OUT/cfr-agg" \
           --silent true --comments true --override false --sugarenums false --decodestringswitch false \
           --aexagg true --forcetopsort true --forcetopsortaggress true --forceexceptionprune true --recover true \
           > "$OUT/cfr-agg.log" 2>&1 ;;
    vineflower-vm) $JAVA -jar $D/vineflower-1.10.1.jar --thread-count=2 -rsy=1 -rbr=1 -ind="    " -log=WARN \
           --pattern-matching=false --override-annotation=false --decompile-switch-expressions=false \
           --decompile-generics=false --decompile-preview=false --ternary-in-if=false --verify-merges=true \
           $(echo "$LIBS" | tr ':' '\n' | sed 's/^/-e=/') "$JAR" "$OUT/vineflower-vm" > "$OUT/vineflower-vm.log" 2>&1 ;;
  esac
done
echo "[$(date +%T)] done"
