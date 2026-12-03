# Milemark — Todo

Product: Android v1.0 multi-modal travel passport + 3D globe. Always free, ad-free, local-first, account-free.

Source docs: `design.md` (product/tech) · `ui.md` (UI only) · `AGENTS.md` (working rules).
This file is the single task tracker; `todo.md` is a symlink to it.

Status legend: `[ ]` not started · `[~]` in progress · `[x]` done
Task format: one action per checkbox, with an inline `_done when …_` check.
Commit one task at a time; push when the last task of a sub-milestone is done.

## At a glance

| Milestone | Sub-milestones |
| :-- | :-- |
| M0 — Project scaffolding | 0.1–0.12 |
| M1 — Core data & offline lookup | 1.1–1.13 |
| M2 — 3D dark-mode globe | 2.1–2.12 |
| M3 — Passport stats & importers | 3.1–3.9 |
| M4 — Background trip detection | 4.1–4.6 |
| M5 — Polish, accessibility & release | 5.1–5.4 |

Open decisions that block work are listed at the bottom and referenced by task.

---

## Milestone 0 — Project Scaffolding

### 0.1 Repository & docs baseline
- [x] 0.1.1 Initialize git repository — _done: `main` tracks `origin/main`_
- [x] 0.1.2 Add Android/Gradle/Kotlin `.gitignore` — _done: build outputs, keystores and IDE files ignored_
- [x] 0.1.3 Commit design docs and initial Todo — _done: initial commit pushed_
- [x] 0.1.4 Add `AGENTS.md` working rules — _done: ask-first, commit/push cadence, Todo upkeep_
- [x] 0.1.5 Track the `todo.md` symlink — _done: lowercase alias points at `Todo.md`_
- [x] 0.1.6 Verify GitHub remote and push — _done: `gh` authenticated, `git push --dry-run` clean_
- [x] 0.1.7 Restructure `Todo.md` into granular milestones — _done: three levels, one action per task_
- [x] 0.1.8 Resolve every Open Decision with the user — _done: eight decisions plus the onboarding shape recorded below_

### 0.2 Gradle project
- [x] 0.2.1 Add Gradle wrapper pinned to 9.9.0 — _done: AGP 9.5 needs Gradle ≥9.6, and JDK 25 rules out 8.x_
- [x] 0.2.2 Add `settings.gradle.kts` with `pluginManagement` and `dependencyResolutionManagement` — _done: repositories centralized, project repos forbidden_
- [x] 0.2.3 Declare `include(":app")` in settings — _done: `:app` resolves to `/home/hoid/lp/passport/app`_
- [x] 0.2.4 Add root `build.gradle.kts` declaring plugin aliases with `apply false` — _done when `./gradlew help` succeeds_
- [x] 0.2.5 Create `gradle/libs.versions.toml` with AGP, Kotlin, KSP, Compose BOM, Room, Navigation, DataStore and MapLibre — _done: catalog parses and pins the toolchain_
- [x] 0.2.6 Add `gradle.properties` with AndroidX, Kotlin style and JVM args — _done when the build reads them_
- [x] 0.2.7 Add `local.properties` template and confirm it stays ignored — _done when `git status` stays clean_
- [x] 0.2.8 Verify `./gradlew help` on a clean checkout — _done when the wrapper downloads and exits 0_

### 0.3 App module & build config
- [x] 0.3.1 Create `app/build.gradle.kts` with `com.android.application` — _done when Gradle configures the module_
- [x] 0.3.2 Apply Kotlin Android and Compose compiler plugins — _done when Kotlin and Compose tasks appear_
- [x] 0.3.3 Set `namespace` to `org.hoid.milemark` — _done when the module configures_
- [x] 0.3.4 Set `applicationId` to `org.hoid.milemark` — _done when the debug APK installs_
- [x] 0.3.5 Set `compileSdk` to the latest stable API — _done when configuration resolves_
- [x] 0.3.6 Set `minSdk` to 26 (Android 8.0) — _done when configuration resolves_
- [x] 0.3.7 Set `targetSdk` to the latest stable API — _done when configuration resolves_
- [x] 0.3.8 Enable the Compose build feature and set JVM target 17 — _done when Kotlin compiles_
- [x] 0.3.9 Add Compose BOM, Material 3, activity-compose and lifecycle-runtime-compose — _done when imports resolve_
- [x] 0.3.10 Add `AndroidManifest.xml` with the launcher activity — _done when the manifest merges_
- [x] 0.3.11 Add `MainActivity` with empty Compose content — _done when the app launches_
- [x] 0.3.12 Add an adaptive launcher icon placeholder — _done when the icon shows on the launcher_
- [x] 0.3.13 Define debug and release build types — _done when both variants configure_
- [x] 0.3.14 Add a signing config stub reading `keystore.properties` when present — _done when release configures without secrets_
- [x] 0.3.15 Ignore `keystore.properties` and signing material — _done when `git status` stays clean_
- [x] 0.3.16 Verify `./gradlew :app:assembleDebug` — _done when a debug APK is produced_

### 0.4 Color tokens (ui.md §3.1–3.2)
- [ ] 0.4.1 Add base tokens `ground`, `navy`, `blue`, `orange`, `green` from `ui.md §3.1`, retiring the old palette — _done when `Color.kt` compiles and no old hex remains_
- [ ] 0.4.2 Add derived tints `navy-deep`, `navy-raised`, `line`, `line-strong`, `text`, `text-muted`, `flight-tint`, `ferry` — _done when all tokens are defined once_
- [ ] 0.4.3 Build the dark Material 3 `ColorScheme` from tokens — _done when `MaterialTheme` uses it_
- [ ] 0.4.4 Add transit-mode → color mapping for flight, train, car, bus, ferry, other — _done when all six resolve_
- [ ] 0.4.5 Add mode line-style metadata (solid, dashed 5-on/5-off, lift, glow) — _done when every mode maps to a color and style_
- [ ] 0.4.6 Add semantic aliases (primary, success, attention) — _done when the theme uses them_
- [ ] 0.4.7 Finalize the ferry color as pale dashed `#CFD8F0`, with no sixth color — _done when the token and dash metadata match_
- [ ] 0.4.8 Confirm v1 is dark-only — _done when no light color scheme is referenced_
- [ ] 0.4.9 Confirm `ui.md` is authoritative for UI colors and retire the old palette — _done when `design.md` points at `ui.md §3.2`_

