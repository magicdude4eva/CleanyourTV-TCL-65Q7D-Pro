# Orrery

A brass orrery that winds itself up to today, then the sky above you tonight. Two minutes each, in turn.

![Orrery, moving](preview.gif)

- **The planets stand where they are.** Positions come from JPL's approximate orbital elements, good to a fraction of a
  degree between 1800 and 2050. Orbits and sizes are not to scale. The red pointer marks the Earth on the ring of months.
- **The sky** has the constellations, bright stars, Moon and visible planets, looking south (north in the southern
  hemisphere). By day it shows this evening at 22:00. The faintest stars are decoration.
- **The place comes from the TV's time zone**, so it is right to within a few hundred kilometres in most countries,
  and nothing asks for your location.

It is a screensaver, and a module card on CleanYourTV's Home that shows it at once: Back leaves. Right switches between the orrery and the sky.
German on a German TV, English on any other.

- Package: `io.github.magicdude4eva.orrery`
- Tested on: TCL 65Q7D Pro, Android TV 14 (30 frames a second)

On the TV:

![Orrery on the TV](screenshot.jpg)

## Install

```bash
TV_HOST=<tv ip> scripts/addon.sh <cleanyourtv clone> orrery
```

This also makes it the TV's screensaver and prints the one it replaces. `KEEP_SCREENSAVER=1` only installs it.

## Permissions

None. No network access, no location.
