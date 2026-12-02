#!/usr/bin/env bash
# Build the ASM deobfuscation tool and produce analysis/normalized.jar from analysis/extracted (original jar contents).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
cd "$ROOT"
rm -rf tools/deobf/build && mkdir -p tools/deobf/build
javac -nowarn -d tools/deobf/build -cp 'tools/lib/*' tools/deobf/src/*.java
rm -rf analysis/normalized analysis/normalize-report analysis/normalized.jar
nice -n 10 java -Xmx1g -Xss64m -XX:+UseSerialGC -cp "tools/deobf/build:tools/lib/*" Deobf analysis/extracted analysis/normalized/classes analysis/normalize-report \
  lib/cldcapi11.jar lib/midpapi20.jar lib/jsr120-wma-api.jar
(cd analysis/normalized/classes && jar cfm ../../normalized.jar ../../extracted/META-INF/MANIFEST.MF .)
(cd analysis/extracted && find . -type f ! -name '*.class' ! -path './META-INF/*' | sed 's|^\./||' | xargs jar uf ../normalized.jar)
echo "normalized.jar: $(unzip -l analysis/normalized.jar | tail -1)"
