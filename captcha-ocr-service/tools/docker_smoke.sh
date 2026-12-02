#!/usr/bin/env bash
# Docker smoke test: build + start with compose, wait for the healthcheck, call the API from the host,
# restart the service, make the server process exit to exercise the restart policy, then tear down.
#   tools/docker_smoke.sh            (or OCR_HOST_PORT=<port> tools/docker_smoke.sh)
set -euo pipefail
cd "$(dirname "$0")/.."
PORT="${OCR_HOST_PORT:-8800}"
export OCR_HOST_PORT="$PORT"
URL="http://127.0.0.1:$PORT"
TMP="$(mktemp -d)"
trap 'docker compose down >/dev/null 2>&1 || true; rm -rf "$TMP"' EXIT

pass() { echo "PASS  $*"; }
fail() { echo "FAIL  $*"; docker compose logs --tail 30; exit 1; }

health_status() { docker inspect -f '{{.State.Health.Status}}' "$(docker compose ps -q ocr)" 2>/dev/null || echo none; }
wait_healthy() {
  for _ in $(seq 60); do [ "$(health_status)" = healthy ] && return 0; sleep 1; done
  return 1
}

docker compose up -d --build >/dev/null 2>&1 || fail "docker compose up -d --build"
pass "docker compose up -d --build"
wait_healthy && pass "container healthcheck = healthy" || fail "container never became healthy ($(health_status))"

[ "$(curl -s -o /dev/null -w '%{http_code}' "$URL/health")" = 200 ] && pass "GET /health from host -> 200" || fail "/health"
[ "$(curl -s -o /dev/null -w '%{http_code}' "$URL/docs")" = 200 ] && pass "GET /docs from host -> 200" || fail "/docs"
curl -s "$URL/api/v1/info" | grep -q '"engine":"tesseract"' && pass "GET /api/v1/info reports tesseract" || fail "/api/v1/info"

docker compose exec -T ocr python -m tools.synthetic --out /tmp/smoke --count 1 --seed 3 >/dev/null
docker compose exec -T ocr cat /tmp/smoke/00000.png > "$TMP/sample.png"   # docker cp cannot read tmpfs
body="$(curl -s -F "file=@$TMP/sample.png" "$URL/api/v1/ocr")"
echo "$body" | grep -q '"success":true' && pass "POST /api/v1/ocr -> $body" || fail "OCR: $body"
code="$(curl -s -o /dev/null -w '%{http_code}' -F "file=@docker-compose.yml" "$URL/api/v1/ocr")"
[ "$code" = 415 ] && pass "non-image upload -> 415" || fail "non-image upload -> $code"

docker compose restart ocr >/dev/null 2>&1
wait_healthy && pass "docker compose restart -> healthy again" || fail "not healthy after restart"

before="$(docker inspect -f '{{.RestartCount}}' "$(docker compose ps -q ocr)")"
# PID 1 ignores SIGKILL from inside its namespace; SIGTERM makes uvicorn exit, as a crash would.
docker compose exec -T ocr python -c "import os, signal; os.kill(1, signal.SIGTERM)" >/dev/null 2>&1 || true
sleep 5
after="$(docker inspect -f '{{.RestartCount}}' "$(docker compose ps -q ocr)")"
[ "$after" -gt "$before" ] && pass "exited process restarted by policy (RestartCount $before -> $after)" || fail "no automatic restart"
wait_healthy && pass "healthy after automatic restart" || fail "not healthy after automatic restart"
echo "ALL PASSED"
