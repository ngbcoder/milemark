# Milemark — Todo

Product: Android v1.0 multi-modal travel passport + 3D globe. Always free, ad-free, local-first, account-free.
Source docs: `design.md` (product/tech), `ui.md` (UI only).

Status legend: `[ ]` not started · `[~]` in progress · `[x]` done

---

## Milestone 0 — Project Scaffolding

- [ ] **0.1 Repository**
  - [ ] 0.1.1 Initialize git repo (if not present)
  - [ ] 0.1.2 Create `.gitignore` (Android/Gradle/Kotlin)
  - [ ] 0.1.3 Initial commit: design docs + Todo.md
- [ ] **0.2 Gradle project**
  - [ ] 0.2.1 Root `settings.gradle.kts` + `build.gradle.kts`
  - [ ] 0.2.2 Version catalog (`libs.versions.toml`)
  - [ ] 0.2.3 App module, Kotlin, Compose, Material 3
  - [ ] 0.2.4 Debug/release build types, signing config stub
- [ ] **0.3 Design tokens (ui.md §3)**
  - [ ] 0.3.1 Color tokens: `ground`, `navy`, `blue`, `orange`, `green` + derived tints
  - [ ] 0.3.2 Transit mode colors + line styles (flight/train/car-bus/ferry)
  - [ ] 0.3.3 Typography scale (Inter, tabular figures for stats)
  - [ ] 0.3.4 Shape/spacing tokens (8 dp grid, radii, 44 dp touch targets)
  - [ ] 0.3.5 Stroke icon set (plane, train, car, bus, ferry) in 36–40 dp mode circles
- [ ] **0.4 Core component library (ui.md §4)**
  - [ ] 0.4.1 Filter pill (segmented capsule)
  - [ ] 0.4.2 Mode chips (selected/unselected)
  - [ ] 0.4.3 Pending badge (hidden at zero)
  - [ ] 0.4.4 Stat block (value over overline label)
  - [ ] 0.4.5 Trip row (mode circle, route, caption, distance)
  - [ ] 0.4.6 Card, input field, primary/secondary buttons
  - [ ] 0.4.7 Segmented control, toggle, FAB
- [ ] **0.5 Navigation shell**
  - [ ] 0.5.1 Single-activity Compose host
  - [ ] 0.5.2 Navigation graph: Globe, Passport, Add & Import, Review Inbox, Settings
  - [ ] 0.5.3 Placeholder screens for each destination
  - [ ] 0.5.4 Dark-first theme wired; light theme decision pending (see Open Decisions)

---

## Milestone 1 — Core Data & Offline Lookup (design.md §6 M1)

- [ ] **1.1 Room database**
  - [ ] 1.1.1 `trips` table + entity/DAO
  - [ ] 1.1.2 `trip_legs` table + entity/DAO (mode, source, status, coords, timestamps, polyline…)
  - [ ] 1.1.3 `visited_places` table + entity/DAO
  - [ ] 1.1.4 Database migrations strategy + seed hooks
  - [ ] 1.1.5 Repository layer over DAOs
- [ ] **1.2 Bundled offline geo database**
  - [ ] 1.2.1 Source OurAirports + GeoNames data, build pre-indexed SQLite asset (~15 MB)
  - [ ] 1.2.2 Copy-from-assets strategy (no app-startup copy regression)
  - [ ] 1.2.3 Read-only query helper (search, reverse lookup, country polygons)
  - [ ] 1.2.4 Airports/stations/cities autocomplete index
- [ ] **1.3 Distance & geometry utilities**
  - [ ] 1.3.1 Haversine great-circle distance
  - [ ] 1.3.2 Estimated/routed distance fallback for ground & sea
  - [ ] 1.3.3 Google Encoded Polyline encode/decode
  - [ ] 1.3.4 Ramer–Douglas–Peucker simplification (25 m tolerance)