### 0.5 Typography, shape, spacing (ui.md §3.3–3.4)
- [ ] 0.5.1 Bundle Inter (variable or static weights) — _done when the font loads in Compose_
- [ ] 0.5.2 Create `Type.kt` roles: display 28/700, stat 22–24/700, title 17/600, body 14–16, caption 12/400, overline 11/600 — _done when a preview renders each role_
- [ ] 0.5.3 Enable tabular figures for stat and distance styles — _done when digits stop jittering_
- [ ] 0.5.4 Create `Shape.kt`: card 16, sheet top 24, input 12, pill full, cover 20 — _done when applied by components_
- [ ] 0.5.5 Create spacing tokens: 8 dp grid, 16 dp gutters, 44 dp touch target — _done when used by components_
- [ ] 0.5.6 Wire typography and shapes into the app theme — _done when previews pick them up_
- [ ] 0.5.7 Verify text contrast ≥4.5:1 on navy and ground — _done when the audit passes_

### 0.6 Mode icons (ui.md §3.5)
- [ ] 0.6.1 Add the plane stroke icon — _done when it renders at 2 dp_
- [ ] 0.6.2 Add the train stroke icon — _done when it renders at 2 dp_
- [ ] 0.6.3 Add the car stroke icon — _done when it renders at 2 dp_
- [ ] 0.6.4 Add the bus stroke icon — _done when it renders at 2 dp_
- [ ] 0.6.5 Add the ferry stroke icon — _done when it renders at 2 dp_
- [ ] 0.6.6 Add the other/fallback icon — _done when it renders_
- [ ] 0.6.7 Build `ModeCircle` (36–40 dp, 15% tint fill, full-color icon) — _done when all six modes render_
- [ ] 0.6.8 Add content descriptions for mode icons — _done when TalkBack announces the mode_

### 0.7 Components: selection & status (ui.md §4)
- [ ] 0.7.1 Build `FilterPill` segmented capsule on navy — _done when segments render_
- [ ] 0.7.2 Add the active segment style (blue fill, white text) — _done when selection is visible_
- [ ] 0.7.3 Build `ModeChip` unselected (40% border and text) — _done when it renders_
- [ ] 0.7.4 Build `ModeChip` selected (filled) — _done when it toggles cleanly_
- [ ] 0.7.5 Build `PendingBadge` orange capsule with ground text — _done when a count renders_
- [ ] 0.7.6 Hide `PendingBadge` at zero — _done when no space is reserved_
- [ ] 0.7.7 Add dark-theme previews for pill, chips and badge — _done when they render_

### 0.8 Components: data display (ui.md §4)
- [ ] 0.8.1 Build `StatBlock` value over overline — _done when it renders_
- [ ] 0.8.2 Use tabular figures in `StatBlock` values — _done when digits stop jittering_
- [ ] 0.8.3 Build `TripRow` mode circle and route title — _done when it renders_
- [ ] 0.8.4 Add caption (date, duration) and right-aligned distance to `TripRow` — _done when long captions ellipsize_
- [ ] 0.8.5 Check `TripRow` at 200% font scale — _done when nothing clips_
- [ ] 0.8.6 Build `Card` (navy fill, line border, 16 radius) — _done when used by the trip row_
- [ ] 0.8.7 Add previews for stat, row and card — _done when they render in dark theme_

### 0.9 Components: inputs & actions (ui.md §4)
- [ ] 0.9.1 Build `MilemarkTextField` (navy-deep, line-strong, 12 radius, 44 min height, real label) — _done when focus and error states render_
- [ ] 0.9.2 Add inline error below a field in orange with an icon — _done when the error state renders_
- [ ] 0.9.3 Build `PrimaryButton` (blue, white, 48 high, 14 radius) — _done when the disabled state renders_
- [ ] 0.9.4 Build `SecondaryButton` (line fill, text color) — _done when it renders_
- [ ] 0.9.5 Build `SegmentedControl` (navy-deep inset, mode-color selection) — _done when it renders_
- [ ] 0.9.6 Build `Toggle` (44×26, green on, ground thumb) — _done when it announces its state_
- [ ] 0.9.7 Build `AddFab` (56 dp, blue, glow, content description) — _done when it renders_
- [ ] 0.9.8 Add previews for all inputs and actions — _done when they render in dark theme_

### 0.10 Navigation shell
- [ ] 0.10.1 Add the `navigation-compose` dependency — _done when the alias resolves_
- [ ] 0.10.2 Define `Destination` for Globe, Passport, AddImport, ReviewInbox and Settings — _done when routes compile_
- [ ] 0.10.3 Build `MilemarkApp` with a `NavHost` — _done when the start destination shows_
- [ ] 0.10.4 Add the placeholder Globe screen — _done when reachable_
- [ ] 0.10.5 Add the placeholder Passport screen — _done when reachable_
- [ ] 0.10.6 Add the placeholder Add & Import screen — _done when reachable_
- [ ] 0.10.7 Add the placeholder Review Inbox screen — _done when reachable_
- [ ] 0.10.8 Add the placeholder Settings screen — _done when reachable_
- [ ] 0.10.9 Wire the start destination and back behavior — _done when the back stack behaves correctly_
- [ ] 0.10.10 Apply the theme wrapper with system bar colors — _done when bars match `ground`_
- [ ] 0.10.11 Verify every destination is reachable without a drag gesture — _done when the walkthrough passes_
- [ ] 0.10.12 Use the passport-button-on-the-globe pattern to reach Passport and Settings — _done when the top bar navigates without a bottom bar_

### 0.11 First-run onboarding
- [ ] 0.11.1 Add a first-launch gate that opens onboarding while units are unset — _done when a fresh install shows it_
- [ ] 0.11.2 Build the welcome step with a title, one-line pitch and Continue — _done when it renders_
- [ ] 0.11.3 Build the units step with km and mi choices — _done when both select_
- [ ] 0.11.4 Build the home base step using the offline place picker — _done when a place saves_
- [ ] 0.11.5 Add the optional detection intro step with "Not now" — _done when skipping leaves detection off_
- [ ] 0.11.6 Persist units, home base and the detection choice in DataStore — _done when they survive restart_
- [ ] 0.11.7 Skip onboarding once it has been completed — _done when it never reappears_
- [ ] 0.11.8 Add step progress and back behavior — _done when no step traps the user_
- [ ] 0.11.9 Land on the Globe after completion — _done when the back stack is correct_
- [ ] 0.11.10 Check dark theme, contrast and 200% type on every step — _done when the audit passes_
- [ ] 0.11.11 Handle an app kill mid-onboarding — _done when it resumes or restarts cleanly_

### 0.12 Scaffolding verification
- [ ] 0.12.1 `./gradlew :app:assembleDebug` is green — _done when the APK builds_
- [ ] 0.12.2 Launch on an emulator and visit all five destinations — _done when there are no crashes_
- [ ] 0.12.3 Scan the dependency tree for telemetry, ads and account SDKs — _done when none are present_
- [ ] 0.12.4 Confirm every M0 task is `[x]` — _done when the milestone audit is clean_

