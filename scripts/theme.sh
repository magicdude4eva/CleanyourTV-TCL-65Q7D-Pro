#!/usr/bin/env bash
# Push one of this repo's themes with this TV's own dock, keys and weather from files/theme-ridgelines-config.json.
# Usage: TV_HOST=<tv ip> scripts/theme.sh <cleanyourtv clone> grand-tour-austria
#        DRY_RUN=<folder> writes the merged theme there and leaves the TV alone.
set -euo pipefail
repo="$(cd "$(dirname "$0")/.." && pwd)"
clone="${1:?usage: theme.sh <path to cleanyourtv clone> <theme>}"
name="${2:?usage: theme.sh <path to cleanyourtv clone> <theme>}"
src="$repo/themes/$name"
[ -f "$src/config.json" ] || { echo "ERROR: no theme $name in $repo/themes" >&2; exit 1; }
[ -n "${DRY_RUN:-}" ] || : "${TV_HOST:?set TV_HOST to the IP address of your TV}"
out="${DRY_RUN:-$(mktemp -d)}"
[ -n "${DRY_RUN:-}" ] || trap 'rm -rf "$out"' EXIT
mkdir -p "$out"
cp -r "$src/wallpapers" "$src/CREDITS.md" "$out/"
rm -f "$out/wallpapers/captions.txt"
python3 - "$src/config.json" "$repo/files/theme-ridgelines-config.json" "$out/config.json" <<'PY'
import json, sys
theme, mine = (json.load(open(p, encoding="utf-8")) for p in sys.argv[1:3])
for key in ("dock_apps", "fill_dock", "columns", "hidden_apps", "app_keys", "volume_pauses_filter",
            "settings_key_keycodes", "weather_feed"):
    if key in mine:
        theme[key] = mine[key]
json.dump(theme, open(sys.argv[3], "w", encoding="utf-8"), indent=2, ensure_ascii=False)
PY
[ -n "${DRY_RUN:-}" ] || "$clone/tools/theme.sh" "$out"