- [ ] **1.4 Quick Manual Entry flow (design.md §3.3.1 / ui.md §5.3)**
  - [ ] 1.4.1 Mode chips selection (Flight/Train/Car/Bus/Ferry/Other)
  - [ ] 1.4.2 Origin & destination fields with offline autocomplete + swap button
  - [ ] 1.4.3 Departure/arrival date-time pickers
  - [ ] 1.4.4 Optional metadata fields (carrier, vehicle, seat, notes)
  - [ ] 1.4.5 Live distance readout + calculation method label
  - [ ] 1.4.6 Validation: inline orange errors, arrival-before-departure, unresolved places block save, soft speed warning
  - [ ] 1.4.7 Save to Passport → persists `trip_legs` row (`source=MANUAL`, `status=CONFIRMED`)
- [ ] **1.5 Data layer verification**
  - [ ] 1.5.1 Unit tests: DAO round-trips, distance math, polyline codec, RDP
  - [ ] 1.5.2 Manual entry smoke test on emulator

---

## Milestone 2 — 3D Dark-Mode Globe (design.md §6 M2)

- [ ] **2.1 MapLibre integration**
  - [ ] 2.1.1 Add MapLibre Native for Android dependency
  - [ ] 2.1.2 `GLSurfaceView`/Compose interop host on Globe screen
  - [ ] 2.1.3 3D globe projection enabled
  - [ ] 2.1.4 Custom dark style JSON (ocean `#080B12`/`ground`, land `navy`, borders `line`, atmospheric rim glow in `blue`)
- [ ] **2.2 Offline tiles**
  - [ ] 2.2.1 Bundle low-zoom world PMTiles in APK
  - [ ] 2.2.2 OpenFreeMap online source with silent fallback to bundled tiles
  - [ ] 2.2.3 Verify airplane-mode rendering at altitude (zero network)
- [ ] **2.3 Route rendering (ui.md §3.2)**
  - [ ] 2.3.1 Great-circle arc interpolation for flights (solid, lifted off surface, soft glow)
  - [ ] 2.3.2 Train polylines (solid `orange`)
  - [ ] 2.3.3 Car/Bus polylines from recorded GPS path (solid `green`)
  - [ ] 2.3.4 Ferry dashed paths (5 on / 5 off, `ferry`)
  - [ ] 2.3.5 Endpoint nodes in `text` color
  - [ ] 2.3.6 Route draw-in animation (~600 ms), respecting reduce-motion
- [ ] **2.4 Route interaction**
  - [ ] 2.4.1 Tap route → highlight, dim others to 30%, expand sheet to leg detail
  - [ ] 2.4.2 One-finger rotate with inertia, pinch zoom, double-tap zoom
  - [ ] 2.4.3 Idle 10 s slow auto-rotate, stops on touch; disabled under reduce-motion
- [ ] **2.5 Globe chrome (ui.md §5.1)**
  - [ ] 2.5.1 Top bar: passport button (left), filter pill (center), pending badge (right)
  - [ ] 2.5.2 Mode toggle chip row (4 chips) under top bar
  - [ ] 2.5.3 Year & mode filtering applied to rendered routes
  - [ ] 2.5.4 Draggable bottom sheet, 3 detents with spring settle
  - [ ] 2.5.5 Collapsed: lifetime counters (Countries, Kilometres, Legs)
  - [ ] 2.5.6 Half: counters + search + first Trip Feed rows
  - [ ] 2.5.7 Full: feed grouped by trip then year, pinned search/grouping controls
  - [ ] 2.5.8 FAB follows sheet top edge, right aligned
  - [ ] 2.5.9 Sheet detents reachable via button (no drag-only access)
- [ ] **2.6 Trip Feed**
  - [ ] 2.6.1 Feed list backed by repository data
  - [ ] 2.6.2 Search filtering
  - [ ] 2.6.3 States: empty ("Add your first journey"), loading skeletons, error retry (ui.md §6)
-- [ ] **2.7 Globe verification**
  - [ ] 2.7.1 Render sample legs across all modes on emulator
  - [ ] 2.7.2 Offline/airplane-mode check

---

## Milestone 3 — Passport Stats & Importers (design.md §6 M3)

