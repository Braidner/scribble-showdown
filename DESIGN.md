---
name: Scribble Showdown
description: A kid's sketchbook on a projector. Warm manila graph paper, thick marker outlines, highlighters, tape and doodles.
colors:
  ground: "#f1e6cb"
  ground-2: "#e8dbbb"
  grid: "#c5d0e2"
  card: "#fffaf0"
  paper: "#fbf7ee"
  ink: "#1f2229"
  ink-2: "#4a4e57"
  placeholder: "#66635b"
  yellow: "#ffd60a"
  pink: "#ff5fa2"
  pink-hi: "#ff8cc0"
  mint: "#2fd39a"
  mint-hi: "#7fe8bf"
  sky: "#3fa9f5"
  sky-hi: "#8fd0ff"
  sky-bar: "#2b8fdc"
  orange: "#ff8c2b"
  red: "#e3342b"
  purple: "#7c5cff"
  note-yellow: "#ffe55c"
  note-pink: "#ffc2dc"
  note-blue: "#b9e1ff"
  note-green: "#b5f0d6"
  tape: "rgba(255,226,140,.82)"
typography:
  title:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "clamp(3.8rem, 12vw, 9.5rem)"
    fontWeight: 700
    lineHeight: 0.8
  game-code:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "clamp(3.8rem, 12cqw, 9rem)"
    fontWeight: 700
    lineHeight: 1
    letterSpacing: "0.12em"
  overlay:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "clamp(2.2rem, 6cqw, 5rem)"
    fontWeight: 700
    lineHeight: 0.95
  headline-pad:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "clamp(2.8rem, 8vw, 4.8rem)"
    fontWeight: 700
    lineHeight: 0.95
  word:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "clamp(2.4rem, 4vw, 4.2rem)"
    fontWeight: 700
    lineHeight: 1
  banner:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "clamp(2.4rem, 3.8vw, 3.8rem)"
    fontWeight: 700
    lineHeight: 1
  clock:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "2.6rem"
    fontWeight: 700
    lineHeight: 1
  card-heading:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "2.5rem"
    fontWeight: 700
    lineHeight: 0.95
  panel-heading:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "2.4rem"
    fontWeight: 700
    lineHeight: 0.95
  category:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "2rem"
    fontWeight: 700
    lineHeight: 1
  label-lg:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "1.9rem"
    fontWeight: 700
    lineHeight: 1
  label:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "1.6rem"
    fontWeight: 700
    lineHeight: 1
  label-sm:
    fontFamily: "Gaegu, Pangolin, 'Comic Sans MS', cursive"
    fontSize: "1.5rem"
    fontWeight: 700
    lineHeight: 1
  body-lg:
    fontFamily: "'Comic Neue', Andika, 'Comic Sans MS', system-ui, sans-serif"
    fontSize: "1.4rem"
    fontWeight: 700
    lineHeight: 1.35
  body-md:
    fontFamily: "'Comic Neue', Andika, 'Comic Sans MS', system-ui, sans-serif"
    fontSize: "1.3rem"
    fontWeight: 700
    lineHeight: 1.4
  body:
    fontFamily: "'Comic Neue', Andika, 'Comic Sans MS', system-ui, sans-serif"
    fontSize: "1.1rem"
    fontWeight: 700
    lineHeight: 1.45
  body-sm:
    fontFamily: "'Comic Neue', Andika, 'Comic Sans MS', system-ui, sans-serif"
    fontSize: "1rem"
    fontWeight: 700
    lineHeight: 1.45
  caption:
    fontFamily: "'Comic Neue', Andika, 'Comic Sans MS', system-ui, sans-serif"
    fontSize: "0.95rem"
    fontWeight: 400
    lineHeight: 1.45
  overlay-sub:
    fontFamily: "'Comic Neue', Andika, 'Comic Sans MS', system-ui, sans-serif"
    fontSize: "clamp(1rem, 2.1cqw, 1.6rem)"
    fontWeight: 700
    lineHeight: 1.4
