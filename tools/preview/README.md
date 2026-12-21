# Preview

Draws frames of the add-ons' scenes on a computer, with no TV and no Android: `shim/` stands in for the small part of
`android.graphics` the scenes use, on top of Java2D. Text and edges differ a little from a TV, and speed says nothing
about a TV's.

```bash
tools/preview/render.sh night-train "2026-12-21T16:40:00" 12 out.png        # add-on, local time, seconds since start, file
```
