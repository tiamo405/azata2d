#!/usr/bin/env bash
# Smoke run: start a MIDlet JAR in MicroEmulator on a virtual display, WITHOUT network (user+net namespace),
# take a screenshot after N seconds, then stop. usage: run-emulator.sh <jar> <out-prefix> [seconds]
set -uo pipefail
JAR="$(realpath "$1")"; OUT="$2"; SECS="${3:-25}"
EMUHOME="$(mktemp -d)"  # throwaway emulator home: RMS data of the real user is never touched
EMU="${MICROEMULATOR_JAR:-/home/namtp/Desktop/code/Teamobi2026/Microemulator.jar}"
exec unshare -rn bash -c '
  Xvfb :97 -screen 0 480x800x24 -nolisten tcp >/dev/null 2>&1 & XV=$!
  sleep 1
  DISPLAY=:97 timeout '"$SECS"' nice -n 10 java -Xmx256m -Duser.home="'"$EMUHOME"'" -cp "'"$EMU"':'"$JAR"'" org.microemu.app.Main vn.lapro.GameMidlet > "'"$OUT"'.log" 2>&1 &
  JP=$!
  sleep $(( '"$SECS"' - 5 ))
  DISPLAY=:97 import -window root "'"$OUT"'.png" 2>/dev/null || true
  wait $JP; kill $XV 2>/dev/null; true'
