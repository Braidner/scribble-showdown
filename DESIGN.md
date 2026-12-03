---
name: Scribble Showdown
description: A Saturday-night TV game show for drawing and guessing in one living room.
colors:
  night: "#090d33"
  stage: "#131a58"
  stage-2: "#1d2675"
  stage-3: "#283396"
  key-lit: "#3441b0"
  line: "#3542a6"
  well: "#03051c"
  fg: "#f3f5ff"
  muted: "#b9c1f2"
  placeholder: "#8a94d6"
  gold: "#ffc63a"
  gold-2: "#ffdc7a"
  gold-pale: "#fff3c4"
  gold-deep: "#c98f00"
  gold-fg: "#241600"
  lamp-core: "#fff6d6"
  bulb-off: "#5a4a1c"
  hinge: "#0d134a"
  hot: "#cc0f44"
  hot-deep: "#b80b3c"
  hot-fg: "#ffffff"
  cyan: "#55e4ff"
  good: "#3fe394"
  bad: "#ff5c7c"
  bad-off: "#6a1b2c"
  paper: "#fdfdfb"
  paper-note: "#6b6f86"
  stage-light-cyan: "rgba(85,228,255,.16)"
  stage-light-pink: "rgba(255,61,110,.16)"
  door-teal: "#0c7766"
  door-blue: "#1a74d9"
  door-purple: "#7a33d6"
  mode-tile: "#1f2b8f"
typography:
  display:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "clamp(2.4rem, 8.5vw, 6rem)"
    fontWeight: 400
    lineHeight: 0.95
    letterSpacing: "0.01em"
  scoreboard:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "clamp(2.2rem, 5.4vw, 4.4rem)"
    fontWeight: 400
    lineHeight: 1
    fontFeature: "tnum"
  headline:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "clamp(1.8rem, 4.5vw, 4rem)"
    fontWeight: 400
    lineHeight: 1.05
    letterSpacing: "0.01em"
  headline-pad:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "clamp(1.8rem, 5vw, 2.8rem)"
    fontWeight: 400
    lineHeight: 1.05
    letterSpacing: "0.01em"
  door-heading:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "clamp(1.5rem, 2.6vw, 2rem)"
    fontWeight: 400
    lineHeight: 1.05
    letterSpacing: "0.01em"
  join-url:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "clamp(1.2rem, 3.4vw, 3.2rem)"
    fontWeight: 400
    lineHeight: 1
    letterSpacing: "0.01em"
  title-lg:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "1.4rem"
    fontWeight: 400
    lineHeight: 1.05
  title:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "1.3rem"
    fontWeight: 400
    lineHeight: 1.05
    letterSpacing: "0.01em"
  title-sm:
    fontFamily: "Bungee, 'Arial Rounded MT Bold', system-ui, sans-serif"
    fontSize: "1.15rem"
    fontWeight: 400
    lineHeight: 1.1
  lead:
    fontFamily: "'Atkinson Hyperlegible Next', 'Atkinson Hyperlegible', system-ui, -apple-system, 'Segoe UI', sans-serif"
    fontSize: "clamp(1.05rem, 2vw, 1.25rem)"
    fontWeight: 400
    lineHeight: 1.45
  overlay-lead:
    fontFamily: "'Atkinson Hyperlegible Next', 'Atkinson Hyperlegible', system-ui, -apple-system, 'Segoe UI', sans-serif"
    fontSize: "clamp(1rem, 1.8vw, 1.6rem)"
    fontWeight: 400
    lineHeight: 1.45
  body-lg:
    fontFamily: "'Atkinson Hyperlegible Next', 'Atkinson Hyperlegible', system-ui, -apple-system, 'Segoe UI', sans-serif"
    fontSize: "1.1rem"
    fontWeight: 700
    lineHeight: 1.45
  body:
    fontFamily: "'Atkinson Hyperlegible Next', 'Atkinson Hyperlegible', system-ui, -apple-system, 'Segoe UI', sans-serif"
    fontSize: "17px"
    fontWeight: 400
    lineHeight: 1.45
  label:
    fontFamily: "'Atkinson Hyperlegible Next', 'Atkinson Hyperlegible', system-ui, -apple-system, 'Segoe UI', sans-serif"
    fontSize: "0.9rem"
    fontWeight: 700
    lineHeight: 1.3
  rail-label:
    fontFamily: "'Atkinson Hyperlegible Next', 'Atkinson Hyperlegible', system-ui, -apple-system, 'Segoe UI', sans-serif"
    fontSize: "0.95rem"
    fontWeight: 800
    lineHeight: 1.3
  caption:
    fontFamily: "'Atkinson Hyperlegible Next', 'Atkinson Hyperlegible', system-ui, -apple-system, 'Segoe UI', sans-serif"
    fontSize: "0.86rem"
    fontWeight: 400
    lineHeight: 1.3
