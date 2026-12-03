# Milemark — UI Design Doc

Android v1.0 · Jetpack Compose (Material 3) · Dark-first · Covers UI only; data, detection and storage live in the product design doc.

## 1. Purpose and scope

This document defines how Milemark looks, behaves and responds on screen. It covers visual language, tokens, components, the four core screens plus the location permission disclosure, states, accessibility and motion. Reference visuals are in the UI mockup canvas (Globe, Passport, Add and Import, Review Inbox).

Out of scope: Room schema, trip detection logic, importers' parsing rules, backup format.

## 2. Design principles

1. **The globe is the product.** Everything else supports looking at where you have been. Chrome stays thin and translucent over it.
2. **One color per mode, everywhere.** A route, a feed icon, a chart segment and a legend dot for the same mode always share one color.
3. **Calm, private, free.** No upsell surfaces, no ad slots, no account prompts. Privacy statements are shown in plain words at the moment they matter.
4. **Uncertain data goes to review, never straight to the map.** Auto-detected trips always pass through the Review Inbox.
5. **Works offline at 35,000 ft.** No screen blocks on the network; the globe renders from bundled tiles.

## 3. Visual language

### 3.1 Color tokens

Base palette (from the supplied palette export):

| Token | Hex | Use |
| :-- | :-- | :-- |
| `ground` | `#1A0F12` | App background, globe ocean, text on bright fills |
| `navy` | `#102154` | Cards, bottom sheet, landmasses |
| `blue` | `#386BDB` | Primary actions, active filter, selected chips, FAB |
| `orange` | `#FF8920` | Train routes, attention badge, selected train state |
| `green` | `#5DE398` | Road routes, success, enabled toggles |

Derived tints (keep in the theme file, not ad hoc):

| Token | Hex | Use |
| :-- | :-- | :-- |
| `navy-deep` | `#0B183F` | Inputs, inset panels, route preview well |
| `navy-raised` | `#1E3585` | Passport cover gradient start |
| `line` | `#26397A` | Card borders, dividers on navy |
| `line-strong` | `#34488F` | Input and chip borders |
| `text` | `#E8ECF4` | Primary text |
| `text-muted` | `#9AA8D0` | Secondary text, labels |
| `flight-tint` | `#5B8DF5` | Flight routes and flight text (see 3.2) |
| `ferry` | `#CFD8F0` | Ferry routes (dashed) |

### 3.2 Transit mode colors

| Mode | Color | Line style |
| :-- | :-- | :-- |
| Flight | `#5B8DF5` | Solid great-circle arc with soft glow, lifted off the surface |
| Train | `#FF8920` | Solid, follows station-to-station or recorded track |
| Car and Bus | `#5DE398` | Solid, follows recorded GPS path |
| Ferry | `#CFD8F0` | Dashed (5 on, 5 off) |

The base blue `#386BDB` is too dim for thin arcs and small text on `ground` (about 3.9:1), so flights use the lighter tint. Blue fills with white text pass (about 5:1). Ferry is told apart by its dash pattern as well as its color, so mode never relies on hue alone.

### 3.3 Typography

Inter, with system sans as fallback.

| Role | Size / weight |
| :-- | :-- |
| Display (passport name) | 28 / 700 |
| Stat value | 22–24 / 700 |
| Screen title | 17 / 600 |
| Body and row title | 14–16 / 600 for titles, 400 for body |
| Caption | 12 / 400, `text-muted` |
| Overline label | 11 / 600, uppercase, 0.08em tracking, `text-muted` |

Numbers use tabular figures in stats and distances so counters do not jitter when they update.

### 3.4 Shape, spacing, elevation

- 8 dp base grid; screen gutters 16 dp.
- Radii: cards 16, sheets 24 top corners, inputs 12, chips and pills fully round, passport cover 20.
- Elevation is expressed with borders and tonal steps (`ground` → `navy` → `navy-raised`), not heavy shadows. The only glow is on the FAB and flight arcs.
- Minimum touch target 44 dp.

### 3.5 Iconography

Stroke icons, 2 dp stroke, round caps and joins, 18–24 dp. Mode icons: plane, train, car, bus, ferry. Each sits in a 36–40 dp circle filled with its mode color at about 15% opacity, icon in the full mode color.

## 4. Core components

- **Filter pill:** segmented capsule on `navy`, active segment filled `blue` with white text. Segments: All Time, then years descending.
- **Mode chips:** outlined capsules, border and text in the mode color at 40% and 100%. Selected state fills the chip.
- **Pending badge:** `orange` capsule with `ground` text, for example "2 New Trips". Hidden at zero.
- **Stat block:** value over overline label.
- **Trip row:** mode circle, route title (origin → destination), caption with date and duration, distance at the right.
- **Card:** `navy` fill, 1 dp `line` border, 16 dp radius.
- **Input field:** `navy-deep` fill, `line-strong` border, 12 dp radius, 44 dp minimum height. Real labels for accessibility; placeholder text is never the only label.
- **Primary button:** `blue` fill, white text, 48 dp high, 14 dp radius. **Secondary:** `line` fill, `text` color.
- **Segmented control:** inset on `navy-deep`; the selected segment takes the mode color with `ground` text.
- **Toggle:** 44×26 track, `green` when on, `ground` thumb.
- **FAB:** 56 dp circle, `blue`, white plus, soft blue glow. Opens the Add and Import hub.

## 5. Screens

### 5.1 Globe (home)

Full-bleed 3D globe: ocean `ground`, land `navy`, borders `line`, thin atmospheric rim glow in `blue`.

