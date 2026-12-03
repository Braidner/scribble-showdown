# Handoff: move Scribble Showdown from GitLab to GitHub

For Claude Code. Written 2026-12-03 at the end of a claude.ai session that built this project.
Read `CLAUDE.md` first for how the code fits together.

## The task

The owner wants this project on GitHub, built and published there the way it is on GitLab today:

1. Create a GitHub repository under the owner's account and push this repo **with its history**.
2. Make GitHub build the APK and publish the website (the workflow is already written:
   `.github/workflows/build.yml`).
3. Turn on GitHub Pages, confirm the first run is green, and confirm the APK and site URLs work.
4. Update `README.md` so its links point at GitHub instead of GitLab.
5. Ask the owner what to do with the GitLab project (keep as a mirror, archive, or leave it). Do not
   delete it.

Ask before choosing anything the owner has not decided. Known decisions so far:

- **Visibility: public.** The owner chose public on GitLab so the projector can download the APK
  without signing in. Assume the same on GitHub, but confirm the repository name and visibility
  before creating it.
- **Default branch: `main`.**

## Where things are

| What | Where |
| --- | --- |
| Source of truth today | https://gitlab.com/braidner.smith/scribble-showdown (public, branch `main`) |
| GitLab build | `.gitlab-ci.yml`. Pipeline #2 passed on commit `3f195353`: APK built, Pages deployed |
| Latest APK on GitLab | https://gitlab.com/braidner.smith/scribble-showdown/-/jobs/artifacts/main/raw/ScribbleShowdownTV.apk?job=build-apk |
| GitLab Pages site | Address is under Deploy > Pages in the GitLab project. Its access level was created as private; the owner was asked to set it to Everyone. Unverified. |
| claude.ai artifact (same game, claude.ai transport) | https://claude.ai/artifact/3bK8nb8EJN21nxNHmtxm3i. Not part of the repo. Leave it alone. |

The GitLab history is four commits: game source in two parts (it was uploaded through an API in
chunks), then the app, scripts and CI, then this handoff with the GitHub workflow.

## Steps

```bash
# 1. Get the code with history
git clone https://gitlab.com/braidner.smith/scribble-showdown.git
cd scribble-showdown

# 2. Check gh is signed in and see whose account it is
gh auth status
gh api user --jq .login

# 3. Create the GitHub repo and push (confirm name + visibility with the owner first)
gh repo create scribble-showdown --public --source=. --remote=github --push \
  --description "Drawing and guessing party game: Android TV / projector app, iPad drawing pad, and a website version"

# 4. Point Pages at GitHub Actions (once). Ignore a 409: it means Pages already exists.
gh api -X POST "repos/{owner}/scribble-showdown/pages" -f build_type=workflow

# 5. Watch the first run (the push in step 3 starts it; rerun if Pages was enabled after it failed)
gh run list --limit 3
gh run watch
gh workflow run build.yml   # if a rerun is needed
```

Then verify:

- The release asset downloads:
  `https://github.com/<owner>/scribble-showdown/releases/latest/download/ScribbleShowdownTV.apk`
  (`gh release view latest` lists it).
- The site loads at `https://<owner>.github.io/scribble-showdown/` and `.../test.html`.
  `gh api repos/{owner}/scribble-showdown/pages --jq .html_url` prints the real address.
- Open the site, choose Projector screen: a four letter code shows. Open it again in a second
  browser profile or device, choose Drawer pad, type the code: both should say connected within a
  few seconds.

Then update `README.md`: replace the GitLab APK link and the "Deploy > Pages" wording with the GitHub
release link and the Pages URL, and mention `.github/workflows/build.yml` next to `.gitlab-ci.yml` in
the project layout section. Commit and push to GitHub.

If the owner wants GitLab kept in sync, the simplest is to push to both remotes
(`git push origin main && git push github main`), or set up GitLab's pull mirroring from GitHub in
the GitLab project's Settings > Repository > Mirroring. Ask which.

## State of the project

| Part | Status |
| --- | --- |
| Game logic (`web-src/game.html`) | Working. Tested with Playwright: full rounds, rule modes, undo, reveal, scoring, reloads mid-round. |
| Website (PeerJS) | Built and deployed on GitLab. Connection logic tested only against a fake PeerJS (the build machine had no internet). **First real test on two devices is still owed.** |
| Android TV app | APK builds on GitLab CI (debug-signed). `GameServer.java` was run on a desktop JVM and passed a two-page round over real WebSockets. **Never installed on a real device yet.** The target is a JMGO N1S Infinity projector (Google TV). |
| Test page (`test.html`) | Tested in Chromium, including with BroadcastChannel disabled to simulate Safari/Firefox on local files. Not tried in real Safari or Firefox. |
| GitHub workflow | Written but **never run**. Expect to fix small things on the first run. |

## Things that could bite

- **PeerJS public server.** The site uses PeerJS 1.5.4 from unpkg and the free `0.peerjs.com`
  signaling server. Strict networks (some offices, schools, hotels) can block WebRTC; the README tells
  users to try another network. A TURN server would fix it but costs money; don't add one without
  asking.
- **Code collisions.** The screen's code becomes the PeerJS id `scribble-showdown-<code>`. If it is
  taken, the screen retries the same code three times over ~6 s (to survive its own reload) and then
  picks a new one.
- **The iPad and the TV app.** The iPad opens `http://<projector-ip>:8080`. Guest Wi-Fi networks
  often block devices from seeing each other.
- **Non-ASCII in `game.html`.** Line ~757 holds a literal non-breaking space (`s.cat:' '`), and there
  are `·` and `×` characters around lines 897 and 939. Editors that normalize whitespace can silently
  change them. Harmless if they do, but it changes the file hash.
- **The `latest` release.** The workflow deletes and recreates the `latest` tag on every push so the
  download URL stays fixed. That is intended.
- **`.gitlab-ci.yml`** prints `git ls-files | xargs sha256sum`. That was there to verify the API upload
  and can be removed.

## Ideas the owner has not asked for yet

Only suggest these; don't build them unasked.

- QR code on the projector screen so the iPad can scan instead of typing the address or code.
- A release signing key instead of the debug key.
- Sound effects for the last 10 seconds and the reveal (needs a tap first on the screen page).