rounded:
  hairline: "2px"
  flip-tile: "0.2em"
  digit: "0.4rem"
  badge: "0.5rem"
  tile: "0.6rem"
  control: "0.7rem"
  key: "0.8rem"
  panel: "1.1rem"
  door: "1.2rem"
  marquee: "1.4rem"
  pill: "99px"
spacing:
  xs: "0.45rem"
  sm: "0.6rem"
  md: "0.9rem"
  lg: "1.1rem"
  xl: "1.4rem"
  section: "2.2rem"
  frame: "16px"
  bulb-lane: "16px"
components:
  button-primary:
    backgroundColor: "{colors.hot}"
    textColor: "{colors.hot-fg}"
    typography: "{typography.title}"
    rounded: "{rounded.pill}"
    padding: "0.7rem 1.6rem"
    height: "48px"
  button-primary-hover:
    backgroundColor: "{colors.hot-deep}"
  button:
    backgroundColor: "{colors.stage-3}"
    textColor: "{colors.fg}"
    rounded: "{rounded.key}"
    padding: "0.7rem 1.2rem"
    height: "48px"
  button-hover:
    backgroundColor: "{colors.key-lit}"
  button-ghost:
    backgroundColor: "transparent"
    textColor: "{colors.fg}"
    rounded: "{rounded.key}"
    padding: "0.7rem 1.2rem"
    height: "48px"
  chip:
    backgroundColor: "{colors.stage-3}"
    textColor: "{colors.fg}"
    rounded: "{rounded.control}"
    padding: "0.5rem 0.85rem"
    height: "44px"
  chip-on:
    backgroundColor: "{colors.gold}"
    textColor: "{colors.gold-fg}"
  segment:
    backgroundColor: "{colors.stage-2}"
    textColor: "{colors.fg}"
    rounded: "{rounded.control}"
    padding: "0.55rem 0.95rem"
    height: "46px"
  segment-on:
    backgroundColor: "{colors.gold}"
    textColor: "{colors.gold-fg}"
  mode-tile:
    backgroundColor: "{colors.mode-tile}"
    textColor: "{colors.gold}"
    rounded: "{rounded.tile}"
    padding: "1rem 0.8rem"
    height: "7.2rem"
  mode-tile-selected:
    backgroundColor: "{colors.gold}"
    textColor: "{colors.gold-fg}"
  input:
    backgroundColor: "{colors.night}"
    textColor: "{colors.fg}"
    rounded: "{rounded.control}"
    padding: "0.55rem 0.85rem"
    height: "48px"
  panel:
    backgroundColor: "{colors.stage}"
    textColor: "{colors.fg}"
    rounded: "{rounded.panel}"
    padding: "1.2rem"
  status-pill:
    backgroundColor: "{colors.night}"
    textColor: "{colors.muted}"
    rounded: "{rounded.pill}"
    padding: "0.3rem 0.85rem 0.3rem 0.65rem"
  scoreboard-clock:
    backgroundColor: "{colors.well}"
    textColor: "{colors.gold}"
    typography: "{typography.scoreboard}"
    rounded: "{rounded.key}"
    padding: "0.35rem 0.6rem 0.25rem"
  flip-tile:
    backgroundColor: "{colors.stage-3}"
    textColor: "{colors.gold}"
    rounded: "{rounded.flip-tile}"
    width: "1.25em"
    height: "1.5em"
  door:
    backgroundColor: "{colors.door-blue}"
    textColor: "{colors.hot-fg}"
    typography: "{typography.door-heading}"
    rounded: "{rounded.door}"
    padding: "1.5rem 3.4rem 1.4rem 1.4rem"
