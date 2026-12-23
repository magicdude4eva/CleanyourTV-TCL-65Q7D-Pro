# Night Train

The view from a sleeping car on its way round Austria, for as long as you leave it on.

![Night Train, moving](preview.gif)

The picture runs through the hours in seconds; on the TV the train takes an hour from stop to stop.

The film, 85 seconds with music (the screensaver itself is silent):

https://github.com/user-attachments/assets/f9c2a2af-fc5c-47a2-946c-459a0bbdec96

- **The clock runs it.** The light follows the real sunrise and sunset of the season at about 47.5° north, and winter
  brings snow to the ground. The Moon has its real phase.
- **On the hour the train stands at a stop** whose platform clock shows the time, with the landmarks of the place in the
  window. The brass plate has the time, the next stop and its province.
- **26 stops, one an hour, clockwise round the country** and through all nine provinces: Vienna, Neusiedl am See,
  Eisenstadt, Forchtenstein, Semmering, Riegersburg, Graz, Hochosterwitz, Klagenfurt, Maria Wörth, Heiligenblut, Lienz,
  St. Johann im Pongau, Krimml, Innsbruck, St. Anton am Arlberg, Feldkirch, Bregenz, Reutte, Kufstein, Salzburg,
  Hallstatt, Linz, Melk, Dürnstein, St. Pölten. The places are real; the line and its timetable are invented.
- **The Koralm tunnel** between Graz and Hochosterwitz takes four minutes, with the kilometres on the brass plate. Look
  out of the window: bats, a miner, Saint Barbara and a few others who are not on the timetable.
- **The country in between changes too:** flat around Lake Neusiedl, rolling in Styria, high peaks and tunnels in Tyrol.
- **The weather outside, if you want it.** With the Weather add-on patched by this repo
  ([weather-addon.patch](../../files/weather-addon.patch)) rain runs down the pane, snow falls or fog fills the
  valleys. Without it the sky has a few clouds.

It is a screensaver, and a module card on CleanYourTV's Home that shows it at once: Back leaves. Right goes to
the next arrival, and after Graz to the Koralm tunnel first, so 27 presses take you round once.
German on a German TV, English on any other.

- Package: `io.github.magicdude4eva.nighttrain`
- Tested on: TCL 65Q7D Pro, Android TV 14 (30 frames a second)

![The 26 stops](stops.jpg)

On the TV:

![Night Train on the TV](screenshot.jpg)

## Install

```bash
TV_HOST=<tv ip> scripts/addon.sh <cleanyourtv clone> night-train
```

This also makes it the TV's screensaver and prints the one it replaces. `KEEP_SCREENSAVER=1` only installs it.

## Permissions

None. It has no network access: the weather is read from the Weather add-on on the same TV.
