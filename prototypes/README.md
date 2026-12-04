# Design prototypes

Three visual directions for Scribble Showdown, built to compare and cherry-pick. Each is the real,
playable game: `web-src/game.html` with its `<style>` swapped for `base.css` (shared layout) plus one
world's `style.css`. The game logic is untouched. Build with `python3 tools/build_prototypes.py`;
outputs go to `browser/proto/` (one-computer test) and `site/proto/` (published at `/proto/` on Pages).

| Prototype | World | Signature pieces |
| --- | --- | --- |
| `playground` | A school playground court: charcoal asphalt, painted lines, stencilled numbers (Big Shoulders Stencil + Atkinson Hyperlegible Next) | Hopscotch-square modes, clock in a painted centre circle, numbered lanes on home, word letters "painted on" at the reveal |
| `fridge` | The family fridge door: red enamel, notes held by magnets (Titan One + Andika) | Fridge-poetry mode tiles, alphabet-magnet letters that drop and stick at the reveal, kitchen-timer clock, notepad scores, chrome handle start bar |
| `boardgame` | A family board game on the coffee table (Archivo, wide and heavy) | Track of coloured spaces around the drawing with a START corner, word card that flips letters at the reveal, rule-card modes, pawn scores, box-lid home |

The drawing canvas stays off-white paper in all three, so the drawing is always the show.