---

# Design System: Scribble Showdown

## Overview

**Creative North Star: "Saturday Night at the Studio"**

The whole game is a TV studio after dark. The ground is a deep studio-blue set, panels are raised stage risers, and gold marquee bulbs frame the two things the room should look at: the show's title and the big screen where the drawing appears. The projector is the studio's screen; the drawer pad is the host's desk, with one red buzzer per step. Everything that counts (the clock, the scores, the word blanks) is lit like a scoreboard: chunky gold digits sitting in near-black wells.

The system is dense but loud only where it matters. Surfaces are flat colour fills lifted by soft offset shadows, never bevelled. Gold means lit: titles, selections, scores, the bulbs. Hot red is reserved for the buzzer. The canvas is the only white thing on screen, so the drawing is always the brightest object in the room. The world refuses the category default of a bright cartoon party game with confetti and rounded pastel cards.

Motion belongs to the show, not the interface: bulbs flash when the word is revealed and on waiting screens, the word tiles flip over one by one, the result banner pops in. While someone is drawing, the bulbs sit dim and still. Every animation is switched off under reduced motion.

**Key Characteristics:**
- Deep studio-blue ground with three stepped stage blues for raised surfaces.
- Gold marquee bulb ring around the title and the projector canvas.
- One pill-shaped hot red buzzer per step on the pad.
- Bungee scoreboard type for titles, digits and mode names; Atkinson Hyperlegible Next for every sentence.
- Flat fills with offset-plus-blur shadows; no bevels, no glossy highlights.
- Paper-white canvas as the single brightest surface.

## Colors

A night-time studio: saturated indigo blues for the set, warm gold for anything lit, one hot red for the buzzer, and a paper-white canvas.

### Primary
- **Marquee Gold** (gold): the lit colour. Titles and panel headings, scoreboard digits, word tiles, the selected state of every chip, segment, mode tile, tool and swatch, the bulbs themselves, range and checkbox accents, the toast.
- **Lit Gold Highlight** (gold-2): the top half of a revealed flip tile only.
- **Pale Gold** (gold-pale): the inner frame of the peek card while it is held open on gold; the light end of the gold ramp.
- **Burnt Gold** (gold-deep): the hinge line across a revealed gold flip tile; the dark end of the gold ramp.
- **Gold Ink** (gold-fg): text and icons on gold fills. Gold is never paired with white text.
- **Lamp Filament** (lamp-core): the white-hot centre of a lit marquee lamp, a 2px point inside the gold body. A light source, never a surface.
- **Dead Bulb** (bulb-off): an unlit lamp; the dim bulb ring while drawing and the idle dot in status pills.

### Secondary
- **Buzzer Red** (hot): the one primary action per step (Start round, Start the clock, Someone got it, Next round) and the start of the time bar, which runs from red to gold as time drains.
- **Pressed Buzzer** (hot-deep): the buzzer's hover fill, one step darker; never a resting colour.
- **Buzzer Label White** (hot-fg): pure white for the buzzer label and the copy on the home doors, the two places a label sits on a saturated colour slab.

### Tertiary
- **Studio Cyan** (cyan): keyboard focus outline and links. A cool counter-light, never a fill.
- **Green Light** (good): the connected lamp in status pills.
- **Alarm Pink** (bad): low time on the clock and meters, the warning ring on the clock.
- **Alarm Ember** (bad-off): the off phase of the low-clock blink. The digits drop to this dim ember every other half-second, a dead bulb for the alarm; it is a blink state, never resting text.
- **Door Teal / Door Blue / Door Purple** (door-teal, door-blue, door-purple): the three entry doors on the home screen, one colour per destination (Split view, Projector screen, Drawer pad).

