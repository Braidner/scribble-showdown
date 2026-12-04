"""Build the design prototypes: the real game with a different visual world swapped in.

Each prototype is web-src/game.html with its <style> block replaced by
prototypes/base.css (shared layout) + prototypes/<name>/style.css (the world), fonts inlined.
The game logic is untouched. Outputs (gitignored):
  browser/proto/<name>.html  - one-computer test version (tabs)
  site/proto/<name>.html     - website version (PeerJS), published to GitHub Pages
  site/proto/index.html      - a page linking the prototypes
Run from the project root:  python3 tools/build_prototypes.py
"""
import base64
import html
import re
from pathlib import Path

root = Path(__file__).resolve().parent.parent
proto = root / "prototypes"
src = (root / "web-src" / "game.html").read_text(encoding="utf-8")
PEERJS = '<script src="https://unpkg.com/peerjs@1.5.4/dist/peerjs.min.js"></script>'

# name -> (title, one-line pitch, [(font file, family, weight, stretch)])
PROTOS = {
    "playground": ("Playground court", "Painted court lines on asphalt. Stencil numbers, hopscotch modes, chalk-bright paint.",
                   [("big-shoulders-stencil-latin.woff2", "Big Shoulders Stencil", "100 900", None),
                    ("atkinson-next-latin.woff2", "Atkinson Hyperlegible Next", "200 800", None)]),
    "fridge": ("Fridge door", "A red kitchen fridge. Notes held by magnets, alphabet-magnet letters, fridge-poetry modes.",
               [("titan-one-400-latin.woff2", "Titan One", "400", None),
                ("andika-400-latin.woff2", "Andika", "400", None),
                ("andika-700-latin.woff2", "Andika", "700", None)]),
    "boardgame": ("Board game", "A printed game board. A track of coloured spaces around the drawing, cards for modes and words.",
                  [("archivo-wdth-latin.woff2", "Archivo", "100 900", "62% 125%")]),
    "riso": ("Riso zine", "A home-printed zine: two fluorescent inks overprinting on cream paper, grain and slight misregistration.",
             [("dela-gothic-one-latin.woff2", "Dela Gothic One", "400", None),
              ("lexend-latin.woff2", "Lexend", "300 800", None)]),
    "sketchbook": ("Sketchbook", "A kid's sketchbook: graph paper, wobbly marker outlines, highlighter swipes and tape.",
                   [("gaegu-700-latin.woff2", "Gaegu", "700", None),
                    ("comic-neue-400-latin.woff2", "Comic Neue", "400", None),
                    ("comic-neue-700-latin.woff2", "Comic Neue", "700", None)]),
    "cinema": ("Late show", "Quiet and dark: a black room, one warm spotlight on the drawing, big serif numbers, nothing else.",
               [("young-serif-latin.woff2", "Young Serif", "400", None),
                ("public-sans-latin.woff2", "Public Sans", "300 900", None)]),
    "cozy": ("Cozy toybox", "Soft pastel toys: rounded puffy shapes, lavender, mint and peach, everything squishy and friendly.",
             [("baloo2-latin.woff2", "Baloo 2", "400 800", None)]),
    "bauhaus": ("Bauhaus poster", "A geometric poster: circles, squares and triangles in orange, teal and ink on warm paper, strict grid.",
                [("league-spartan-latin.woff2", "League Spartan", "300 900", None)]),
}


def font_faces(fonts):
    out = []
    for file, family, weight, stretch in fonts:
        b64 = base64.b64encode((proto / "fonts" / file).read_bytes()).decode()
        out.append('@font-face{font-family:"%s";font-style:normal;font-weight:%s;%sfont-display:swap;'
                   'src:url(data:font/woff2;base64,%s) format("woff2")}' % (
                       family, weight, ("font-stretch:%s;" % stretch) if stretch else "", b64))
    return "\n".join(out)


def page(body: str, mode_js: str, extra_head: str = "") -> str:
    return (
        "<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\">"
        "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1,viewport-fit=cover\">"
        "<meta name=\"apple-mobile-web-app-capable\" content=\"yes\">"
        "<meta name=\"mobile-web-app-capable\" content=\"yes\">"
        "<style>:root{padding-top:env(safe-area-inset-top);padding-bottom:env(safe-area-inset-bottom)}"
        "body{margin:0}[hidden]{display:none!important}</style>"
        + extra_head
        + "<script>window.SD_LOCAL=" + mode_js + "</script>"
        "</head><body>" + body + "</body></html>"
    )


base = (proto / "base.css").read_text(encoding="utf-8")
start, end = src.index("<style>"), src.index("</style>") + len("</style>")
links = []
for name, (title, pitch, fonts) in PROTOS.items():
    world = (proto / name / "style.css").read_text(encoding="utf-8")
    style = "<style>\n" + font_faces(fonts) + "\n" + base + "\n" + world + "\n</style>"
    body = src[:start] + style + src[end:]
    body = re.sub(r"<title>.*?</title>", "<title>Scribble Showdown: %s prototype</title>" % title, body, count=1)
    for out, mode, extra in [
        (root / "browser" / "proto" / (name + ".html"), "'tabs'", ""),
        (root / "site" / "proto" / (name + ".html"), "'peer'", PEERJS),
    ]:
        out.parent.mkdir(parents=True, exist_ok=True)
        out.write_text(page(body, mode, extra), encoding="utf-8")
        print("wrote", out.relative_to(root), out.stat().st_size, "bytes")
    links.append('<li><a href="%s.html">%s</a><p>%s</p></li>' % (name, html.escape(title), html.escape(pitch)))

index = (
    "<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\">"
    "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">"
    "<title>Scribble Showdown: design prototypes</title>"
    "<style>body{margin:0;padding:2rem 1.25rem;font:18px/1.5 system-ui,sans-serif;background:#f4f1ea;color:#1d1c1a}"
    "main{max-width:44rem;margin:0 auto}h1{font-size:2rem;margin:0 0 .5rem}ul{list-style:none;padding:0;display:grid;gap:1rem}"
    "li{background:#fff;border:2px solid #1d1c1a;border-radius:12px;padding:1rem 1.2rem}a{font-weight:700;font-size:1.25rem;color:#1a4fd0}"
    "p{margin:.3rem 0 0}</style></head><body><main><h1>Design prototypes</h1>"
    "<p>Three visual directions for the same game. Each one is fully playable: open it on the projector and on the iPad as usual.</p>"
    "<ul>" + "".join(links) + "</ul><p><a href=\"../\">Back to the current game</a></p></main></body></html>"
)
(root / "site" / "proto" / "index.html").write_text(index, encoding="utf-8")
print("wrote site/proto/index.html")
