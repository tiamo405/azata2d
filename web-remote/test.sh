#!/usr/bin/env bash
# Self-check on a throwaway emulator: virtual display, temporary home, no network. Needs unshare, Xvfb, curl.
set -euo pipefail
export LC_ALL=C  # curl reads 1.5 by locale
cd "$(dirname "$0")"
./web-remote.sh build
export T; T="$PWD/$(mktemp -d -p build)"; trap 'rm -rf "$T"' EXIT
echo test-password-123 > "$T/pass"
echo "boss other pass 1" > "$T/login"
unshare -rnm --kill-child --fork --pid --mount-proc bash -euo pipefail -c '
  mount -t tmpfs tmpfs /tmp  # no stale X locks
  ip link set lo up
  Xvfb :96 -screen 0 480x800x24 -nolisten tcp >/dev/null 2>&1 &
  sleep 1
  DISPLAY=:96 java -Xmx256m -Duser.home="$T" -javaagent:build/web-remote.jar=8790,"$T/pass" \
    -jar ../Microemulator.jar "file://$(realpath ../reconstructed-project/build/AvatarLAPRO.jar)" > "$T/log" 2>&1 &
  U=http://127.0.0.1:8790
  code() { curl -s -o "$T/out" -D "$T/head" -w "%{http_code}" "$@"; }
  expect() { [ "$1" = "$2" ] && echo "ok   $3" || { echo "FAIL $3: got $2, want $1"; tail -20 "$T/log"; exit 1; }; }
  for i in $(seq 40); do curl -s -o /dev/null $U/ && break; sleep 0.5; done
  A="-u x:test-password-123"
  expect 401 "$(code $U/)" "page without password"
  expect 308 "$(code $A -H "X-Forwarded-Proto: http" $U/)" "plain http through a tunnel goes to https"
  expect 401 "$(code -u x:wrong $U/frame)" "frame with wrong password"
  expect 401 "$(code -X POST -H "X-Web-Remote: 1" -d "down 1 1" $U/input)" "input without password"
  expect 200 "$(code $A $U/)" "page"
  for i in $(seq 8); do [ "$(code $A $U/frame?)" = 200 ] && break; done
  expect 200 "$(code $A $U/frame?)" "frame"
  expect "PNG" "$(head -c 4 "$T/out" | tail -c 3)" "frame is a PNG"
  cp "$T/out" build/shot.png
  expect 403 "$(code $A -X POST -d "down 1 1" $U/input)" "input without the anti-CSRF header"
  expect 204 "$(code $A -H "X-Web-Remote: 1" -d "$(printf "down 120 200\nup 120 200\nkeydown F1\nkeyup F1\ntext ab1")" $U/input)" "mouse, key and text events"
  ! grep -A3 "Exception.*" "$T/log" | grep WebRemote.java || { echo "FAIL agent exception"; exit 1; }
  echo "ok   no agent exception"
  expect 400 "$(code $A -H "X-Web-Remote: 1" -d "bogus 1" $U/input)" "unknown event"

  expect 1 "$(timeout 20 java -Djava.awt.headless=true -Duser.home="$T" -javaagent:build/web-remote.jar=8791,"$T/pass" \
    -jar ../Microemulator.jar "file://x.jar" > "$T/log" 2>&1; echo $?)" "an emulator that fails to start exits instead of staying as a black tab"

  hub() { java -Xmx128m -cp build/web-remote.jar:../Microemulator.jar Hub 8780 "$PWD/build/web-remote.jar" \
    "$(realpath ../Microemulator.jar)" "$(realpath ../reconstructed-project/build/AvatarLAPRO.jar)" "$T/pass" "$T/login" "$T/tabs" "$@" > "$T/log" 2>&1; }
  hub 8790 &
  H=http://127.0.0.1:8780
  for i in $(seq 40); do curl -s -o /dev/null $H/ && break; sleep 0.5; done
  login() { code -c "$T/jar" -H "X-Web-Remote: 1" "$@" $H/login; }
  expect 303 "$(code $H/)" "hub sends visitors to the login page"
  expect 200 "$(code $H/login)" "login page"
  expect 401 "$(code $H/tabs)" "tabs without login"
  expect 401 "$(code "$H/stream?port-8790")" "game screen without login"
  expect 401 "$(code -b session=x $H/tabs)" "made-up session"
  expect 401 "$(code $A $H/tabs)" "emulator password does not open the hub"
  expect 403 "$(code -d "$(printf "boss\nother pass 1")" $H/login)" "login without the anti-CSRF header"
  for i in 1 2 3 4 5; do login -H "CF-Connecting-IP: 2001:db8:1:2:$i::1" -d "$(printf "boss\nbad")" > /dev/null; done
  expect 429 "$(login -H "CF-Connecting-IP: 2001:db8:1:2:9::9" -d "$(printf "boss\nother pass 1")")" "locked after 5 wrong passwords, whole IPv6 network"
  expect 401 "$(login -H "CF-Connecting-IP: 192.0.2.7" -d "$(printf "boss\nbad")")" "other visitors are not locked"
  expect 401 "$(login -d boss)" "login without a password"
  expect 204 "$(login -H "X-Forwarded-Proto: https" -d "$(printf "boss\nother pass 1")")" "login"
  expect 1 "$(grep -ci "^set-cookie:.*HttpOnly.*SameSite=Lax.*Secure" "$T/head")" "cookie is HttpOnly, SameSite and Secure"
  login -d "$(printf "boss\nother pass 1")" > /dev/null
  A="-b $T/jar"
  tabs() { curl -s $A $H/tabs | tr "\n" ","; }
  # names of the tabs whose picture arrives within 1.5 seconds
  seen() { curl -sN --max-time 1.5 $A "$H/stream?$1" | python3 -I -c "
import sys, struct
d = sys.stdin.buffer.read(); names = set()
while len(d) > 9:
    n = d[0]; size = struct.unpack(\">I\", d[5 + n:9 + n])[0]
    if d[9 + n:13 + n] == b\"\\x89PNG\": names.add(d[1:1 + n].decode())
    d = d[9 + n + size:]
print(*sorted(names), sep=\",\")"; }
  post() { code $A -H "X-Web-Remote: 1" -d "$1" $H/tabs; }
  expect 403 "$(code $A -d "open a" $H/tabs)" "hub without the anti-CSRF header"
  expect 400 "$(post "open ../x")" "tab name that leaves the folder"
  expect "attached port-8790," "$(tabs)" "hub lists the attached emulator"
  expect port-8790 "$(seen port-8790)" "screen of the attached emulator through the hub"
  expect "" "$(seen nope)" "unknown tab gives an empty stream"
  expect 400 "$(post "close port-8790")" "attached emulator cannot be closed"
  expect 204204 "$(post "open a")$(post "open b")" "open two tabs"
  expect "attached port-8790,running a,running b," "$(tabs | tr , "\n" | sort | tr "\n" , | sed "s/^,//")" "both tabs run"
  for i in $(seq 10); do [ "$(seen a,b,port-8790)" = a,b,port-8790 ] && break; done
  expect a,b,port-8790 "$(seen a,b,port-8790)" "three screens in one stream"
  for n in a b; do
    expect 204 "$(code $A -H "X-Web-Remote: 1" -d "text x" $H/t/$n/input)" "input to tab $n"
    [ -d "$T/tabs/$n/.microemulator" ] && echo "ok   tab $n has its own saved data"
  done
  expect 403 "$(code $A -d "text x" $H/t/a/input)" "tab input without the anti-CSRF header"

  pkill -9 -f "^java .*Hub 8780"; sleep 0.5; hub &
  for i in $(seq 40); do curl -s -o /dev/null $H/ && break; sleep 0.3; done
  expect 401 "$(code $A $H/tabs)" "restarted hub asks to log in again"
  login -d "$(printf "boss\nother pass 1")" > /dev/null
  expect "running a,running b," "$(tabs)" "restarted hub finds the running games"
  expect a,b "$(seen a,b)" "their screens still work"

  # unshare makes every process here ignore SIGTERM, so this also covers emulators that must be killed
  expect 204204 "$(post "close a")$(post "close b")" "close both tabs"
  for i in $(seq 50); do [ "$(tabs)" = "stopped a,stopped b," ] && break; sleep 0.2; done
  expect "stopped a,stopped b," "$(tabs)" "closed tabs stay in the list"
  expect 404 "$(code $A -H "X-Web-Remote: 1" -d "text x" $H/t/a/input)" "input to a closed tab"
  sleep 1
  expect 1 "$(pgrep -cx Xvfb)" "their virtual screens are gone, only the one of this test is left"
  cp "$T/jar" "$T/old"
  expect 204 "$(code $A -H "X-Web-Remote: 1" -d "" $H/logout)" "logout"
  expect 401 "$(code -b "$T/old" $H/tabs)" "old session is dead after logout"
' || { echo "test failed"; exit 1; }