### Neutral
- **Studio Night** (night): the page ground, input wells, status pill wells, and the gap ring around selected swatches and tiles.
- **Stage** (stage): panels, the marquee, the projector rail.
- **Stage Riser** (stage-2): nested surfaces: rule rows, score rows, segment buttons, the start bar, tags.
- **Stage Spotlit** (stage-3): secondary keys, chips, tools, the canvas frame on the pad, the top half of an unrevealed flip tile.
- **Key Lit** (key-lit): a secondary key under the pointer, one step brighter than Stage Spotlit.
- **Flip Hinge** (hinge): the dark hinge line across an unrevealed flip tile, between Studio Night and Stage.
- **Rig Line** (line): 2px inset outlines on ghost buttons, inputs, segments, meters and the clock.
- **Scoreboard Well** (well): the near-black recess behind lit digits: the studio clock, the time bar track, the score digits.
- **Mode Board Blue** (mode-tile): unselected game-mode tiles, a step brighter than stage so the board reads as a grid of category tiles.
- **House Lights** (fg): primary text.
- **Dimmed House** (muted): secondary text, hints, field labels, the back link.
- **Field Hint** (placeholder): placeholder text in the night wells (6.5:1 on Studio Night), a step below Dimmed House.
- **Paper** (paper): the drawing canvas and nothing else.
- **Paper Note** (paper-note): the only ink set on the paper: a notice laid over the canvas (the blind-round note).

The page ground carries two faint radial glows at the top corners, 60rem by 30rem from just above the viewport: **Stage Light Cyan** (stage-light-cyan) at 15% from the left and **Stage Light Pink** (stage-light-pink) at 85%, the studio's coloured stage lights spilling onto the set. They are the only translucent colours in the palette and live only on the page ground.

### Named Rules
**The One Buzzer Rule.** Buzzer Red fills only the pill-shaped primary action, one per step. Secondary actions are blue keys or ghost outlines.

**The Gold Is Lit Rule.** Gold means on, selected, scored or titled. A selected control flips to a gold fill with Gold Ink text; nothing unselected is ever gold-filled.

**The Paper Is the Show Rule.** Paper white appears only on the canvas. No other surface is white or near-white, so the drawing stays the brightest thing in the room. Lamp Filament and Pale Gold are light points and edges on lit things, never fills.

## Typography

**Display Font:** Bungee (with Arial Rounded MT Bold, system-ui)
**Body Font:** Atkinson Hyperlegible Next (with Atkinson Hyperlegible, system-ui, -apple-system, Segoe UI)

**Character:** Bungee is the scoreboard and the marquee sign: blocky, all-caps by design, made to read from the couch. Atkinson Hyperlegible Next carries every line a child has to read, at generous size. Both faces are embedded in the file as WOFF2, so the game keeps its voice offline on the TV app.

### Hierarchy
- **Display** (Bungee 400, clamp(2.4rem, 8.5vw, 6rem), 0.95): the marquee title only, gold over house-lights white.
- **Scoreboard** (Bungee 400, clamp(2.2rem, 5.4vw, 4.4rem), 1, tabular): the studio clock; the same voice at 2.4rem on the pad clock and 1.35rem in score digits, and the overlay game code at up to 7.5rem with 0.14em tracking.
- **Headline** (Bungee 400, clamp(1.8rem, 4.5vw, 4rem), 1.05): overlay headings on the projector; the revealed word runs larger (up to 5rem).
- **Pad Headline** (headline-pad): ready and reveal headings on the pad, scaled for a tablet held at arm's length.
- **Door Heading** (door-heading): the three door names on the home screen.
- **Join URL** (join-url): the address on the projector's waiting overlay, one line, never wrapped.
- **Title Large** (title-lg): the start bar's round summary in gold.
- **Title** (Bungee 400, 1.3rem, 1.05): panel headings in gold, buzzer labels, flip-tile letters; mode names step up to 1.7rem on the projector rail.
- **Title Small** (title-sm): mode names on the game-mode tiles and the start-bar buzzer label.
- **Lead** (lead): the home lead in muted, capped near 44rem.
- **Overlay Lead** (overlay-lead): the sentence under a projector overlay heading, capped at 36ch, sized to read across a room.
- **Body Large** (body-lg): score rows and the reveal choice keys, where a name must read from the couch.
- **Body** (Atkinson 400, 17px, 1.45): every sentence.
- **Label** (Atkinson 700, 0.9rem): field labels, chips, segments, status pills (0.88rem), tags, hints (0.92rem), rule rows (0.85rem on short screens).
- **Rail Label** (rail-label): headings on the projector rail and the game-code label, in muted.
- **Caption** (caption): the one-line rule under a mode name on a game-mode tile.

