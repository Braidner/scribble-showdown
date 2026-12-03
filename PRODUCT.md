# Product

<!-- impeccable:product-schema 1 -->

## Platform

web

## Users

Families and friends playing at home, kids among them. One person draws on an iPad with an Apple Pencil;
everyone else sits across the room watching a projector or TV and shouts guesses. Players take turns at the
pad, so every player meets the drawing screen sooner or later, often a child who reads slowly.

## Product Purpose

A drawing and guessing party game for one room. The game succeeds when the room is laughing at a drawing
appearing live on the big screen, and when anyone in the family can pick up the pad and start a round
without help.

## Positioning

Every round can have its own rules (One Color, Shapes Only, Straight Lines, One Stroke, Blind Draw, Speed
Round, or custom limits on time, colors, tools, ink and strokes), and the big screen can be a projector app
that needs no internet. The drawing streams live, stroke by stroke, to the big screen.

## Operating Context

- Two surfaces, equal priority: the **projector screen** (read from across a living room, at TV distance,
  often in a dimmed room) and the **drawer pad** (iPad Safari, held or on a lap, Apple Pencil and fingers).
- The drawer pad also runs setup: players, scores, category, game mode and rules, then peek at the secret
  word, draw, and mark who guessed.
- Three delivery targets built from one file (`web-src/game.html`): the public website (PeerJS), the Android
  TV app (local WebSocket), and a one-computer test page.

## Capabilities and Constraints

- `web-src/game.html` is the only source; generated pages must not be edited. It starts with `<title>` and
  `<style>` and has no `<html>`/`<head>` (it is also a claude.ai artifact).
- The Android TV app works without internet, so the game must stay usable when web fonts or other remote
  assets fail to load.
- The game logic, transports and messages (`stroke`, `order`, `state`) are tested and must keep working.
- Projector hardware: JMGO N1S Infinity (Google TV). The TV app is a full-screen WebView.

## Brand Commitments

The name "Scribble Showdown". The owner said nothing else is sacred and asked for an ambitious redesign.

## Evidence on Hand

None: no testimonials, press, player counts or photos. Do not invent any.

## Product Principles

1. The drawing is the show. Nothing on the big screen competes with the live canvas.
2. Readable from the couch: anything the room needs to see works at TV distance.
3. A kid can run a round: big targets, few words, obvious next step.
4. Rules are the fun: game modes should feel like distinct challenges, not settings.

## Accessibility & Inclusion

Young readers use the drawer pad; keep labels short and plain and touch targets large.