rounded:
  wobble: "255px 18px 225px 18px / 18px 225px 18px 255px"
  wobble-2: "18px 225px 18px 255px / 255px 18px 225px 18px"
  swatch: "50%"
  scrap-sm: "5px"
  scrap: "6px"
  scrap-md: "8px"
  scrap-lg: "12px"
  scrap-xl: "14px"
spacing:
  grid: "28px"
  gutter: "16px"
  gap: "1.2rem"
---

# Design System: Scribble Showdown

## Overview

A kid's sketchbook, made for a projector. The ground is warm manila graph paper, never white, because white glares and washes out on a projector. Every part looks hand-made: thick ink outlines with wobbly corners, sticky notes in saturated colours, strips of masking tape, highlighter swipes behind key words and marker doodles in the margins. The drawing is the one clean sheet taped to the page, so it stays the brightest, calmest thing on the screen.

Both surfaces share the world. The projector screen is the open sketchbook spread (word strip, sun-ray clock, taped canvas, sticky-note rail). The iPad pad is the same sketchbook used as a control desk, with one yellow primary button per step.

## Colors

- **Ground** `#f1e6cb` with a `#c5d0e2` 28px grid and a soft warm vignette. The page.
- **Card** `#fffaf0` and **paper** `#fbf7ee` (the canvas). Warm off-white, slightly darker than pure white to cut glare.
- **Ink** `#1f2229` for outlines and text; **ink-2** `#4a4e57` for secondary text.
- **Markers:** yellow `#ffd60a` (primary action, highlighter, clock), pink `#ff5fa2` (current drawer, category highlight), red `#e3342b` (letters of the revealed word, focus ring, selected mode ring), sky `#3fa9f5` (time bar), mint, orange and purple for doodles.
- **Sticky notes:** yellow `#ffe55c` (mode), blue `#b9e1ff` (scores), green `#b5f0d6` (colours and limits), pink `#ffc2dc` (shout note).

### Named Rules

- **No white glare.** Nothing larger than a button is pure white. The canvas is the lightest surface.
- **Saturate, don't brighten.** Colour comes from strong marker hues on mid-light paper, not from light pastel washes.

## Typography

Gaegu (bold, hand-lettered) for display; Comic Neue (bold) for reading. Cyrillic falls back to Pangolin (display) and Andika (body), all inlined as woff2 so the TV app works offline. Body text is bold by default for projector legibility.

## Layout

The projector screen is a 16:9 sketchbook spread: word strip across the top with the round and category at left and the clock at right, a striped time bar, the taped canvas on the left and a sticky-note rail on the right ending in a doodle illustration, the language picker, full-screen and home links. The pad keeps the existing panel grid.

## Elevation & Depth

Paper lies flat. Depth comes from tape, slight rotations and a soft warm `--lift` shadow under notes. No hard offset shadows.

## Shapes

Wobbly "hand-cut" radii (`--wob`, `--wob2`) on every card, button and note, with 2.5 to 3.5px ink outlines.

## Components

- **Primary button:** yellow fill, ink outline, wobble radius. One per step.
- **Ghost button / link:** text with a red wavy underline.
- **Sticky note:** rail panels on the screen, entry cards on home, mode cards on the pad. Each has a strip of tape.
- **Clock:** yellow note with sun-ray doodles that wiggles in the last 10 seconds.
- **Word strip:** blanks as marker dashes; on reveal a yellow highlighter swipes across, the letters turn red and doodles pop in around the word.
- **Language picker:** pill buttons on home, a select on the pad bar and the screen rail.

## Do's and Don'ts

### Do:
- Keep the canvas the calmest area; doodles live in margins and only pop around the word on reveal.
- Test every string in Russian and German, which have the longest labels.
- Honour `prefers-reduced-motion`: animations start at their final state.

### Don't:
- Don't use white or near-white grounds, neon on dark, or game-show bulbs; that world was retired.
- Don't place doodles over the word strip or inside the drawing.
