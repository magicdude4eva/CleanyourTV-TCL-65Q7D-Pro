#!/usr/bin/env bash
# Apply this setup to a TCL 65Q7D Pro (Google TV 14). Read README.md first.
# Usage: TV_HOST=<tv ip> scripts/apply.sh <path to a cleanyourtv clone at tag v3.8.0>
# Needs: ADB debugging on, JDK 17, Android SDK 34 (JAVA_HOME, ANDROID_HOME), python3.
set -euo pipefail
FILES="$(cd "$(dirname "$0")/../files" && pwd)"
: "${TV_HOST:?set TV_HOST to the IP address of your TV}"
export TV_HOST
cd "${1:?usage: apply.sh <path to cleanyourtv clone>}"
[ -x tools/venv/bin/python ] || { python3 -m venv tools/venv && tools/venv/bin/pip install -q -r tools/requirements.txt; }

# 1. Patch the launcher first, so a mismatch stops the run before anything changes on the TV.
git apply "$FILES/launcher-config.patch" "$FILES/launcher-weather.patch" "$FILES/weather-addon.patch"
cp "$FILES"/{banner_appletv,ic_appletv,banner_xbox,ic_xbox}.xml launcher/app/src/main/res/drawable/

# 2. Debloat: disable only, nothing is uninstalled. The stock launcher is left to step 3.
#    disable.sh keeps the setup wizard enabled if your Wi-Fi network depends on it.
list="$(mktemp)"
grep -vx 'com.google.android.apps.tv.launcherx' "$FILES/disabled-list.txt" > "$list"
tools/disable.sh "$list"
rm -f "$list"

# 3. Build, install, make it Home. This disables the stock launcher once the new one is Home.
(cd launcher && INPUT_KEY_SERVICE=1 ./build-and-install.sh)

# 4. Weather add-on: it fetches the forecast that Home shows. TCL's firmware needs AUTO_START to let Home wake it.
(cd addons/weather && ./gradlew assembleRelease)
tv() { tools/venv/bin/python tools/tv.py "$@"; }
tv --push addons/weather/app/build/outputs/apk/release/app-release.apk /data/local/tmp/addon.apk
tv 'pm install -r /data/local/tmp/addon.apk; rm -f /data/local/tmp/addon.apk; cmd appops set io.github.sumyabazar1.weather AUTO_START allow; appops write-settings'

# 5. Theme (ridgelines wallpapers from CleanYourTV, plus the settings in this repo).
theme="$(mktemp -d)"
cp -r themes/ridgelines/wallpapers themes/ridgelines/CREDITS.md "$theme/"
cp "$FILES/theme-ridgelines-config.json" "$theme/config.json"
tools/theme.sh "$theme"

# 6. Choose your city on the TV, once.
tv 'am start -n io.github.sumyabazar1.weather/.WeatherActivity'
