# Cuckoo Clock

A chalet cuckoo clock on a parlour wall.

![Cuckoo Clock, moving](preview.gif)

- **On the hour** the door opens, the cuckoo calls the hours and the dancers turn; at half past it calls once.
- The pendulum swings, the water wheel turns, the woodcutter chops, and the pine-cone weights sink from midnight to
  midnight.
- **In winter** there is snow on the roof and flowers give way to berries. The calendar shows today.
- **It calls like a cuckoo in the forest**, once you switch the sound on, and never between 22:00 and 8:00 or over music.

It is a screensaver, and a module card on CleanYourTV's Home that shows it at once: Back leaves. Right goes to the next hour. OK switches the sound on or off.
German on a German TV, English on any other.

- Package: `io.github.magicdude4eva.cuckooclock`
- Tested on: TCL 65Q7D Pro, Android TV 14 (30 frames a second)

On the TV:

![Cuckoo Clock on the TV](screenshot.jpg)

## Install

```bash
TV_HOST=<tv ip> scripts/addon.sh <cleanyourtv clone> cuckoo-clock
```

This also makes it the TV's screensaver and prints the one it replaces. `KEEP_SCREENSAVER=1` only installs it.

## Permissions

None. No network access.