---

## Milestone 1 — Core Data & Offline Lookup

### 1.1 Room setup & entities (design.md §4)
- [ ] 1.1.1 Add Room runtime, ktx and compiler via KSP — _done when the annotation processor runs_
- [ ] 1.1.2 Configure schema export under `app/schemas/` — _done when a schema JSON is generated_
- [ ] 1.1.3 Add `Trip` entity — _done when the table compiles_
- [ ] 1.1.4 Add `TripLeg` entity with every column from design.md §4 — _done when the schema matches the doc_
- [ ] 1.1.5 Add `Mode`, `Source` and `Status` enums with Room converters — _done when rows round-trip
- [ ] 1.1.6 Add `VisitedPlace` entity — _done when the table compiles_
- [ ] 1.1.7 Add the `tripId` foreign key with `ON DELETE SET NULL` — _done when deleting a trip keeps its legs_
- [ ] 1.1.8 Add indexes on `trip_legs.departureTimestamp`, `trip_legs.status` and `visited_places.countryIso` — _done when the schema contains them_
- [ ] 1.1.9 Add a nullable `notes` field to `TripLeg` — _done when manual entry can persist it_

### 1.2 DAOs
- [ ] 1.2.1 Add `TripDao` insert/upsert/delete/get — _done when tests pass_
- [ ] 1.2.2 Add `TripLegDao` insert/update/delete/getById — _done when tests pass_
- [ ] 1.2.3 Add a legs Flow ordered by departure descending — _done when the feed can collect it_
- [ ] 1.2.4 Add a pending-legs Flow (`status = PENDING_REVIEW`) — _done when the inbox can collect it_
- [ ] 1.2.5 Add year and mode filtering — _done when the globe can request a filtered stream_
- [ ] 1.2.6 Add a pending-count Flow — _done when the badge can collect it_
- [ ] 1.2.7 Add `VisitedPlaceDao` upsert and increment — _done when visit counts change_
- [ ] 1.2.8 Add a top-places query ordered by `visitCount` — _done when the passport can read it_
- [ ] 1.2.9 Add a visited-place decrement/cleanup query — _done when deletes stay consistent_

### 1.3 Database, converters & migrations
- [ ] 1.3.1 Add `MilemarkDatabase` at version 1 with all entities — _done when it builds_
- [ ] 1.3.2 Register Room type converters — _done when enums persist as text_
- [ ] 1.3.3 Add the singleton database builder — _done when one instance is shared_
- [ ] 1.3.4 Disable destructive migration and document the migration policy — _done when a version bump fails loudly_
- [ ] 1.3.5 Commit the exported schema for migration tests — _done when `app/schemas/` is tracked_
- [ ] 1.3.6 Add an empty seed hook interface — _done when startup can call it safely_
- [ ] 1.3.7 Add an in-memory database helper for tests — _done when DAO tests run_

### 1.4 Repository layer
- [ ] 1.4.1 Define the `TripRepository` interface — _done when the UI can depend on it_
- [ ] 1.4.2 Implement `RoomTripRepository` leg CRUD — _done when tests pass_
- [ ] 1.4.3 Expose feed and pending-count Flows — _done when screens can collect them_
- [ ] 1.4.4 Map entities to domain models — _done when no entity leaks into UI code_
- [ ] 1.4.5 Save a leg and update `visited_places` in one transaction — _done when a failure rolls back both_
- [ ] 1.4.6 Delete a leg and decrement `visited_places` in one transaction — _done when counts stay correct_
- [ ] 1.4.7 Add an in-memory fake repository for previews and tests — _done when previews render without Room_

### 1.5 Offline geo data & packaging (design.md §2)
- [ ] 1.5.1 Download the OurAirports airports dataset — _done when the CSV is pinned in the build script_
- [ ] 1.5.2 Download the OurAirports countries dataset — _done when the CSV is pinned_
- [ ] 1.5.3 Download the GeoNames cities dataset — _done when the extract is pinned_
- [ ] 1.5.4 Write a build script that normalizes airports, cities, countries and country polygons — _done when it emits SQLite tables_
- [ ] 1.5.5 Add a prefix/FTS index for autocomplete — _done when prefix queries are fast_
- [ ] 1.5.6 Measure the built asset and target ≤15 MB — _done when the size is recorded_
- [ ] 1.5.7 Place the built database in `app/src/main/assets/` — _done when the APK contains it_
- [ ] 1.5.8 Record data sources and licenses in `THIRD_PARTY.md` — _done when every dataset is credited_
- [ ] 1.5.9 Copy from assets only when the bundled version hash changes — _done when relaunch skips the copy_
- [ ] 1.5.10 Log and measure startup copy time — _done when no copy happens on a warm start_

### 1.6 Offline geo queries
- [ ] 1.6.1 Add a read-only `GeoDatabase` open helper — _done when it opens the copied asset_
- [ ] 1.6.2 Add `searchPlaces(query, limit)` — _done when partial input returns ranked results_
- [ ] 1.6.3 Rank airports, stations and cities by size and importance — _done when the best match is first_
- [ ] 1.6.4 Add `placeById` — _done when a saved leg can resolve its place_
- [ ] 1.6.5 Add `reverseGeocode(lat, lng)` — _done when a coordinate returns the nearest city_
- [ ] 1.6.6 Add `nearestAirport(lat, lng, radius)` — _done when flight classification can use it_
- [ ] 1.6.7 Add `countryAt(lat, lng)` polygon lookup — _done when border points resolve correctly_
- [ ] 1.6.8 Add `countryByIso` — _done when names and codes round-trip_
- [ ] 1.6.9 Add a debounced, cancellable autocomplete helper — _done when typing cancels stale queries_
- [ ] 1.6.10 Add query tests against a small fixture database — _done when all queries are covered_

### 1.7 Distance & geometry utilities (design.md §5)
- [ ] 1.7.1 Implement haversine distance in metres — _done when a known pair matches within 1 m_
- [ ] 1.7.2 Add haversine unit tests with several known pairs — _done when all pass_
- [ ] 1.7.3 Implement great-circle intermediate points — _done when a route crosses the antimeridian cleanly_
- [ ] 1.7.4 Implement estimated ground and sea distance with a detour factor — _done when short and long routes look sane_
- [ ] 1.7.5 Add a distance-method enum and display labels (great circle, estimated, routed) — _done when manual entry can show it_
- [ ] 1.7.6 Implement the encoded-polyline decoder — _done when a reference string decodes correctly_
- [ ] 1.7.7 Implement the encoded-polyline encoder — _done when `encode(decode(s)) == s`_
- [ ] 1.7.8 Add codec round-trip tests — _done when they pass_
- [ ] 1.7.9 Implement Ramer–Douglas–Peucker simplification at 25 m — _done when endpoints survive_
- [ ] 1.7.10 Add RDP tests for reduction ratio and endpoint preservation — _done when they pass_
- [ ] 1.7.11 Add a speed helper for soft warnings — _done when implied km/h is computed from time and distance_

