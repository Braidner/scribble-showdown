# Scribble Showdown

A drawing and guessing party game. One person draws on an iPad with the Apple Pencil, everyone else
watches the drawing appear on the big screen and shouts guesses. Every round can have its own rules.

Game modes: Classic, One Color, Two Colors, Shapes Only, Straight Lines, One Stroke, Tight Ink,
Blind Draw, Speed Round, or your own rules (time, colors, color roulette, tools, ink limit,
max strokes, undo, blind drawing, letter hints).

There are three ways to play. They all run the same game.

| Version | Big screen | Drawing pad | Needs |
| --- | --- | --- | --- |
| Website | Any browser: PC, laptop, projector browser | iPad Safari | Internet on both |
| Android TV app | The app on the projector or TV | iPad Safari | Same Wi-Fi, no internet |
| Test page | One browser tab or window | Another tab, or split view | Nothing |

## Website

Open the site on the big screen and choose **Projector screen**. It shows a QR code and a four letter code.
On the iPad, scan the QR code with the camera: it opens the drawer pad with the code filled in. Or open the
same site in Safari, choose **Drawer pad** and type the code.

- Site: https://braidner.github.io/scribble-showdown/
- Test page: https://braidner.github.io/scribble-showdown/test.html

The devices connect directly to each other with WebRTC. PeerJS's free public server only introduces
them. If the code does not connect, check that both devices are online, and try another network
if one of them is on a strict office or school network.

## Android TV app (APK)

The projector app shows the big screen and also hosts the game on your Wi-Fi. It shows an address like
`http://192.168.1.23:8080` and a QR code for it; scan the QR code with the iPad camera, or type the address
in Safari on the iPad.

Every push to `main` builds the APK. The latest build is always at:

```
https://github.com/Braidner/scribble-showdown/releases/latest/download/ScribbleShowdownTV.apk
```

Install it on the projector with one of these:

- **Downloader app** (from the Google Play store on the projector): enter the link above.
- **USB stick:** copy the APK to a USB stick, plug it in and open it with a file manager.
- **Send Files to TV** (Play store app on the phone and the projector).

Android asks you to allow installing apps from that source (Settings > Apps > Special app access >
Install unknown apps). Allow it for the app you used, then install. The app is called **Scribble Showdown**.

If the iPad cannot open the address: both devices must be on the same Wi-Fi (guest networks often block
devices from seeing each other), and VPN on the iPad must be off.

## Playing

1. Open the big screen and connect the iPad (see above).
2. Add players, pick a category and a game mode, and tap Start round.
3. Hold the word button to peek at the secret word, tap Start the clock and draw.
4. Tap "Someone got it" when someone guesses, then pick who. The guesser and the drawer each get a point.

Languages: English, Français, Deutsch, Italiano, Español, Português (BR) and Русский. Every language has its own word lists (animals, food, things, places, actions, holidays). Pick the language on the home page or in the pad's top bar; the projector screen follows the drawer pad.

## Project layout

- `web-src/game.html` - the game. All versions are built from this one file.
- `tools/build_web.py` - builds the website, the test page and the TV app's page from `web-src/game.html`.
  Run `python3 tools/build_web.py` before building the APK locally (CI does it automatically).
- `app/` - the Android TV app: `MainActivity.java` (full-screen WebView) and `GameServer.java`
  (web server and WebSocket relay in plain Java, no libraries).
- `.github/workflows/build.yml` - builds the APK (published as the `latest` GitHub release) and publishes
  the website on GitHub Pages.
- `.gitlab-ci.yml` - the same for the older GitLab copy of this project (APK artifact and GitLab Pages).

To build the APK on your own computer instead: run `python3 tools/build_web.py`, open the folder in
Android Studio and choose Build > Build App Bundle(s) / APK(s) > Build APK(s).