### Named Rules
**The Two Voices Rule.** Bungee is for names, numbers and titles a few words long. Any full sentence, instruction or hint is Atkinson Hyperlegible Next.

**The Tabular Digits Rule.** Every changing number (clock, scores, counts) is set with tabular figures so the board never jitters.

## Layout

The body frame is 16px on every side, widened to the device safe-area insets. Spacing runs on a loose rem rhythm: 0.45 to 0.6rem inside control groups, 0.9 to 1.1rem between panels, 1.4rem between canvas and rail, 2.2rem between home sections.

- **Home:** a single centred column capped at 68rem: the bulb-ringed marquee, then the doors, then a numbered how-to list capped at 46rem. The doors sit on an auto-fit grid (minimum 15rem columns, 1.2rem column gap) whose rows come in threes: a stretching top row (at least 6.5rem), a heading row and a copy row. Each door spans the three rows as a subgrid, so its heading sits at the foot of the first band and every door's heading ends on one shared line, with the copy starting on one shared line below it. Below 760px the top row shrinks to at least 2rem.
- **Pad setup:** a two-column grid of panels (players, word), with wide panels (game mode, rules) spanning both. A sticky start bar sits at the bottom with the round summary and the buzzer. One column below 760px.
- **Pad play:** a tool rail of two 46px columns beside a 16:9 canvas sized to the viewport height. Below 640px the rail becomes a single row above the canvas.
- **Pad ready / reveal:** one centred column capped at 42rem, vertically centred.
- **Projector:** a top bar of three zones (round badge and category left, word tiles centred, clock right), the time bar under it, then a 16:9 canvas inside its bulb ring beside a 15 to 21rem rail (mode, rules, scores, status). Below 900px the rail drops under the canvas. On short screens (under 640px tall) the rail compresses and rule rows wrap inline.
- **Split view:** two iframes side by side (1.15fr / 1fr), stacked below 900px.

Touch targets are at least 44px everywhere and 56px for the buzzer at the bottom of setup and for the reveal choices.

## Elevation & Depth

Depth is flat colour fills stepped through the stage blues, lifted by soft offset-plus-blur shadows tinted with the night blue. Nothing is bevelled or glossy. Recessed things (clock, score digits, inputs, meters) sink into night or well colour with an inset outline. Selection is shown with rings, not with height.

### Shadow Vocabulary
- **Lift** (`0 10px 24px -8px rgba(2,4,24,.75), 0 2px 4px rgba(2,4,24,.5)`): panels, the marquee, doors, the tool rail, the peek card, the toast.
- **Key rest** (`0 4px 10px -3px rgba(2,4,24,.7)`): secondary keys and mode tiles at rest.
- **Key pressed** (`0 1px 3px rgba(2,4,24,.6)`): secondary keys on press, paired with a 2px drop.
- **Buzzer** (`0 10px 20px -6px rgba(2,4,24,.85), 0 3px 6px rgba(2,4,24,.5)`): the primary buzzer at rest; on press it falls to `0 3px 8px -2px rgba(2,4,24,.8)` with a 3px drop.
- **Door hover** (`inset 0 0 0 3px rgba(255,255,255,.3), 0 18px 30px -10px rgba(2,4,24,.8)`): a door rising 6px under the pointer.
- **Selected ring** (`0 0 0 3px var(--night), 0 0 0 6px var(--gold)`): selected mode tile and colour swatch: a night gap, then a gold ring.
- **Gold glow** (`0 0 0 3px rgba(255,198,58,.3)`): selected chips and tools; at 4px and 22 to 25% it is the focus treatment on text inputs and selects.
- **Scoreboard well** (`inset 0 0 0 3px var(--line), inset 0 6px 14px rgba(0,0,0,.6)`): the studio clock's recess.
- **Start bar** (`0 -10px 30px -10px rgba(2,4,24,.9)`): the sticky start bar casting upward over the scrolling desk.

