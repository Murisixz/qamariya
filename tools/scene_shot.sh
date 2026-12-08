#!/bin/bash
# SPDX-License-Identifier: MIT
# Render a QScene to a PNG with headless Chromium (for authors and CI).
#   tools/scene_shot.sh <scene.json relative to repo root> <out.png> [ms=2500] [WxH=420x860] [t=seconds] [ui=1|0]
# Needs: chromium (or google-chrome) and python3. Run from anywhere.
set -e
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
SCENE="$1"; OUT="$2"; MS="${3:-2500}"; SIZE="${4:-420x860}"
PORT=$(( 20000 + RANDOM % 20000 ))
( cd "$ROOT" && exec python3 -m http.server "$PORT" --bind 127.0.0.1 >/dev/null 2>&1 ) &
SRV=$!
trap 'kill $SRV 2>/dev/null' EXIT
sleep 0.6
BASE="$(dirname "$SCENE")/"
case "$SCENE" in */scenes/*) BASE="${SCENE%%scenes/*}";; esac
T="${5:-}"; UI="${6:-1}"
URL="http://127.0.0.1:$PORT/scene-runtime/dist/index.html?src=/$SCENE&base=/$BASE&shot=1&ui=$UI${T:+&t=$T}"
BROWSER=$(command -v chromium || command -v google-chrome || command -v chromium-browser)
"$BROWSER" --headless=new --disable-gpu-sandbox --use-angle=swiftshader --enable-unsafe-swiftshader \
  --hide-scrollbars --window-size="${SIZE/x/,}" --virtual-time-budget="$MS" \
  --enable-logging=stderr --v=0 --screenshot="$OUT" "$URL" 2>"$OUT.log" >/dev/null || true
grep -E "CONSOLE|Uncaught" "$OUT.log" | sed "s/^.*CONSOLE/CONSOLE/" | head -20 || true
echo "$OUT"
