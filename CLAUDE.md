# Scribble Showdown: notes for Claude

A drawing and guessing party game. The drawer uses an iPad (Apple Pencil); everyone else watches a big
screen (projector, TV or PC). Read `HANDOFF.md` for the full history, status and open tasks.

## The one rule

`web-src/game.html` is the only source of the game. Every version is generated from it by
`python3 tools/build_web.py`, which sets `window.SD_LOCAL` to pick a transport:

| Output (gitignored) | `SD_LOCAL` | Transport | Used by |
| --- | --- | --- | --- |
| `site/index.html` | `'peer'` | PeerJS (WebRTC), projector screen is the hub | Public website, PC/projector + iPad |
| `app/src/main/assets/web/index.html` | `true` | WebSocket to the TV app's relay (`/ws`) | Android TV app |
| `browser/scribble-showdown.html` | `'tabs'` | BroadcastChannel + postMessage | One-computer test page |
| (none) | unset | claude.ai artifact `room` capability | The original claude.ai artifact |

Never edit the generated files. Edit `game.html`, then rerun `build_web.py`.

`game.html` is also published as a claude.ai artifact. It starts with `<title>` and `<style>` with no
`<html>`/`<head>`, because the artifact host wraps it; `build_web.py` adds the wrapper for every other
target. Keep it that way.

## Build and run

```bash
python3 tools/build_web.py            # regenerate the three pages
gradle assembleRelease                # APK (needs JDK 17 + Android SDK 34; Gradle 8.10.2, AGP 8.7.3)
python3 -m http.server -d site 8000   # try the website locally (PeerJS needs internet)
```

The APK is signed with the debug key on purpose, so it installs without extra setup.

## How the pieces talk

- All transports expose the same small room interface (`emit`, `on`, `presence`, `peers`, `onPeers`,
  `connected`, `onConnection`, `leave`), so the game logic is transport-agnostic. See `peerRoom`,
  `tabsRoom`, `localRoom` and `netConnect` in `game.html`.
- The drawer (iPad) owns all game state and sends three topics: `stroke` (chunks of points, idempotent by
  index), `order` (the list of stroke ids; also how undo/clear work) and `state` (phase, timer, rules,
  scores; resent every 2 s). The screen reports a stroke signature in its presence; on mismatch the
  drawer replays the whole drawing. This is what makes reloads and dropped messages self-heal.
- `GameServer.java` is plain Java with no Android imports (it runs on a desktop JVM for tests). It serves
  `/`, `/info` (LAN IP + port) and a WebSocket relay at `/ws`.

## Checks before you push

- `node --check` on the `<script>` extracted from `game.html` catches syntax errors.
- The game has been tested end-to-end with Playwright (two pages driving a real round) against each
  transport: a mock `room`, the real Java server, BroadcastChannel/postMessage, and a fake PeerJS.
  Re-run something similar after transport changes. PeerJS itself has not been exercised against the
  real public server from a test, but it has been against a local `peerjs` server (npm `peer`) behind a TCP
  proxy that can silently drop every socket: point the game at it with `window.SD_PEER`.
- `peerRoom` recovers on its own: a 3 s watchdog (also on `visibilitychange`/`pageshow`/`online`), the screen
  probes its own code every 15 s with a throwaway peer and re-registers on EXPIRE, the iPad names its own
  peer id (PeerJS's id request has no timeout), and `diag()` reports `phase`/`err` for the on-screen notes.
- PeerJS is vendored in `web-src/vendor/` (unpkg only as a fallback). The site also ships
  `manifest.webmanifest` and `web-src/icons/` for Add to Home Screen.
