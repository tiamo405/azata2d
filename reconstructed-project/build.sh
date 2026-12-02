#!/usr/bin/env bash
# Build the reconstructed MIDlet: compile with ECJ for CLDC 1.1 (preverified StackMaps), package the JAR.
#   ./build.sh            -> build/AvatarLAPRO.jar
#   ./build.sh check      -> only compile-check (Java 1.4 source level, no output)
# Heavy JVM steps run with a capped heap: the build machine has no swap.
set -euo pipefail
cd "$(dirname "$0")"
BOOT="lib/cldcapi11.jar:lib/midpapi20.jar:lib/jsr120-wma-api.jar"
ECJ="nice -n 10 java -Xmx1g -XX:+UseSerialGC -jar tools/lib/ecj.jar"

if [ "${1:-}" = "check" ]; then
  exec tools/decompilation-scripts/compile-check.sh src/main/java build/ecj-check.txt
fi

rm -rf build/classes build/jar && mkdir -p build/classes build/jar
# -source 1.3 -target cldc1.1: Java 1.1-style class files (45.3) with CLDC StackMap attributes
$ECJ -source 1.3 -target cldc1.1 -bootclasspath "$BOOT" -nowarn -encoding UTF-8 -d build/classes src/main/java
cp -r build/classes/. build/jar/
cp -r src/main/resources/. build/jar/
rm -f build/jar/META-INF/MANIFEST.MF   # jar cfm writes the manifest
rm -f build/AvatarLAPRO.jar
jar cfm build/AvatarLAPRO.jar src/main/resources/META-INF/MANIFEST.MF -C build/jar .
echo "built build/AvatarLAPRO.jar: $(unzip -l build/AvatarLAPRO.jar | tail -1)"
