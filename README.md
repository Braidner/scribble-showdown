# Scribble Showdown

A drawing and guessing party game. One person draws on an iPad with the Apple Pencil, everyone else
watches the drawing appear on the big screen and shouts guesses. Every round can have its own rules.

Game modes: Classic, Everyone Guesses, One Color, Two Colors, Shapes Only, Straight Lines, One Stroke, Tight Ink,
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

**Full screen on the iPad.** Tap Share, then **Add to Home Screen**. The game then opens from its own icon
without the address bar, on the side the iPad used last (usually the drawer pad). The Home Screen app keeps
its own settings, so type the game code there once. In Safari, the **Full screen** button does the same
where the browser allows it.

The devices connect directly to each other with WebRTC. PeerJS's free public server only introduces
them; when a direct link is impossible, PeerJS's free relay (TURN) carries the game instead. Both sides
show what is wrong in plain words when they cannot connect:

- **Can't reach the connection server**: the device is offline, or the network blocks the server (common on
  school, office and hotel Wi-Fi). Try another network or a phone hotspot.
- **No screen with code ABCD**: the code is wrong, or the projector page is closed. The projector checks
  its own registration every 15 s and re-registers if the server dropped it (after sleep or a Wi-Fi change),
  so the iPad usually connects on its own within half a minute.
- **Screen found, but the link failed**: the networks block a direct link. Put both devices on the same
  Wi-Fi and turn off any VPN.
- **Code ABCD is still in use**: another projector tab, or an old copy of the page, holds the code. The
  screen keeps the code for over a minute before choosing a new one.

To use your own PeerJS server, set `window.SD_PEER = {host, port, path, secure}` before the game script.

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
5. When you are done, tap **End game** for the Masterpiece Gallery (see below).

**Everyone Guesses** (a mode, or the "Everyone guesses" rule in your own rules): one person draws and everyone
else guesses out loud, in the room or over a voice or video call. A strip of names sits above the canvas; tap
a name when that player gets it. The first gets 3 points, everyone after gets 2, and the drawer gets 1 for
each correct guess. Tap a name again to take it back. The round ends when everyone has it or time runs out.
After each round, choose who draws next or tap Random; in Classic the same choice follows the winner pick.

**Remote viewers.** Friends who are not in the room can follow along on their own laptop, tablet or phone.
On the big screen, tap **Invite viewers** to copy the viewer link (or choose **Watch remotely** on the home
page and type the code). Viewers see the live drawing, the clock, the letter blanks and the scores, but never
the secret word before it is revealed. The pad shows how many are watching. On the website, the big screen
page passes everything on, so it must stay open.

**Reactions.** The big screen and viewers have six hand-drawn reaction buttons: fire, laughing, huh?, mind
blown, applause and heart eyes. A tap pops a big doodle with a burst of ink over the drawing on every screen, the pad included,
and each one moves in its own way: the fire flickers, the face laughs and cries, the question mark rocks, the
head keeps exploding, the hands clap and the hearts beat.
They are drawn in the game itself (SVG, not emoji), so they look the same on every device.

**Scoreboard and reveal.** When someone scores, their row gets a marker swipe and a "+N" chip, the number counts up, and
the leaders wear a bobbing crown. A guessed word drops in letter by letter under a burst of confetti; when nobody gets it,
the screen shakes and the banner droops. The final gallery opens with confetti too.

**The drawing pad.** The pad moves too, without getting in the way of the drawing. New players pop in and removed
ones shrink away. Picked modes and categories bounce. The secret word pops in letter by letter when you hold to peek.
While you draw, each pen-down leaves a small ink ring, undo fades out just the last stroke, and clear tosses the
whole sheet away. In the last seconds the sheet's edge pulses red. On the reveal the word drops in letter by letter.

**The home page.** The title inks in letter by letter and the highlighter swipes under "Showdown"; every few seconds
a wave rolls through the letters, and a letter bounces when you touch it. The pencil in the corner scribbles, the
intro note slaps on and sways like the cards, and the language buttons and the steps pop in after them.

**The viewer page.** While viewers wait, a pair of eyes looks around and blinks. A wrong code shakes. When the game
appears, the notes slap onto the page. A tapped reaction flies from its button to the drawing and floats up from where
it lands, and sending an invite launches a paper plane.

**Skip word.** Once per round, the drawer can swap the secret word for a new one, before or during the
drawing. The drawing is cleared and the clock keeps running; the screens show "New word!".

**Masterpiece Gallery.** End game shows every drawing of the game with its word, its artist and who got it,
and the winner. **Save image** downloads one collage picture to share in a group chat; on phones and
tablets that can share files, **Share** opens the share sheet. The big screen and each viewer keep the
rounds they saw. New game starts a fresh gallery and resets the scores.

Everything moves: the sticky notes sway on their tape and now and then hop, wiggle, curl a corner or flap their
tape; they jump when scores change, shiver at 10 seconds and cheer at the reveal. The clock rocks, the letter blanks bob, and
new rounds, scores and reveals animate in. Devices set to reduce motion get a still version.

Languages: English, Français, Deutsch, Italiano, Español, Português (BR) and Русский.

Words: a bank of about 1,200 words, each translated into all seven languages and sorted into 18 categories (animals, food, home and things, clothes, nature and weather, places, transport, people and jobs, sports and games, music and hobbies, actions, body and feelings, fairy tales, holidays, space and science, movies and pop culture, school and office, tech and gadgets). Each word is tagged easy, medium or hard.

- Pick any mix of categories on the pad. Words are not repeated until every word in the chosen pool has been played; this is remembered between games.
- Harder words get more time (on by default, under Time): easy words get 3/4 of the set time, hard words
  about a third more, so 60 seconds becomes 45, 60 or 80. A typed word counts as medium.
- The clock turns orange at 15 seconds and red at 10, and pulses faster in the last 5. The big screen ticks
  through the last 10 seconds, sounds a buzzer when time runs out and a fanfare when a guesser is picked.
  Turn sound off with the button beside Full screen; browsers start sound after the first tap on the page.
- Rules add word difficulty, a category hint on the big screen (on or off) and a random category each round. The Category Roulette and Mystery Words modes use them; One Stroke, Blind Draw and Speed Round use easy words.
- The word language is separate from the menu language, for language practice: for example French words with English menus. The drawer sees the translation while peeking, and the big screen shows it when the word is revealed.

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