- [ ] **3.1 Aggregation engine**
  - [ ] 3.1.1 Lifetime totals: distance, transit time, legs, furthest journey
  - [ ] 3.1.2 Mode breakdown (distance + hours) for stacked bar
  - [ ] 3.1.3 Top cities/airports, most visited country, longest continuous trip, yearly streak
  - [ ] 3.1.4 Countries/territories unlocked count
  - [ ] 3.1.5 `visited_places` maintenance on leg save/delete
- [ ] **3.2 Travel Passport screen (ui.md §5.2)**
  - [ ] 3.2.1 Cover card: gradient `navy-raised`→`navy`, alias, home base, headline pair in `flight-tint`
  - [ ] 3.2.2 2×2 totals grid (time in transit, legs, furthest journey, yearly streak)
  - [ ] 3.2.3 Mode breakdown stacked bar + distance/hours toggle + legend
  - [ ] 3.2.4 Top places rows (cities + airports) with visit counts
  - [ ] 3.2.5 Records pair (most visited country, longest trip)
  - [ ] 3.2.6 Count-up animation on open (400 ms, reduce-motion aware)
  - [ ] 3.2.7 Empty state: cover with zeros, other modules hidden
- [ ] **3.3 Share card generator (ui.md §9)**
  - [ ] 3.3.1 Off-screen Compose render of globe snapshot + top 4 stats
  - [ ] 3.3.2 9:16 (1080×1920) and 4:5 (1080×1350) formats
  - [ ] 3.3.3 Preview sheet with format choice
  - [ ] 3.3.4 Export bitmap + `Intent.ACTION_SEND` handoff
- [ ] **3.4 GPX / KML / GeoJSON importer**
  - [ ] 3.4.1 File picker via `ActivityResultContracts.OpenDocument`
  - [ ] 3.4.2 Parsers for GPX, KML, GeoJSON tracks
  - [ ] 3.4.3 RDP simplification before encode
  - [ ] 3.4.4 Preview checklist before save
  - [ ] 3.4.5 Error state: name first failing item
- [ ] **3.5 Google Takeout / Timeline importer**
  - [ ] 3.5.1 Parse `Semantic Location History` / `Records.json` activity segments
  - [ ] 3.5.2 Map `FLYING`, `IN_TRAIN`, `IN_PASSENGER_VEHICLE`, `IN_FERRY` to modes
  - [ ] 3.5.3 Segment → leg boundary detection (origin/dest resolution via offline DB)
  - [ ] 3.5.4 Preview checklist before save
- [ ] **3.6 Photo EXIF scanner**
  - [ ] 3.6.1 Photo Picker selection + EXIF timestamp/GPS read
  - [ ] 3.6.2 Out-of-town cluster detection → suggested historical trips
  - [ ] 3.6.3 Preview checklist before save
- [ ] **3.7 Backup / restore**
  - [ ] 3.7.1 Full DB → portable `.json` export
  - [ ] 3.7.2 Import with validation + overwrite/merge decision
  - [ ] 3.7.3 Round-trip test (export → wipe → restore → verify)
- [ ] **3.8 Stats verification**
  - [ ] 3.8.1 Seeded dataset produces correct totals in unit tests
  - [ ] 3.8.2 Each importer exercised with a real sample file

---

## Milestone 4 — Background Trip Detection (design.md §6 M4)

- [ ] **4.1 Permission disclosure (ui.md §5.5)**
  - [ ] 4.1.1 Disclosure screen shown once before system prompts
  - [ ] 4.1.2 Plain-language statements (history never leaves device, 30 km minimum)
  - [ ] 4.1.3 "Not now" → detection stays off, no nagging; re-entry from Settings
  - [ ] 4.1.4 System `ACCESS_FINE_LOCATION` then `ACCESS_BACKGROUND_LOCATION` prompts
- [ ] **4.2 Detection state machine (design.md §3.4)**
  - [ ] 4.2.1 Idle: `ActivityRecognitionClient` passive `IN_VEHICLE` listener
  - [ ] 4.2.2 Candidate: >10 min in vehicle + >15 km displacement → active tracking
  - [ ] 4.2.3 Active: `FusedLocationProviderClient` at 60 s intervals via foreground service
  - [ ] 4.2.4 Finalize: STILL/WALKING >30 min → verify distance ≥30 km
  - [ ] 4.2.5 Flight classification: >350 km/h or GPS gap ending near known airport → `FLIGHT` great-circle arc
  - [ ] 4.2.6 Offline reverse-geocode origin/destination → insert as `PENDING_REVIEW`