### Named Rules
**The Flat Fill Rule.** Controls are a single flat fill plus an offset shadow. Gradients are reserved for the flip tile's split face and hinge line, the peek card's privacy stripes, the time bar, and the ambient stage lights on the page ground.

**The Press Down Rule.** Keys respond to a press by dropping 2 to 3px and tightening their shadow; they never glow on press.

## Shapes

Rounded but solid: corners soften every slab without turning anything into a bubble. The scale runs from small to large: hairline caps on the tool-rail separator, flip tiles in em so the corner scales with the letter, digit wells and the back link's focus shape, the round badge and the door foot, game-mode tiles and score rows, controls, keys, panels, doors, the marquee. Doors are taller-than-wide slabs with a door-radius top and a badge-radius bottom, like real doors, each with a round gold knob (0.9rem) at the right, centred on the door's height. Pills (99px) are for the buzzer, status pills, tags, meters and the toast only. Lamps, swatches and status dots are perfect circles. Flip tiles are small squarish cards split by a hinge line at the middle.

The marquee bulb ring is a 16px lane drawn 16px outside its target, its corners following the target's radius plus 16px. Lamps sit on a 16px tile repeated with `space` across the whole lane, so every lamp is whole and the gaps even out around the rounded corners. A lit lamp is about 6.5px in radius: a 2px Lamp Filament centre, a gold body to 3.2px and a 25% gold halo fading out by 6.5px; a dead lamp is a 3px Dead Bulb disc. Every ringed element (the marquee, the projector canvas) takes a 16px margin so the lane never collides with its neighbours.

## Components

### Buttons
Studio keys: solid, chunky, with a satisfying press.
- **Shape:** 0.8rem corners, 48px minimum height.
- **Primary (buzzer):** Buzzer Red pill, Buzzer Label White Bungee label with 0.03em tracking, 0.7rem by 1.6rem padding; 56px tall with Title Small type in the start bar. Hover darkens to Pressed Buzzer; press drops 3px.
- **Secondary key:** Stage Spotlit fill, House Lights text at 700. Hover lifts to Key Lit; press drops 2px. The reveal choices are 56px keys in Body Large.
- **Ghost:** transparent with a 2px Rig Line border, no shadow; hover brightens the border to muted and adds a 4% white wash.
- **Disabled:** 40% opacity, no motion.
- **Focus:** 3px Studio Cyan outline at 3px offset, on every focusable element.

### Chips
- **Style:** Stage Spotlit fill, 0.7rem corners, 44px tall, label weight 700. Player chips carry a separate remove segment divided by a 2px dark line, with an inline SVG cross.
- **State:** selected flips to a gold fill with Gold Ink and a 3px gold glow.

### Segmented choices
- **Style:** Stage Riser fill with a 2px Rig Line inset, 0.7rem corners, 46px tall. Hover moves to Stage Spotlit. Pressed flips to gold with no outline.

### Game-mode tiles (signature)
A game-board category grid. Each tile is a Mode Board Blue card, 0.6rem corners, at least 7.2rem tall, auto-filled at 11.5rem minimum. The mode name sits in gold Bungee, the one-line rule below in Atkinson at 0.86rem. Hover lifts 2px. The selected tile turns gold with Gold Ink text and the night-gap gold ring.

### Inputs / Fields
- **Style:** Studio Night well, 2px Rig Line border, 0.7rem corners, 46 to 48px tall, placeholder in Field Hint. The game-code input is set in gold Bungee at 1.45rem with 0.18em tracking, 50px tall.
- **Focus:** border turns gold, outline removed, 4px gold glow at 22 to 25%.
- **Ranges and checkboxes:** native controls tinted gold; checkboxes 22px.

