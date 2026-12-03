"""Build the standalone pages from web-src/game.html (the same source as the claude.ai artifact).

1. app/src/main/assets/web/index.html  - served by the Android TV app over Wi-Fi
2. browser/scribble-showdown.html      - open from disk to test in one browser (split view or tabs)
3. site/index.html                     - the public website: PC or projector + iPad over the internet
                                          (devices link through PeerJS / WebRTC)
Run from the project root:  python3 tools/build_web.py
"""
from pathlib import Path

root = Path(__file__).resolve().parent.parent
src = (root / "web-src" / "game.html").read_text(encoding="utf-8")
PEERJS = '<script src="https://unpkg.com/peerjs@1.5.4/dist/peerjs.min.js"></script>'


def page(mode_js: str, extra_head: str = "") -> str:
    head = (
        "<!doctype html><html lang=\"en\"><head><meta charset=\"utf-8\">"
        "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1,viewport-fit=cover\">"
        "<meta name=\"apple-mobile-web-app-capable\" content=\"yes\">"
        "<meta name=\"mobile-web-app-capable\" content=\"yes\">"
        "<meta name=\"apple-mobile-web-app-status-bar-style\" content=\"black-translucent\">"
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
    (root / "site" / "index.html", "'peer'", PEERJS),
]
for out, mode, extra in targets:
    out.parent.mkdir(parents=True, exist_ok=True)
    out.write_text(page(mode, extra), encoding="utf-8")
    print("wrote", out.relative_to(root), out.stat().st_size, "bytes")