- [ ] **4.3 Foreground service & compliance**
  - [ ] 4.3.1 Low-priority persistent notification while recording
  - [ ] 4.3.2 Master pause toggle in Settings
  - [ ] 4.3.3 OEM battery-killer resilience spot checks
- [ ] **4.4 Review Inbox (ui.md §5.4)**
  - [ ] 4.4.1 Header: title, pending count, 30 km reminder line
  - [ ] 4.4.2 Expanded first pending card: mode circle, route, times, distance, route preview well
  - [ ] 4.4.3 Mode confirmation control + suggestion hint (e.g. average speed)
  - [ ] 4.4.4 Discard (secondary) with 8 s undo snackbar; Save to Passport (primary)
  - [ ] 4.4.5 Collapsed cards for remaining trips, one expanded at a time
  - [ ] 4.4.6 Footer card: detection toggle + privacy line
  - [ ] 4.4.7 Empty state: "Nothing to review" + detection status
  - [ ] 4.4.8 Pending badge on globe syncs with inbox count
- [ ] **4.5 Settings (ui.md §5.6)**
  - [ ] 4.5.1 Units (km/mi)
  - [ ] 4.5.2 Home base
  - [ ] 4.5.3 Detection master pause + notification behavior
  - [ ] 4.5.4 Export/restore shortcuts
  - [ ] 4.5.5 About + open-source licenses
  - [ ] 4.5.6 Confirm no account/billing/sync rows exist
- [ ] **4.6 Detection verification**
  - [ ] 4.6.1 Simulated drive produces one reviewable trip ≥30 km
  - [ ] 4.6.2 Short commute (<30 km) is ignored
  - [ ] 4.6.3 Battery impact spot check over a day

---

## Milestone 5 — Polish, Accessibility & Release (ui.md §7–§8)

- [ ] **5.1 Motion**
  - [ ] 5.1.1 Sheet spring settle + globe inertia decay tuning
  - [ ] 5.1.2 Route draw-in 600 ms; passport count-up 400 ms
  - [ ] 5.1.3 Reduce-motion: instant routes, final-value counters, auto-rotate off
- [ ] **5.2 Accessibility**
  - [ ] 5.2.1 Contrast audit ≥4.5:1 (≥3:1 for ≥24 sp)
  - [ ] 5.2.2 Content descriptions on all icon-only buttons
  - [ ] 5.2.3 Globe text summary + Trip Feed as accessible equivalent
  - [ ] 5.2.4 Dynamic type up to 200% without clipping
  - [ ] 5.2.5 All actions reachable without drag gestures
- [ ] **5.3 State coverage**
  - [ ] 5.3.1 Empty/loading/error states per ui.md §6 on every surface
  - [ ] 5.3.2 Importer failure messages name the failing item
- [ ] **5.4 Release**
  - [ ] 5.4.1 Release signing + min/target SDK finalized
  - [ ] 5.4.2 Proguard/R8 rules verified (Room, MapLibre)
  - [ ] 5.4.3 Licenses page lists every bundled asset/library
  - [ ] 5.4.4 Final pass: no telemetry, no ads, no login, no paywall surfaces
  - [ ] 5.4.5 Tag v1.0.0

---

## Open Decisions (from ui.md §10 — ask before assuming)

1. Ferry color: keep pale dashed `#CFD8F0`, or add a sixth palette color?
2. Navigation: passport-button-on-globe (current) vs bottom navigation?
3. Light theme in v1, or dark only?
4. Retire earlier palette (`#121113`, `#6096BA`, `#A3CEF1`, `#FDCA40`) in favor of ui.md §3.1?
5. `design.md` route colors differ from `ui.md` mode colors — confirm ui.md is authoritative for UI.
