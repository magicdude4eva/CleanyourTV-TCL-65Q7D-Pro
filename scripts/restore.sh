#!/usr/bin/env bash
# Undo apply.sh: theme reset, the Weather add-on removed, every disabled package enabled again, stock Google TV home back.
# Usage: TV_HOST=<tv ip> scripts/restore.sh <path to cleanyourtv clone>
set -euo pipefail
FILES="$(cd "$(dirname "$0")/../files" && pwd)"
: "${TV_HOST:?set TV_HOST to the IP address of your TV}"
export TV_HOST
cd "${1:?usage: restore.sh <path to cleanyourtv clone>}"
tools/theme.sh --reset || true
tools/venv/bin/python tools/tv.py 'pm uninstall io.github.sumyabazar1.weather' || true
tools/restore.sh "$FILES/disabled-list.txt"
tools/venv/bin/python tools/tv.py 'cmd package set-home-activity --user 0 com.google.android.apps.tv.launcherx/com.google.android.apps.tv.launcherx.home.HomeActivity'
tools/venv/bin/python tools/tv.py 'cmd package resolve-activity --brief -a android.intent.action.MAIN -c android.intent.category.HOME | tail -1'
