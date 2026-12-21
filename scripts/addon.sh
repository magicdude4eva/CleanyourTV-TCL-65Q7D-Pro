#!/usr/bin/env bash
# Build and install a screensaver add-on, and make it the TV's screensaver.
# Usage: TV_HOST=<tv ip> scripts/addon.sh <cleanyourtv clone> night-train|orrery|marble-clock|cuckoo-clock
# Needs: ADB debugging on, JDK 17, Android SDK 34 (JAVA_HOME, ANDROID_HOME). KEEP_SCREENSAVER=1 only installs it.
set -euo pipefail
repo="$(cd "$(dirname "$0")/.." && pwd)"
clone="${1:?usage: addon.sh <path to cleanyourtv clone> <add-on>}"
name="${2:?usage: addon.sh <path to cleanyourtv clone> <add-on>}"
: "${TV_HOST:?set TV_HOST to the IP address of your TV}"
export TV_HOST
[ -f "$repo/addons/$name/settings.gradle" ] || { echo "ERROR: no add-on $name in $repo/addons" >&2; exit 1; }
pkg="io.github.magicdude4eva.${name//-/}"
tv() { "$clone/tools/venv/bin/python" "$clone/tools/tv.py" "$@"; }
(cd "$repo/addons/$name" && ./gradlew --console=plain -q assembleRelease)
tv --push "$repo/addons/$name/app/build/outputs/apk/release/app-release.apk" /data/local/tmp/$pkg.apk
tv "pm install -r /data/local/tmp/$pkg.apk; rm -f /data/local/tmp/$pkg.apk"
if [ -z "${KEEP_SCREENSAVER:-}" ]; then
  echo "Screensaver until now (to go back): $(tv 'settings get secure screensaver_components')"
  tv "settings put secure screensaver_components $pkg/.SaverDream; settings put secure screensaver_enabled 1"
fi