### Cards / Containers
- **Corner Style:** 1.1rem.
- **Background:** Stage, with nested rows in Stage Riser.
- **Shadow Strategy:** Lift, plus a 1px 6% white inset edge.
- **Border:** none.
- **Internal Padding:** 1.2rem (1rem on the projector rail).
- **Heading:** gold Bungee title at 1.3rem.

### Navigation
- **Doors (home):** three colour slabs, one per destination (Door Teal for Split view, Door Blue for the projector, Door Purple for the pad), with a Door Heading, a short Atkinson line in Buzzer Label White capped at 30ch, a 3px 16% white inset edge, the Lift shadow and a gold knob. The right 3.4rem of every door is the knob's lane; text never enters it. Headings align to the end of their row so all three end on one line. Hover rises 6px and brightens the edge to 30%.
- **Back link:** muted Atkinson 700 with an inline SVG arrow, brightening to House Lights on hover.

### Status pill
A night pill with a 2px Rig Line inset and a lamp dot before the label: dead bulb when idle, Green Light when connected, gold blinking when waiting.

### Marquee bulb ring (signature)
Gold lamps (a Lamp Filament centre, a gold body, a faint halo) evenly spaced in a 16px lane around the title marquee and the projector canvas (see Shapes). On the title they are lit on a Stage Riser lane. Around the canvas they show as dead bulbs on a Stage lane while drawing, then light on a Stage Riser lane and flash on and off once a second when the word is revealed or an overlay (waiting, game code) covers the canvas.

### Studio clock and scoreboard
The clock is gold Bungee digits in a Scoreboard Well with a 3px Rig Line inset and an inner shadow. At low time the digits and ring turn Alarm Pink and the digits blink to Alarm Ember once a second. Under it the time bar is a 10px well track filled with a red-to-gold gradient. Score rows are Stage Riser bars with a small gold digit well at the right; the drawer's row carries a 2px gold inset ring and a gold "draws" suffix.

### Word flip tiles (signature)
One square tile per letter (1.25em by 1.5em): Stage Spotlit top, Stage Riser bottom, a Flip Hinge line across the middle (49% to 51%). Spaces are narrow gaps; punctuation shows as plain text. When the word is won, each tile flips down in sequence (90ms stagger) to a Lit Gold Highlight top, a gold bottom and a Burnt Gold hinge.

### Peek card
The secret-word card on the pad: a 1.1rem slab with diagonal stage-blue privacy stripes inside a 4px gold inset frame. Held down, it turns solid gold inside a 4px Pale Gold frame and shows the word in Gold Ink.

### Canvas
16:9, Paper white, 0.7rem corners. On the pad it sits in a 4px Stage Spotlit frame with Lift; on the projector it sits inside the bulb ring with a 16px margin and no shadow of its own. A notice laid over the canvas (the blind round) is centred in Paper Note.

## Do's and Don'ts

### Do:
- **Do** keep exactly one Buzzer Red (#cc0f44) pill per step on the pad, labelled with the next action.
- **Do** show every selection as a gold fill with Gold Ink (#241600) text, plus the night-gap gold ring on tiles and swatches.
- **Do** set titles, names, mode names and digits in Bungee, and every sentence in Atkinson Hyperlegible Next.
- **Do** sink live numbers into a Scoreboard Well (#03051c) with tabular figures.
- **Do** lift surfaces with the Lift shadow (`0 10px 24px -8px rgba(2,4,24,.75), 0 2px 4px rgba(2,4,24,.5)`) over flat fills.
- **Do** keep the canvas bulb ring dim and still while drawing; light and flash it only on reveal and waiting overlays.
- **Do** keep touch targets at least 44px, and 56px for the buzzer at the end of a step.
- **Do** keep fonts embedded so the TV app works offline.

### Don't:
- **Don't** use Buzzer Red on secondary actions, panels or decoration.
- **Don't** put a white or near-white surface on screen besides the canvas.
- **Don't** bevel controls or add glossy top highlights; depth is fill plus offset shadow.
- **Don't** set sentences or instructions in Bungee.
- **Don't** turn the screens into a cartoon party game: no confetti, no pastel bubble cards.
- **Don't** add motion to the projector while a drawing is in progress beyond the clock, the time bar and status lamps.
