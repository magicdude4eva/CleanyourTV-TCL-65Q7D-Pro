# CleanYourTV on the TCL 65Q7D Pro

A debloated Google TV with a plain home screen of four tiles, set up with Claude Code and
[CleanYourTV](https://github.com/Gathin23/cleanyourtv) by Gathin.

![Home screen with four tiles: Apple TV, YouTube, ORF ON and Xbox](docs/home.png)

This is a record of one TV, shared as a reference. Use it at your own risk: package names and input ids can
differ between models and firmware versions.

| | |
|---|---|
| TV | TCL 65Q7D Pro (`G08_4K_GB`), Google TV 14 |
| Firmware | `UTT2.250416.001 AU02` |
| CleanYourTV | 3.7, commit `e63c7208` |

## What you get

- Home screen with Apple TV (HDMI 1), YouTube, ORF ON and Xbox (HDMI 2), ridgelines wallpapers in true colour.
- 34 packages disabled, nothing uninstalled: [files/disabled-list.txt](files/disabled-list.txt). TCL's firmware
  updater, the TV and input apps, AirPlay, Cast and the Play Store stay.
- Remote buttons: TV icon opens ORF ON, YouTube opens YouTube, Netflix switches to the Apple TV input, the gear
  opens Settings. The Netflix and gear mappings are not confirmed on a real remote.
- A clock screensaver over the wallpaper without banding
  ([launcher-clockscene.patch](files/launcher-clockscene.patch), sent upstream as
  [cleanyourtv#4934](https://github.com/Gathin23/cleanyourtv/pull/4934)).

## 1. Turn on debugging on the TV

1. **Settings → System → About**, then press OK on **Android TV OS build** seven times. The TV says you are
   now a developer.
2. Go back to **Settings → System → Developer options** and turn on **USB debugging** (and **Network
   debugging** if your TV shows it). On this TV, ADB then listens on port 5555.
3. Note the TV's IP address under **Settings → Network & Internet**.
4. The first time a computer connects, accept **Allow USB debugging?** on the TV.

Menu names move a little between firmware versions.

**Switch it off again when you are done.** Port 5555 is unencrypted. Turn off USB and network debugging,
restart the TV, and under Developer options choose **Revoke USB debugging authorisations**.

## 2. Let Claude do it

Install [Claude Code](https://claude.com/claude-code) and paste the prompt from [PROMPT.md](PROMPT.md). It asks
about your inputs, apps and buttons before it changes anything.

## 3. Or run the scripts

You need git, python3, JDK 17 and the Android SDK (platform 34, build-tools 34.0.0). These scripts collect the
steps that were run one by one on this TV; they have not been run end to end as scripts.

```bash
git clone https://github.com/Gathin23/cleanyourtv
git -C cleanyourtv checkout e63c7208
git clone https://github.com/magicdude4eva/CleanyourTV-TCL-65Q7D-Pro tcl
TV_HOST=<tv ip> tcl/scripts/apply.sh cleanyourtv
```

Undo it with:

```bash
TV_HOST=<tv ip> tcl/scripts/restore.sh cleanyourtv
```

Before you run them, change what is personal to this setup:

| What | Where |
|---|---|
| Dock apps, tile names and artwork | `dock_apps` in the theme config; `app_labels`, `app_banners` in the launcher patch |
| HDMI inputs (`HDMI100004`, `HDMI200008`) | `launch_actions` in the launcher patch and `app_keys` in the theme config. Read yours with `dumpsys tv_input` |
| Remote buttons | `app_keys`, `settings_key_keycodes` in the theme config |

The Xbox tile uses the Settings app's slot, so Settings is reached with the gear icon at the top of Home.

## Notes from this TV

- TCL's updater can switch disabled TCL apps back on. Compare `pm list packages -d` with the list now and then.
- A firmware update may bring the Google TV launcher back. Run the setup again.
- With the key helper on, a held volume key stepped only once. `volume_pauses_filter` fixed that; the mapped
  buttons then pause for about four seconds after a volume change.
- The Ethernet link ran at 100 Mbit/s on a gigabit switch. Whether that is the port or the cable is untested.
- More on this model: [CleanYourTV's notes](https://github.com/Gathin23/cleanyourtv/blob/main/examples/tcl-55q7d-pro-google-tv/README.md).

## Credits and licence

MIT, see [LICENSE](LICENSE). The launcher, tools and wallpapers are CleanYourTV's (wallpaper credits are in
its `themes/ridgelines/CREDITS.md`). The Apple TV and Xbox icons come from
[Simple Icons](https://simpleicons.org); the names and logos are trademarks of Apple and Microsoft. This
project is not affiliated with TCL, Google, Apple or Microsoft.
