# CleanYourTV on the TCL 65Q7D Pro

A debloated Google TV with a plain home screen of four tiles, set up with Claude Code and
[CleanYourTV](https://github.com/Gathin23/cleanyourtv) by Gathin.

![Home screen with the weather at the top right and four tiles: Apple TV, YouTube, ORF ON and Xbox](docs/home.png)

This is a record of one TV, shared as a reference. Use it at your own risk: package names and input ids can
differ between models and firmware versions.

| | |
|---|---|
| TV | TCL 65Q7D Pro (`G08_4K_GB`), Google TV 14 |
| Firmware | `UTT2.250416.001 AU02` |
| CleanYourTV | 3.8, tag `v3.8.0` |

## What you get

- Home screen with Apple TV (HDMI 1), YouTube, ORF ON and Xbox (HDMI 2), ridgelines wallpapers in true colour.
- The weather on Home: now and the next two days, with icons and temperatures ([how it works](#the-weather-on-home)).
- 34 packages disabled, nothing uninstalled: [files/disabled-list.txt](files/disabled-list.txt). TCL's firmware
  updater, the TV and input apps, AirPlay, Cast and the Play Store stay.
- Remote buttons: TV icon opens ORF ON, YouTube opens YouTube, Netflix switches to the Apple TV input, the gear
  opens Settings from any app. All four work on the real remote.
- A clock screensaver over the wallpaper without banding, part of CleanYourTV since 3.8
  ([cleanyourtv#4934](https://github.com/Gathin23/cleanyourtv/pull/4934)).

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
git -C cleanyourtv checkout v3.8.0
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
| Weather | The city, chosen on the TV when `apply.sh` ends. Without the weather: leave out the two weather patches and step 4 in `apply.sh`, and `weather_feed` in the theme config |
| Remote buttons | `app_keys`, `settings_key_keycodes` in the theme config |

The Xbox tile uses the Settings app's slot, so Settings is reached with the gear icon at the top of Home.

## The weather on Home

CleanYourTV 3.8 can't show the weather on Home, so this setup adds two patches for `v3.8.0`:

- [launcher-weather.patch](files/launcher-weather.patch) adds a `weather_feed` key to the launcher. Home shows now and
  the next two days under the top-right buttons, in place of the wallpaper's name. The launcher stays offline and only
  reads what the add-on gives it.
- [weather-addon.patch](files/weather-addon.patch) lets CleanYourTV's Weather add-on share its forecast. It asks
  [Open-Meteo](https://open-meteo.com/) at most every 30 minutes while Home is on screen, and Open-Meteo sees the
  city's coordinates and your IP address. Other apps on the TV can read the forecast, but not the city.

The theme hides the add-on's tile. To change the city later, turn on debugging and run
`TV_HOST=<tv ip> tools/venv/bin/python tools/tv.py 'am start -n io.github.sumyabazar1.weather/.WeatherActivity'` in the
CleanYourTV clone.

## Themes and screensavers

Made for this TV, to share. All of it is drawn from code: no photos, no artwork by others.

| Theme | |
|---|---|
| [Grand Tour Austria](themes/grand-tour-austria) | Travel posters of the nine provinces with their landmarks, the Semmering viaduct and the Großglockner, each in the morning, evening and at night |

![Grand Tour Austria](docs/grand-tour-austria.jpg)

```bash
TV_HOST=<tv ip> scripts/theme.sh <cleanyourtv clone> grand-tour-austria
```

The script adds the dock, keys and weather of [files/theme-ridgelines-config.json](files/theme-ridgelines-config.json).
For another TV, push the theme's folder with CleanYourTV's own `tools/theme.sh`.

| | |
|---|---|
| ![Night Train](addons/night-train/preview.gif) | ![Orrery](addons/orrery/preview.gif) |
| **[Night Train](addons/night-train)**: the view from a sleeping car going round Austria. On the hour it stands at one of 26 places, landmarks in the window; mind the bats in the Koralm tunnel | **[Orrery](addons/orrery)**: the planets where they are today, then the sky above you tonight |
| ![Marble Clock](addons/marble-clock/preview.gif) | ![Cuckoo Clock](addons/cuckoo-clock/preview.gif) |
| **[Marble Clock](addons/marble-clock)**: a rolling-ball clock, one marble a minute | **[Cuckoo Clock](addons/cuckoo-clock)**: a chalet clock that calls the hours |

```bash
TV_HOST=<tv ip> scripts/addon.sh <cleanyourtv clone> night-train
```

The moving pictures are drawn on a computer by the screensavers' own code, some of them faster than real time; each
screensaver's page has a photo from this TV. [tools/preview](tools/preview) draws them while you work on one.

## Notes from this TV

- TCL's updater can switch disabled TCL apps back on. Compare `pm list packages -d` with the list now and then.
- A firmware update may bring the Google TV launcher back. Run the setup again.
- With the key helper on, a held volume key stepped only once. `volume_pauses_filter` fixed that; the mapped
  buttons then pause for about four seconds after a volume change.
- The Ethernet link ran at 100 Mbit/s on a gigabit switch. Whether that is the port or the cable is untested.
- More on this model: [CleanYourTV's notes](https://github.com/Gathin23/cleanyourtv/blob/main/examples/tcl-55q7d-pro-google-tv/README.md).

## Credits and licence

MIT, see [LICENSE](LICENSE). The Weather add-on is by [Sumyabazar1](https://github.com/Sumyabazar1); sharing its
forecast with Home builds on the weather-feed fork by [lukumaki](https://github.com/lukumaki/cleanyourtv/tree/weather-feed). The launcher, tools and wallpapers are CleanYourTV's (wallpaper credits are in
its `themes/ridgelines/CREDITS.md`). The Apple TV and Xbox icons come from
[Simple Icons](https://simpleicons.org); the names and logos are trademarks of Apple and Microsoft. This
project is not affiliated with TCL, Google, Apple or Microsoft.