### 1.8 Manual entry: scaffold & mode (ui.md §5.3)
- [ ] 1.8.1 Add the `add/manual` route — _done when reachable from the hub_
- [ ] 1.8.2 Build the screen scaffold with a top bar and back — _done when back returns correctly_
- [ ] 1.8.3 Add `ManualEntryViewModel` with UI state — _done when state survives rotation_
- [ ] 1.8.4 Add the six mode chips: Flight, Train, Car, Bus, Ferry, Other — _done when each selects_
- [ ] 1.8.5 Default the mode to Flight — _done when a fresh form shows Flight selected_
- [ ] 1.8.6 Persist the selected mode in state — _done when re-render keeps it_
- [ ] 1.8.7 Adjust field labels per mode (carrier vs operator) — _done when each mode shows the right label_

### 1.9 Manual entry: places
- [ ] 1.9.1 Add the origin field with offline autocomplete — _done when typing shows results_
- [ ] 1.9.2 Add the destination field with offline autocomplete — _done when typing shows results_
- [ ] 1.9.3 Show the selected place as name, code and country — _done when a selection is visible_
- [ ] 1.9.4 Add the swap button — _done when both directions swap_
- [ ] 1.9.5 Block save while a place is unresolved — _done when Save is disabled_
- [ ] 1.9.6 Make IME submit pick the first result — _done when keyboard-only entry works_
- [ ] 1.9.7 Add accessibility labels for fields and swap — _done when TalkBack reads them_
- [ ] 1.9.8 Add empty and loading states to the dropdown — _done when both render_

### 1.10 Manual entry: dates & metadata
- [ ] 1.10.1 Add the departure date picker — _done when the value persists_
- [ ] 1.10.2 Add the departure time picker — _done when the value persists_
- [ ] 1.10.3 Add the arrival date picker — _done when the value persists_
- [ ] 1.10.4 Add the arrival time picker — _done when the value persists_
- [ ] 1.10.5 Default arrival to departure plus a mode estimate — _done when it is never before departure_
- [ ] 1.10.6 Add the carrier/operator field — _done when optional and saved_
- [ ] 1.10.7 Add the vehicle/aircraft field — _done when optional and saved_
- [ ] 1.10.8 Add the seat/cabin field — _done when optional and saved_
- [ ] 1.10.9 Add the notes field — _done when optional and saved_
- [ ] 1.10.10 Confirm save works with all metadata empty — _done when a bare leg saves_

### 1.11 Manual entry: distance & validation
- [ ] 1.11.1 Recompute distance live when a place changes — _done when the readout updates_
- [ ] 1.11.2 Show distance in the unit chosen during onboarding (km/mi) — _done when switching units reformats it_
- [ ] 1.11.3 Show the calculation method label — _done when it matches the mode_
- [ ] 1.11.4 Show an inline error when arrival precedes departure — _done when Save blocks_
- [ ] 1.11.5 Show an inline error for unresolved places — _done when Save blocks_
- [ ] 1.11.6 Show a non-blocking soft warning for implausible speed — _done when Save still works_
- [ ] 1.11.7 Disable Save while hard errors exist — _done when it cannot be tapped_
- [ ] 1.11.8 Style errors in orange with an icon below the field — _done when they match ui.md §5.3_

### 1.12 Manual entry: save & feedback
- [ ] 1.12.1 Build a `TripLeg` with `source=MANUAL` and `status=CONFIRMED` — _done when the entity is complete_
- [ ] 1.12.2 Persist through the repository on Save — _done when the row exists after restart_
- [ ] 1.12.3 Update `visited_places` in the same transaction — _done when counts move with the leg_
- [ ] 1.12.4 Navigate back after a successful save — _done when the form closes_
- [ ] 1.12.5 Show success feedback — _done when the user sees confirmation_
- [ ] 1.12.6 Handle save failure with an error and retry — _done when a forced failure is recoverable_
- [ ] 1.12.7 Add a loading state to Save — _done when double taps are ignored_

### 1.13 Data layer verification
- [ ] 1.13.1 DAO round-trip tests for all three tables — _done when they pass_
- [ ] 1.13.2 Repository transaction tests for visited places — _done when save and delete both pass_
- [ ] 1.13.3 Geometry tests for distance, codec and RDP — _done when they pass_
- [ ] 1.13.4 Geo query tests against the fixture — _done when they pass_
- [ ] 1.13.5 Emulator smoke: add one leg per mode — _done when all six save and appear_
- [ ] 1.13.6 Verify saved legs appear in the feed and pending-count queries — _done when both flows emit_

---

## Milestone 2 — 3D Dark-Mode Globe

### 2.1 MapLibre integration (design.md §2)
- [ ] 2.1.1 Add the MapLibre Native Android dependency — _done when the alias resolves_
- [ ] 2.1.2 Add the `INTERNET` permission and network security config — _done when online tiles can load_
- [ ] 2.1.3 Build a `MapLibreView` Compose wrapper — _done when it renders in a screen_
- [ ] 2.1.4 Initialize MapLibre with the app context — _done when the style loads_
- [ ] 2.1.5 Enable 3D globe projection — _done when the map is a sphere, not a flat plane_
- [ ] 2.1.6 Set the initial world camera and pitch — _done when it opens on a globe view_
- [ ] 2.1.7 Forward Compose lifecycle to the map — _done when pause/resume/destroy are clean_
- [ ] 2.1.8 Verify the globe renders on an emulator — _done when there are no GL errors_

### 2.2 Dark map style (ui.md §5.1)
- [ ] 2.2.1 Author the style JSON skeleton with sources and layers — _done when MapLibre loads it_
- [ ] 2.2.2 Set the ocean color to `ground` — _done when it matches the token_
- [ ] 2.2.3 Set landmasses to `navy` — _done when it matches the token_
- [ ] 2.2.4 Set borders to `line` — _done when they are visible but subtle_
- [ ] 2.2.5 Add the blue atmospheric rim glow, or document a supported fallback — _done when the rim effect is settled_
- [ ] 2.2.6 Style labels in `text`/`text-muted` and hide them at low zoom — _done when the world view stays calm_
- [ ] 2.2.7 Load the style from assets — _done when no network is needed for the style_
- [ ] 2.2.8 Compare the result against ui.md §5.1 — _done when the visual check passes_

