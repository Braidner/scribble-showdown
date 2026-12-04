"""Build the standalone pages from web-src/game.html (the same source as the claude.ai artifact).

1. app/src/main/assets/web/index.html  - served by the Android TV app over Wi-Fi
2. browser/scribble-showdown.html      - open from disk to test in one browser (split view or tabs)
3. site/index.html                     - the public website: PC or projector + iPad over the internet
                                          (devices link through PeerJS / WebRTC)
The site also gets a web app manifest and icons, so "Add to Home Screen" on an iPad opens the game
full screen without the browser bars.
Run from the project root:  python3 tools/build_web.py
"""
import json
import shutil
from pathlib import Path

root = Path(__file__).resolve().parent.parent
src = (root / "web-src" / "game.html").read_text(encoding="utf-8")
# PeerJS ships with the site (web-src/vendor) so a slow or blocked CDN cannot stop the game from connecting;
# the CDN copy is only a fallback.
PEERJS = (
    '<script src="vendor/peerjs-1.5.4.min.js"></script>'
    '<script>window.Peer||document.write(\'<script src="https://unpkg.com/peerjs@1.5.4/dist/peerjs.min.js"><\\/script>\')</script>'
)
PWA = (
    '<link rel="manifest" href="manifest.webmanifest">'
    '<link rel="icon" type="image/png" href="icons/icon-192.png">'
    '<link rel="apple-touch-icon" href="icons/apple-touch-icon.png">'
)
MANIFEST = {
    "name": "Scribble Showdown",
    "short_name": "Scribble",
    "description": "Draw on the iPad, guess on the big screen.",
    "start_url": "./",
    "scope": "./",
    "display": "standalone",
    "display_override": ["fullscreen", "standalone"],
    "orientation": "any",
    "background_color": "#f1e6cb",
    "theme_color": "#f1e6cb",
    "icons": [
        {"src": "icons/icon-192.png", "sizes": "192x192", "type": "image/png"},
        {"src": "icons/icon-512.png", "sizes": "512x512", "type": "image/png"},
        {"src": "icons/icon-maskable-512.png", "sizes": "512x512", "type": "image/png", "purpose": "maskable"},
    ],
}


def page(mode_js: str, extra_head: str = "") -> str:
    head = (
        "<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\">"
        "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1,viewport-fit=cover\">"
        "<meta name=\"apple-mobile-web-app-capable\" content=\"yes\">"
        "<meta name=\"mobile-web-app-capable\" content=\"yes\">"
        "<meta name=\"apple-mobile-web-app-status-bar-style\" content=\"default\">"
        "<meta name=\"apple-mobile-web-app-title\" content=\"Scribble\">"
        "<meta name=\"theme-color\" content=\"#f1e6cb\">"
        "<style>:root{padding-top:env(safe-area-inset-top);padding-bottom:env(safe-area-inset-bottom)}"
        "body{margin:0;font:14px system-ui,sans-serif}img{max-width:100%}[hidden]{display:none!important}</style>"
        + extra_head
        + "<script>window.SD_LOCAL=" + mode_js + "</script>"
        "</head><body>"
    )
    return head + src + "</body></html>"


targets = [
    (root / "app" / "src" / "main" / "assets" / "web" / "index.html", "true", ""),
    (root / "browser" / "scribble-showdown.html", "'tabs'", ""),
    (root / "site" / "index.html", "'peer'", PWA + PEERJS),
]
for out, mode, extra in targets:
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_text(page(mode, extra), encoding="utf-8")
    print("wrote", out.relative_to(root), out.stat().st_size, "bytes")

site = root / "site"
(site / "manifest.webmanifest").write_text(json.dumps(MANIFEST, indent=2), encoding="utf-8")
shutil.copytree(root / "web-src" / "icons", site / "icons", dirs_exist_ok=True)
shutil.copytree(root / "web-src" / "vendor", site / "vendor", dirs_exist_ok=True)
print("wrote site/manifest.webmanifest, site/icons/ and site/vendor/")