- **Top bar (over the globe):** passport button at the left (44 dp circle), filter pill in the middle, pending badge at the right. A row of four mode toggle chips sits below.
- **Routes:** drawn per section 3.2. Endpoints get small `text`-colored nodes. Tapping a route highlights it, dims the others to 30%, and expands the sheet to that leg's detail.
- **Bottom sheet (draggable, three detents):**
  - *Collapsed:* drag handle and three lifetime counters (Countries, Kilometres, Legs).
  - *Half:* counters, search field, first rows of the Trip Feed.
  - *Full:* feed grouped by trip, then by year; search and grouping controls pinned.
- **FAB:** floats above the sheet, right aligned, follows the sheet's top edge.
- **Globe interaction:** one-finger rotate with inertia, pinch zoom, double-tap to zoom in. Idle for 10 seconds starts a very slow auto-rotate that stops on touch.

### 5.2 Travel Passport

Scrolling column under a back arrow and title.

1. **Cover card:** gradient from `navy-raised` to `navy`, overline "Passport", alias in display size, home base, headline pair (countries unlocked, total distance) in `flight-tint`.
2. **Totals grid (2×2):** time in transit, legs completed, furthest single journey, yearly streak.
3. **Mode breakdown:** one stacked horizontal bar, proportional, 2 dp gaps between segments, legend beneath. A toggle switches between distance and hours.
4. **Top places:** top five cities and airports as trip-style rows with visit counts.
5. **Records pair:** most visited country, longest continuous trip.
6. **Share card button:** full-width primary. Opens a preview sheet with a 9:16 or 4:5 choice, a rendered globe snapshot and the top four stats, then hands off through the system share sheet.

### 5.3 Add and Import hub

Opened from the FAB as a full screen with a back arrow.

- **Manual entry:** mode chips (Flight, Train, Car, Bus, Ferry, Other); origin and destination fields with a swap button, both searching the offline place database as you type; departure and arrival date-time fields; carrier, vehicle model and seat fields. A live readout shows the calculated distance and its method (great circle for flights, estimated or routed for ground and sea). Primary button: Save to Passport.
- **Import list:** Google Takeout or Timeline, GPX KML GeoJSON, Photo scan, Backup and restore. Each is a card with a leading icon and a one-line explanation. Importers that find several items open a preview checklist before anything is saved.
- **Validation:** inline, below the field, in `orange` with an icon. Arrival before departure and unresolved places block save; a very long implied speed shows a soft warning only.

### 5.4 Review Inbox

- **Header:** title, pending count, one-line reminder that only journeys over 30 km are detected on this device.
- **Expanded card (first pending trip):** mode circle, route title, date, time range, distance; a route preview on `navy-deep`; the mode confirmation control with a hint line explaining the suggestion (for example average speed); Discard (secondary) and Save to Passport (primary).
- **Collapsed cards:** remaining pending trips with a Review action. Tapping one expands it and collapses the other.
- **Footer card:** automatic detection toggle with the privacy line "Your location history never leaves this device."
- **Undo:** Discard shows a snackbar with Undo for 8 seconds before the trip is removed.

### 5.5 Location permission disclosure

Shown before the system permission prompts, once, and reachable again from Settings.

- Title, a short plain-language explanation, and two statements set in large type: location history never leaves the device, and only journeys over 30 km are recorded.
- Primary button continues to the system prompts; a secondary "Not now" leaves detection off and does not nag. Manual entry and imports work fully without it.

### 5.6 Settings (outline)

Units (km or mi), home base, detection master pause, notification behavior while recording, export and restore shortcuts, About and licenses. No account, billing or sync rows exist.

## 6. States

| Surface | Empty | Loading | Error |
| :-- | :-- | :-- | :-- |
| Globe | Plain globe, sheet shows "Add your first journey" with the FAB highlighted | Tiles from the bundled file appear instantly | Online tiles fail silently; bundled low-zoom map remains |
| Trip Feed | Short illustration-free message and an Add button | Row skeletons on `navy` | Retry row |
| Passport | Cover card with zeros, other modules hidden until data exists | Skeleton blocks | Not applicable (local data) |
| Review Inbox | "Nothing to review" with the detection status | None | Not applicable |
| Importers | Pick file prompt | Progress with count of items found | Plain explanation of what could not be read, with the first failing item named |

## 7. Motion

- Sheet detents settle with a short spring; globe rotation uses inertia decay.
- Newly saved routes draw themselves along their path in about 600 ms, then stay static.
- Counters on the Passport count up once per screen open, 400 ms.
- All motion respects the system reduce-motion setting: routes appear instantly, counters show final values, auto-rotate stays off.

## 8. Accessibility

- Text contrast at least 4.5:1 (3:1 for 24 sp and larger). `text-muted` on `navy` and `ground` meets this.
- Mode is encoded by color, icon and line style together.
- Every icon-only button has a content description; the globe has a text summary of lifetime stats and offers the Trip Feed as the accessible equivalent of the visual map.
- Touch targets 44 dp or larger; dynamic type up to 200% without clipped layouts (rows wrap, counters stack).
- All actions are reachable without drag gestures: the sheet detents also have a button.

## 9. Share card

Two formats, 1080×1920 and 1080×1350, `ground` background, globe snapshot with all routes in mode colors, top four stats in stat-block style, small wordmark. No ads, no watermark requirement. Rendered off-screen from the same Compose tree as the screen, so the colors always match.

## 10. Open questions

1. Ferry color: keep the pale dashed line, or introduce a sixth palette color for a stronger distinction?
2. Bottom navigation or the current passport-button-on-the-globe pattern for reaching Passport and Settings?
3. Light theme in v1, or dark only until after launch?
4. Whether the earlier UI.md palette (`#121113`, `#6096BA`, `#A3CEF1`, `#FDCA40`) is retired in favor of the palette in section 3.1.