### 2.3 Offline tiles
- [ ] 2.3.1 Source a low-zoom world PMTiles file — _done when it covers the whole world_
- [ ] 2.3.2 Bundle PMTiles in `app/src/main/assets/` — _done when the APK contains it_
- [ ] 2.3.3 Configure a local PMTiles source — _done when offline rendering works_
- [ ] 2.3.4 Add the OpenFreeMap online source as primary — _done when online tiles improve detail_
- [ ] 2.3.5 Fall back silently to bundled tiles on failure or timeout — _done when no error UI appears_
- [ ] 2.3.6 Verify airplane-mode rendering at world zoom — _done when the globe renders with zero network_
- [ ] 2.3.7 Measure and record the APK size impact — _done when the number is in this file or THIRD_PARTY.md_

### 2.4 Route layer foundation
- [ ] 2.4.1 Add a GeoJSON source for routes — _done when it accepts a feature collection_
- [ ] 2.4.2 Add a line layer for confirmed legs — _done when sample lines draw_
- [ ] 2.4.3 Add a circle layer for endpoints — _done when endpoints draw_
- [ ] 2.4.4 Build the feature collection from repository legs — _done when saved legs appear_
- [ ] 2.4.5 Map mode to paint color and line properties — _done when all modes differ_
- [ ] 2.4.6 Observe repository changes and update the source — _done when a new leg appears live_
- [ ] 2.4.7 Sync the source on filter changes — _done when filtered legs disappear_

### 2.5 Flight arcs (ui.md §3.2)
- [ ] 2.5.1 Interpolate great-circle points between endpoints — _done when the arc is smooth_
- [ ] 2.5.2 Lift arcs slightly off the surface — _done when they clear the land_
- [ ] 2.5.3 Draw solid flight color with a soft glow — _done when it matches `flight-tint`_
- [ ] 2.5.4 Test a long-haul route across the date line — _done when the arc does not wrap wrongly_
- [ ] 2.5.5 Verify antimeridian splitting — _done when no line cuts through the globe_
- [ ] 2.5.6 Confirm route colors come from `ui.md §3.2`, not `design.md` — _done when no old route hex is used_

### 2.6 Ground & sea routes (ui.md §3.2)
- [ ] 2.6.1 Draw train routes as solid orange — _done when they match the token_
- [ ] 2.6.2 Draw car and bus routes as solid green — _done when they match the token_
- [ ] 2.6.3 Prefer a recorded polyline when one exists — _done when it follows the track_
- [ ] 2.6.4 Fall back to an estimated path when no polyline exists — _done when it still renders_
- [ ] 2.6.5 Draw ferry routes dashed 5-on/5-off — _done when the pattern is visible_
- [ ] 2.6.6 Give the `other` mode a distinct fallback style — _done when it renders_
- [ ] 2.6.7 Verify all five real modes are distinguishable — _done when a side-by-side check passes_
- [ ] 2.6.8 Confirm ferry uses pale dashed `#CFD8F0` — _done when it matches the token and dash pattern_

### 2.7 Draw-in & endpoints (ui.md §7)
- [ ] 2.7.1 Draw endpoint nodes in `text` color — _done when they are visible on all routes_
- [ ] 2.7.2 Animate new routes drawing in over ~600 ms — _done when a new leg animates once_
- [ ] 2.7.3 Skip the animation under reduce-motion — _done when routes appear instantly_
- [ ] 2.7.4 Trigger draw-in only for newly saved legs — _done when existing data loads statically_
- [ ] 2.7.5 Confirm initial load has no animation — _done when cold open is still_

### 2.8 Route interaction (ui.md §5.1)
- [ ] 2.8.1 Add tap hit-testing for routes — _done when a tap selects a line_
- [ ] 2.8.2 Highlight the tapped route — _done when its width or glow changes_
- [ ] 2.8.3 Dim all other routes to 30% — _done when the selection reads clearly_
- [ ] 2.8.4 Expand the sheet to the leg detail on tap — _done when the row opens_
- [ ] 2.8.5 Clear the highlight on map tap or back — _done when all routes restore_
- [ ] 2.8.6 Enable one-finger rotate with inertia — _done when the globe spins and settles_
- [ ] 2.8.7 Enable pinch zoom — _done when zoom is smooth_
- [ ] 2.8.8 Enable double-tap zoom — _done when it zooms in_
- [ ] 2.8.9 Auto-rotate slowly after 10 s idle; stop on touch; disable under reduce-motion — _done when both paths behave_

### 2.9 Globe chrome (ui.md §5.1)
- [ ] 2.9.1 Add the top bar passport button (44 dp, content description) — _done when it opens Passport_
- [ ] 2.9.2 Add the filter pill in the center — _done when it renders_
- [ ] 2.9.3 Add the pending badge on the right, synced to the pending count — _done when it hides at zero_
- [ ] 2.9.4 Add four mode chips: Flight, Train, Car & Bus, Ferry — _done when each toggles_
- [ ] 2.9.5 Track the selected year, defaulting to All Time — _done when it persists during the session_
- [ ] 2.9.6 Track the selected modes — _done when chips reflect state_
- [ ] 2.9.7 Apply year and mode filters to the route source — _done when routes update_
- [ ] 2.9.8 Make the FAB follow the sheet's top edge, right aligned — _done when it tracks all detents_
- [ ] 2.9.9 Open the Add & Import hub from the FAB — _done when the screen opens_

### 2.10 Bottom sheet (ui.md §5.1)
- [ ] 2.10.1 Build the sheet scaffold with three detents — _done when all three positions exist_
- [ ] 2.10.2 Settle between detents with a short spring — _done when it feels continuous_
- [ ] 2.10.3 Add the drag handle — _done when it is visible and accessible_
- [ ] 2.10.4 Collapsed layout: Countries, Kilometres, Legs counters — _done when it shows live totals_
- [ ] 2.10.5 Half layout: counters, search and the first feed rows — _done when all three show_
- [ ] 2.10.6 Full layout: pinned search and grouping with a grouped feed — _done when the feed groups by trip then year_
- [ ] 2.10.7 Add a button path to every detent — _done when no detent is drag-only_
- [ ] 2.10.8 Preserve feed scroll position across detent changes — _done when it does not jump_
- [ ] 2.10.9 Respect reduce-motion for the spring — _done when it snaps instead of bouncing_

### 2.11 Trip feed (ui.md §5.1, §6)
- [ ] 2.11.1 Back the feed with the repository flow — _done when saved legs appear_
- [ ] 2.11.2 Group by trip, then by year in the full detent — _done when headers render_
- [ ] 2.11.3 Add search across route, operator and notes — _done when results filter live_
- [ ] 2.11.4 Add the empty state with "Add your first journey" and an Add button — _done when it renders_
- [ ] 2.11.5 Add loading skeleton rows on navy — _done when they show before data_
- [ ] 2.11.6 Add an error retry row — _done when a forced failure is recoverable_
- [ ] 2.11.7 Make a row tap highlight the route and expand the sheet — _done when both happen_
- [ ] 2.11.8 Format distances in the active unit — _done when km/mi switch updates rows_

