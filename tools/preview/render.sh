#!/usr/bin/env bash
# Draw one or more frames of an add-on's scene on this computer. Needs a JDK (17 or newer).
# Usage: tools/preview/render.sh <add-on> <local time> <seconds since start> <out.png> [<time> <seconds> <out.png> ...]
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
name="${1:?usage: render.sh <add-on> <time> <seconds> <out.png>}"; shift
pkg="${name//-/}"
src="$here/../../addons/$name/app/src/main"
out="${TMPDIR:-/tmp}/addon-preview-$USER/$name"
mkdir -p "$out"
stubs=; [ -d "$here/stubs/$name" ] && stubs="$here/stubs/$name"
grep -rlE 'class (Scene|[A-Za-z]+Scene|Sky|Stars|Kepler)\b' "$src/java" | grep -v SceneView > "$out/files"
javac -nowarn -d "$out" $(find "$here/shim" "$here/src" $stubs -name '*.java') @"$out/files"
java -Djava.awt.headless=true -Duser.language="${LANGUAGE_CODE:-de}" -cp "$out" Render "$src/assets" "io.github.magicdude4eva.$pkg" "$@"
