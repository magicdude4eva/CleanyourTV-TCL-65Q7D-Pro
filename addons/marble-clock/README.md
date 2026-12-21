# Marble Clock

A rolling-ball clock that lets one marble go every minute.

![Marble Clock, moving](preview.gif)

- The wheel turns once a minute and carries a marble to the top, through the loop and on to the **minutes**.
- The fifth marble tips the four out and rolls on to the **fives**; the twelfth of those rolls on to the **hours**.
- Read it by adding up: hours, plus fives, plus minutes. The time is also written above.
- It is worked out from the clock, so it is right from the first frame.

It is a screensaver, and a module card on CleanYourTV's Home that shows it at once: Back leaves. Right goes to just before the next five minutes, and then to the hour, when most marbles fall.
German on a German TV, English on any other.

- Package: `io.github.magicdude4eva.marbleclock`
- Tested on: TCL 65Q7D Pro, Android TV 14 (30 frames a second)

On the TV:

![Marble Clock on the TV](screenshot.jpg)

## Install

```bash
TV_HOST=<tv ip> scripts/addon.sh <cleanyourtv clone> marble-clock
```

This also makes it the TV's screensaver and prints the one it replaces. `KEEP_SCREENSAVER=1` only installs it.

## Permissions

None. No network access.