### 2.12 Globe verification
- [ ] 2.12.1 Seed sample legs across all modes — _done when every style is visible_
- [ ] 2.12.2 Render check on an emulator — _done when there are no visual regressions_
- [ ] 2.12.3 Airplane-mode check — _done when the globe and routes render offline_
- [ ] 2.12.4 Rotation, zoom and tap check — _done when all interactions work_
- [ ] 2.12.5 Year and mode filter check — _done when the source matches the controls_
- [ ] 2.12.6 Sheet detents and button-only access check — _done when each detent is reachable_

---

## Milestone 3 — Passport Stats & Importers

### 3.1 Aggregation engine (design.md §3.2)
- [ ] 3.1.1 Compute lifetime total distance — _done when it matches a seeded sum_
- [ ] 3.1.2 Compute total time in transit — _done when it matches seeded legs_
- [ ] 3.1.3 Count legs completed — _done when pending legs are excluded_
- [ ] 3.1.4 Compute the furthest single journey — _done when it names the right leg_
- [ ] 3.1.5 Compute mode breakdown by distance — _done when segments sum to the total_
- [ ] 3.1.6 Compute mode breakdown by hours — _done when segments sum to the total_
- [ ] 3.1.7 Compute top five cities and airports by visits — _done when ordering is correct_
- [ ] 3.1.8 Compute the most visited country — _done when ties resolve deterministically_
- [ ] 3.1.9 Compute the longest continuous trip — _done when it uses trip grouping_
- [ ] 3.1.10 Compute the yearly streak — _done when consecutive years are counted_
- [ ] 3.1.11 Count countries and territories unlocked — _done when unique ISO codes are counted_
- [ ] 3.1.12 Exclude `PENDING_REVIEW` legs from every stat — _done when inbox items do not move numbers_
- [ ] 3.1.13 Maintain `visited_places` on leg save and delete — _done when counts stay correct_
- [ ] 3.1.14 Add aggregator unit tests over a seeded dataset — _done when all stats are asserted_

### 3.2 Passport screen: cover & totals (ui.md §5.2)
- [ ] 3.2.1 Add the route and scaffold with a back arrow and title — _done when it opens from the globe_
- [ ] 3.2.2 Build the cover card with a `navy-raised` → `navy` gradient — _done when it renders
- [ ] 3.2.3 Add the "Passport" overline, display-size alias and home base — _done when all three show_
- [ ] 3.2.4 Add the headline pair (countries, distance) in `flight-tint` — _done when it renders_
- [ ] 3.2.5 Build the 2×2 totals grid (time, legs, furthest, streak) — _done when all four show_
- [ ] 3.2.6 Count up once per open over 400 ms — _done when it animates once_
- [ ] 3.2.7 Skip the count-up under reduce-motion — _done when final values appear instantly_
- [ ] 3.2.8 Add the empty state: cover with zeros, other modules hidden — _done when a fresh install matches_

### 3.3 Passport screen: breakdown & records (ui.md §5.2)
- [ ] 3.3.1 Build the proportional stacked mode bar with 2 dp gaps — _done when segments sum correctly_
- [ ] 3.3.2 Add a distance/hours toggle — _done when both modes render_
- [ ] 3.3.3 Add the legend with mode dots — _done when each mode is labelled_
- [ ] 3.3.4 Add top places rows with visit counts — _done when five rows render_
- [ ] 3.3.5 Add the most-visited-country record — _done when it renders_
- [ ] 3.3.6 Add the longest-continuous-trip record — _done when it renders_
- [ ] 3.3.7 Add the share card button — _done when it opens the preview sheet_
- [ ] 3.3.8 Add a text summary of the chart for accessibility — _done when TalkBack reads it_

### 3.4 Share card (ui.md §9)
- [ ] 3.4.1 Build an off-screen Compose renderer — _done when it produces a bitmap_
- [ ] 3.4.2 Capture a globe snapshot — _done when routes appear in the card_
- [ ] 3.4.3 Lay out the top four stats in stat-block style — _done when all four show_
- [ ] 3.4.4 Render the 9:16 1080×1920 format — _done when the size matches exactly_
- [ ] 3.4.5 Render the 4:5 1080×1350 format — _done when the size matches exactly_
- [ ] 3.4.6 Add the preview sheet with a format choice — _done when both previews render_
- [ ] 3.4.7 Export the bitmap through a FileProvider — _done when the file is readable_
- [ ] 3.4.8 Hand off through `Intent.ACTION_SEND` — _done when the share sheet opens_
- [ ] 3.4.9 Add the ground background and wordmark, no watermark — _done when it matches §9_
- [ ] 3.4.10 Check memory and time for both sizes — _done when neither exceeds a safe budget

### 3.5 GPX / KML / GeoJSON importer (design.md §3.3)
- [ ] 3.5.1 Add the `OpenDocument` file picker — _done when it opens_
- [ ] 3.5.2 Filter to gpx, kml, geojson and json — _done when other files are hidden_
- [ ] 3.5.3 Parse GPX tracks and segments — _done when points and times load_
- [ ] 3.5.4 Parse KML LineStrings — _done when coordinates load_
- [ ] 3.5.5 Parse GeoJSON LineString and MultiLineString — _done when coordinates load_
- [ ] 3.5.6 Normalize every parser to one point list — _done when downstream code is shared_
- [ ] 3.5.7 Simplify with RDP before encoding — _done when stored polylines are compact_
- [ ] 3.5.8 Infer mode and timestamps where available — _done when the preview shows them_
- [ ] 3.5.9 Build the preview checklist — _done when items can be selected_
- [ ] 3.5.10 Save selected items — _done when they appear in the feed_
- [ ] 3.5.11 Name the first failing item in the error state — _done when a broken file explains itself_
- [ ] 3.5.12 Add fixture tests for all three formats — _done when they pass_
- [ ] 3.5.13 Test with real files from an external device — _done when imports match the source_

