# Prompt for Claude Code

Turn debugging on first (see [README.md](README.md#1-turn-on-debugging-on-the-tv)), then paste everything below
the line into Claude Code on a computer in the same network as the TV.

---

I have a TCL 65Q7D Pro (or a close sibling) running Google TV. Set it up like the reference in
https://github.com/magicdude4eva/CleanyourTV-TCL-65Q7D-Pro, using https://github.com/Gathin23/cleanyourtv
for the tools and the launcher.

Before you change anything:
1. Clone both repositories. Check out tag v3.8.0 of cleanyourtv. Read its AGENTS.md and PROMPT.md and
   follow their safety rules: disable, never uninstall; back up first; never disable Android core packages;
   keep the stock launcher until the new one is confirmed as Home; never start factory or test apps.
2. Ask me for the TV's IP address. Connect over ADB and tell me when to accept the prompt on the TV.
3. Check model, Android version and firmware. The reference is G08_4K_GB, Android 14, UTT2.250416.001 AU02.
   If mine differs, show me the differences and ask before going on.
4. Save the package list, disabled list, getprop and settings to a backup folder.
5. Show me the list in files/disabled-list.txt, explain anything that could matter to me, and let me untick
   entries. Ask whether the TV is on Ethernet or Wi-Fi.

Then ask me:
- Which four tiles I want in the dock. The reference has Apple TV (HDMI 1), YouTube, ORF ON (an Austrian
  broadcaster app, so I may want something else) and Xbox (HDMI 2).
- What is plugged into which HDMI port. Input ids differ per device: read them with `dumpsys tv_input` and
  put mine into the launcher config and the theme. Do not copy the reference ids blindly.
- What the remote's TV-icon, YouTube, Netflix and gear buttons should do. Say that the key helper can make a
  held volume key step once per press, and that `volume_pauses_filter` works around it.
- Whether I want the weather on Home. It needs the patched Weather add-on, which sends my city to Open-Meteo; I
  choose the city on the TV. If not, leave out both weather patches and `weather_feed` in the theme.
- Whether I want the menu click sound off.

Apply it (scripts/apply.sh shows the order), disable in small batches with a screenshot between them, and check
every dock tile and remote button. Injected key events do not reach the key helper, so ask me to press the
real buttons.

When we are done, switch off USB debugging and network debugging, confirm with tools/adb-closed.py that port
5555 is closed, restart the TV and check again, and tell me how to revoke the debugging authorisation.
