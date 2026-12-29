#!/usr/bin/env bash
# View and control MicroEmulator games from a browser.
#   web-remote.sh hub [port] [attached-port...]  -> one page with many tabs, each tab its own emulator and account
#   web-remote.sh start [port] [game.jar]        -> start one emulator with the web server inside
#   web-remote.sh attach <pid> [port]            -> add the web server to an emulator that is already running
#   web-remote.sh build                          -> only build build/web-remote.jar
set -euo pipefail
HERE="$(cd "$(dirname "$0")" && pwd)"
EMU="$(dirname "$HERE")/Microemulator.jar"
GAME="$(dirname "$HERE")/reconstructed-project/build/AvatarLAPRO.jar"
JAR="$HERE/build/web-remote.jar"
PASS="$HERE/password.txt"  # between hub and emulators, and for start/attach
LOGIN="$HERE/login.txt"    # "user password" for the hub page

build() (
  cd "$HERE"
  [ -z "$(find ./*.java ./*.html ./*.js ./*.css -newer "$JAR" 2>&1)" ] && return
  mkdir -p build/classes
  javac -J-Xmx512m -encoding UTF-8 -cp "$EMU" -d build/classes ./*.java
  printf 'Premain-Class: WebRemote\nAgent-Class: WebRemote\n' > build/manifest
  # replace by rename: a running game still has the old JAR open
  jar cfm "$JAR.new" build/manifest -C build/classes . index.html hub.html login.html game.js style.css && mv "$JAR.new" "$JAR"
)
random() { head -c 18 /dev/urandom | base64 | tr '+/' '-_'; }
password() {
  [ -s "$PASS" ] || (umask 077; random > "$PASS")
  echo "password: see $PASS (any user name)"
}

# without these the emulator dies at once and its tab stays empty
check() {
  local lib missing
  [ -f "$GAME" ] || { echo "missing $GAME: run reconstructed-project/build.sh first"; exit 1; }
  lib="$(java -XshowSettings:properties -version 2>&1 | sed -n 's/^ *java\.home = //p')/lib/libawt_xawt.so"
  [ -f "$lib" ] || { echo "this Java cannot open windows (headless build, no $lib). Ubuntu/Debian: sudo apt install openjdk-17-jdk"; exit 1; }
  missing="$(ldd "$lib" | grep 'not found' | grep -v libjvm || true)"  # libjvm is already loaded by java
  [ -z "$missing" ] || { echo "Java needs these system libraries to open windows:"; echo "$missing"; exit 1; }
}

case "${1:-}" in
  build) build ;;
  hub)
    check
    command -v Xvfb > /dev/null || { echo "missing Xvfb. Ubuntu/Debian: sudo apt install xvfb"; exit 1; }
    build; password > /dev/null
    umask 077  # the tab folders hold saved game logins
    [ -s "$LOGIN" ] || echo "admin $(random)" > "$LOGIN"
    echo "login: see $LOGIN"
    exec java -Xmx128m -cp "$JAR:$EMU" Hub "${2:-8780}" "$JAR" "$EMU" "$GAME" "$PASS" "$LOGIN" "$HERE/tabs" "${@:3}" ;;
  start)
    GAME="$(realpath "${3:-$GAME}")"
    check; build; password
    exec java -Dfile.encoding=UTF-8 -javaagent:"$JAR=${2:-8790},$PASS" -jar "$EMU" "file://$GAME" ;;
  attach)
    if [ -z "${2:-}" ]; then
      echo "usage: web-remote.sh attach <pid> [port]. Running emulators (pid first):"
      pgrep -af 'java .*Microemulator\.jar' || echo "  none"
      exit 1
    fi
    build; password
    # jcmd exits 0 even when the agent refuses to start
    jcmd "$2" JVMTI.agent_load "$JAR" "\"${3:-8790},$PASS\"" | grep -qx 'return code: 0' \
      || { echo "attach failed: is port ${3:-8790} in use, or the agent already attached? See the emulator's log"; exit 1; }
    echo "http://127.0.0.1:${3:-8790}" ;;
  *) sed -n '2,6p' "$HERE/web-remote.sh"; exit 1 ;;
esac