### 3.6 Google Takeout / Timeline importer (design.md §3.3)
- [ ] 3.6.1 Add a Takeout zip picker — _done when a zip opens_
- [ ] 3.6.2 Locate `Records.json` or Semantic Location History inside the zip — _done when the path is found_
- [ ] 3.6.3 Parse activity segments — _done when timestamps and types load_
- [ ] 3.6.4 Map `FLYING` to flight — _done when it classifies_
- [ ] 3.6.5 Map `IN_TRAIN` to train — _done when it classifies_
- [ ] 3.6.6 Map `IN_PASSENGER_VEHICLE` to car — _done when it classifies_
- [ ] 3.6.7 Map `IN_FERRY` to ferry — _done when it classifies_
- [ ] 3.6.8 Detect segment boundaries into legs — _done when one trip is not split wrongly_
- [ ] 3.6.9 Resolve origin and destination through the offline DB — _done when names and codes fill in_
- [ ] 3.6.10 Deduplicate overlapping segments — _done when repeated visits do not duplicate legs_
- [ ] 3.6.11 Build the preview checklist — _done when items can be selected_
- [ ] 3.6.12 Save selected segments — _done when they appear in the feed_
- [ ] 3.6.13 Name the first failing item in the error state — _done when a broken export explains itself_
- [ ] 3.6.14 Test with a real Takeout export — _done when a sample parses end to end_

### 3.7 Photo EXIF scanner (design.md §3.3)
- [ ] 3.7.1 Add the Photo Picker — _done when it opens_
- [ ] 3.7.2 Support multi-select — _done when several photos load_
- [ ] 3.7.3 Read EXIF timestamps — _done when the date is available_
- [ ] 3.7.4 Read EXIF GPS coordinates — _done when a location is available_
- [ ] 3.7.5 Cluster photos by time and distance from home base — _done when clusters form_
- [ ] 3.7.6 Suggest historical trips from out-of-town clusters — _done when a candidate appears_
- [ ] 3.7.7 Build the preview checklist — _done when items can be selected_
- [ ] 3.7.8 Save selected suggestions — _done when they appear in the feed_
- [ ] 3.7.9 Handle missing EXIF without failing the batch — _done when it skips and reports_
- [ ] 3.7.10 Check performance on a large selection — _done when the scan stays responsive_

### 3.8 Backup & restore (design.md §3.3)
- [ ] 3.8.1 Define the portable JSON schema with a version field — _done when documented_
- [ ] 3.8.2 Export trips, legs and visited places — _done when counts match the database_
- [ ] 3.8.3 Export through `ACTION_CREATE_DOCUMENT` — _done when a file is written_
- [ ] 3.8.4 Import through `OpenDocument` — _done when a file is read_
- [ ] 3.8.5 Validate schema and version — _done when a bad file is rejected_
- [ ] 3.8.6 Offer overwrite or merge — _done when both paths work_
- [ ] 3.8.7 Restore in one atomic transaction — _done when a failure leaves data untouched_
- [ ] 3.8.8 Round-trip test: export, wipe, restore, verify — _done when every row matches_
- [ ] 3.8.9 Reject malformed files with a clear error — _done when the message names the problem_

### 3.9 Stats & importer verification
- [ ] 3.9.1 A seeded dataset produces the expected totals — _done when unit tests assert them_
- [ ] 3.9.2 Each importer is exercised with a real sample file — _done when all five paths run_
- [ ] 3.9.3 Share cards export at both sizes — _done when both files open_
- [ ] 3.9.4 Backup round-trip on an emulator — _done when the restored app matches_

---

## Milestone 4 — Background Trip Detection

### 4.1 Permission disclosure (ui.md §5.5)
- [ ] 4.1.1 Build the disclosure screen layout — _done when title, explanation and statements render_
- [ ] 4.1.2 Add the "history never leaves this device" statement — _done when it is set in large type_
- [ ] 4.1.3 Add the "only journeys over 30 km" statement — _done when it is set in large type_
- [ ] 4.1.4 Make the primary button continue to the system prompts — _done when it does_
- [ ] 4.1.5 Make "Not now" leave detection off with no nagging — _done when nothing re-prompts_
- [ ] 4.1.6 Show the disclosure once before the first system prompt — _done when a fresh install sees it once_
- [ ] 4.1.7 Allow re-entry from Settings — _done when the screen opens again_
- [ ] 4.1.8 Request `ACCESS_FINE_LOCATION` first — _done when the system dialog appears_
- [ ] 4.1.9 Request `ACCESS_BACKGROUND_LOCATION` only after fine is granted — _done when order is enforced_
- [ ] 4.1.10 Handle denial and partial grants — _done when the app explains the state_
- [ ] 4.1.11 Confirm manual entry and imports work with zero location permission — _done when they do_

### 4.2 Detection state machine (design.md §3.4)
- [ ] 4.2.1 Add Play Services location and activity recognition dependencies — _done when aliases resolve_
- [ ] 4.2.2 Add the passive `IN_VEHICLE` listener — _done when transitions arrive_
- [ ] 4.2.3 Persist detection state across process death — _done when a restart resumes correctly_
- [ ] 4.2.4 Require more than 10 minutes in vehicle for a candidate — _done when short trips are ignored_
- [ ] 4.2.5 Require more than 15 km displacement for a candidate — _done when local errands are ignored_
- [ ] 4.2.6 Promote a candidate to active tracking — _done when collection starts_
- [ ] 4.2.7 Sample `FusedLocationProviderClient` every 60 s while active — _done when points arrive at that cadence_
- [ ] 4.2.8 Store track points locally during tracking — _done when a crash does not lose the track_
- [ ] 4.2.9 Finalize after 30 minutes still or walking — _done when the recording ends_
- [ ] 4.2.10 Discard trips under 30 km — _done when they never reach the inbox_
- [ ] 4.2.11 Classify flights above 350 km/h — _done when they become flight legs_
- [ ] 4.2.12 Classify flights from a GPS gap ending near a known airport — _done when the rule fires_
- [ ] 4.2.13 Simplify tracks with RDP before storing the polyline — _done when storage shrinks_
- [ ] 4.2.14 Reverse-geocode origin and destination offline — _done when names and countries fill in_
- [ ] 4.2.15 Insert the result as `PENDING_REVIEW` — _done when it appears in the inbox_
- [ ] 4.2.16 Add state-machine tests with a fake clock — _done when all transitions are covered_
- [ ] 4.2.17 Add timeout and stale-candidate guards — _done when a stuck candidate resets_

### 4.3 Foreground service & compliance (design.md §5)
- [ ] 4.3.1 Add the foreground service and notification channel — _done when it starts_
- [ ] 4.3.2 Show a low-priority persistent notification while recording — _done when it cannot be dismissed mid-trip_
- [ ] 4.3.3 Add status text and an action to the notification — _done when tapping opens the app_
- [ ] 4.3.4 Start and stop the service from the state machine — _done when it follows detection_
- [ ] 4.3.5 Declare the location foreground-service type in the manifest — _done when the service starts on API 34+_
- [ ] 4.3.6 Respect the master pause toggle — _done when paused means no tracking_
- [ ] 4.3.7 Spot-check OEM battery killers and document results — _done when notes exist_
- [ ] 4.3.8 Add a WorkManager cleanup or retry job — _done when orphaned tracks are handled_
- [ ] 4.3.9 Measure battery impact over a simulated day — _done when the figure is recorded_

### 4.4 Review Inbox (ui.md §5.4)
- [ ] 4.4.1 Add the route and scaffold — _done when it opens from the globe badge_
- [ ] 4.4.2 Add the header: title, pending count, 30 km reminder — _done when all three show_
- [ ] 4.4.3 Expand the first pending card with mode circle, route, times and distance — _done when it renders_
- [ ] 4.4.4 Add the route preview well on `navy-deep` — _done when the mini map renders_
- [ ] 4.4.5 Add the mode confirmation control with a suggestion hint — _done when the hint explains itself_
- [ ] 4.4.6 Add Discard with an 8 s undo snackbar — _done when undo restores the card_
- [ ] 4.4.7 Add Save to Passport — _done when the leg becomes confirmed_
- [ ] 4.4.8 Keep remaining cards collapsed, one expanded at a time — _done when opening one closes the other_
- [ ] 4.4.9 Add the footer card: detection toggle and privacy line — _done when both show_
- [ ] 4.4.10 Add the empty state with detection status — _done when it renders_
- [ ] 4.4.11 Sync the globe pending badge with the inbox count — _done when both match_
- [ ] 4.4.12 Back the inbox with the repository Flow — _done when changes appear live_

### 4.5 Settings (ui.md §5.6)
- [ ] 4.5.1 Add the route and scaffold — _done when reachable_
- [ ] 4.5.2 Add the units setting (km/mi) in DataStore — _done when every screen reformats_
- [ ] 4.5.3 Add the home base picker using the offline DB — _done when it saves_
- [ ] 4.5.4 Add the detection master pause — _done when it stops tracking_
- [ ] 4.5.5 Add notification behavior while recording — _done when the choice persists_
- [ ] 4.5.6 Add the export shortcut — _done when it opens backup export_
- [ ] 4.5.7 Add the restore shortcut — _done when it opens import_
- [ ] 4.5.8 Add About with the version — _done when it reads from the build_
- [ ] 4.5.9 Add the open-source licenses page — _done when every dependency is listed_
- [ ] 4.5.10 Confirm no account, billing or sync rows exist — _done when the screen audit passes_

### 4.6 Detection verification
- [ ] 4.6.1 A simulated drive produces one reviewable trip ≥30 km — _done when it lands in the inbox_
- [ ] 4.6.2 A short commute under 30 km is ignored — _done when nothing is created_
- [ ] 4.6.3 A simulated flight gap classifies as flight — _done when the leg is a great-circle arc_
- [ ] 4.6.4 Battery impact over a day stays acceptable — _done when the figure is recorded_
- [ ] 4.6.5 Denied permission leaves the app fully functional — _done when manual entry still works_

---

## Milestone 5 — Polish, Accessibility & Release

### 5.1 Motion (ui.md §7)
- [ ] 5.1.1 Tune the sheet spring settle — _done when it feels continuous_
- [ ] 5.1.2 Tune globe inertia decay — _done when rotation settles naturally_
- [ ] 5.1.3 Confirm route draw-in at ~600 ms — _done when timing matches_
- [ ] 5.1.4 Confirm passport count-up at 400 ms — _done when timing matches_
- [ ] 5.1.5 Reduce-motion: routes appear instantly — _done when enabled_
- [ ] 5.1.6 Reduce-motion: counters show final values — _done when enabled_
- [ ] 5.1.7 Reduce-motion: auto-rotate stays off — _done when enabled_
- [ ] 5.1.8 Route every animation through one reduce-motion helper — _done when no motion bypasses it_

### 5.2 Accessibility (ui.md §8)
- [ ] 5.2.1 Audit contrast at ≥4.5:1 (≥3:1 for ≥24 sp) — _done when every pair passes_
- [ ] 5.2.2 Add content descriptions to every icon-only button — _done when none are silent_
- [ ] 5.2.3 Add a globe text summary of lifetime stats — _done when TalkBack reads it_
- [ ] 5.2.4 Offer the Trip Feed as the accessible map equivalent — _done when it is reachable_
- [ ] 5.2.5 Support dynamic type to 200% without clipping — _done when all screens pass_
- [ ] 5.2.6 Make every action reachable without drag gestures — _done when buttons exist for all detents_
- [ ] 5.2.7 Walk each screen with TalkBack — _done when all controls are announced_
- [ ] 5.2.8 Audit focus order — _done when it follows visual order_

### 5.3 State coverage (ui.md §6)
- [ ] 5.3.1 Globe empty, loading and offline-error states — _done when all three render_
- [ ] 5.3.2 Trip Feed empty, loading and error states — _done when all three render_
- [ ] 5.3.3 Passport empty and loading states — _done when both render_
- [ ] 5.3.4 Review Inbox empty state — _done when it renders_
- [ ] 5.3.5 Importer prompt, progress and error states — _done when all three render_
- [ ] 5.3.6 Importer errors name the failing item — _done when a broken file explains itself_
- [ ] 5.3.7 Verify offline behavior on every screen — _done when no screen blocks on the network_

### 5.4 Release
- [ ] 5.4.1 Finalize `minSdk` at 26 and `targetSdk` at the latest stable — _done when the build config matches_
- [ ] 5.4.2 Add the release signing config — _done when a signed bundle builds_
- [ ] 5.4.3 Add R8/ProGuard rules for Room and MapLibre — _done when a release build runs clean_
- [ ] 5.4.4 Smoke-test the release build — _done when all core flows pass_
- [ ] 5.4.5 Make the licenses page list every bundled asset and library — _done when THIRD_PARTY is complete_
- [ ] 5.4.6 Audit for telemetry, ads, login and paywall surfaces — _done when the dependency and string scan is clean_
- [ ] 5.4.7 Tag `v1.0.0` — _done when the tag is pushed_
- [ ] 5.4.8 Final push of `main` and docs — _done when `origin/main` matches local_

---

## Decisions

All decisions are resolved. No task is blocked.

| # | Decision | Choice |
| :-- | :-- | :-- |
| 1 | Ferry color | Keep the pale dashed `ferry` `#CFD8F0`; no sixth palette color |
| 2 | Navigation pattern | Passport button on the globe; no bottom navigation |
| 3 | Light theme | Dark only for v1 |
| 4 | Old palette | Retired; `ui.md §3.1` is the only palette |
| 5 | Route color authority | `ui.md §3.2` is authoritative for UI colors and line styles |
| 6 | Package / applicationId | `org.hoid.milemark` |
| 7 | minSdk | 26 (Android 8.0) |
| 8 | Default units | Asked in first-run onboarding |
| 9 | Onboarding | Full welcome: welcome, units, home base, optional detection intro |
