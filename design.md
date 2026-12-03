# Product & Technical Design Document: Multi-Modal Travel Passport (Android v1.0)

## 1. Product Vision & Core Principles
* **Core Value:** An open, privacy-first personal travel logbook and interactive 3D globe that visualizes every flight, train, road trip, bus, and ferry journey in a unified timeline—inspired by Flighty Passport, expanded to all transit modes.
* **Non-Negotiable Constraints:**
  * **Always Free & Ad-Free:** No subscriptions, paywalls, or ad SDKs. All third-party libraries and map assets must use open-source or zero-cost perpetual tiers (no metered per-user billing traps).
  * **Local-First & Account-Free (v1):** Zero login walls, zero cloud servers, zero telemetry. All user data resides strictly on-device in SQLite, with full JSON/GPX export for personal backups.
  * **Battery-Conscious Automation:** Background location detection must minimize wake-ups and route uncertain trips through a review inbox rather than auto-polluting the user's map.

---

## 2. Zero-Cost & Offline-First Tech Stack
Because the app is **always free with no recurring server budget**, metered commercial map SDKs (which charge per monthly active user) carry financial risk if adoption scales. Instead, v1 uses a 100% open-source, offline-capable stack:

| Layer | Technology Choice | Rationale |
| :--- | :--- | :--- |
| **Language & UI** | **Kotlin** + **Jetpack Compose** (Material 3) | Declarative dark-mode UI, smooth sheet transitions, and native `GraphicsLayer` bitmap export for share cards. |
| **3D Globe Engine** | **MapLibre Native for Android** | Open-source SDK supporting native 3D globe projection (`setProjection`), custom dark vector themes, and hardware-accelerated polylines with zero MAU fees. |
| **Map Tiles** | **OpenFreeMap** + Bundled **PMTiles** | Free, open-source vector tile hosting paired with an offline low-zoom world PMTiles file bundled in the APK so the globe works at 35,000 ft with zero internet. |
| **Local Database** | **Room (SQLite)** + **Jetpack DataStore** | Fast local persistence for trips, legs, cached stats, and user preferences. |
| **Offline Geo-Lookup** | Bundled SQLite Asset (**OurAirports** + **GeoNames**) | ~15 MB pre-packaged read-only database containing global airports, major train stations, cities, and country bounding polygons for instant offline autocomplete and reverse geocoding. |
| **Background Engine** | **Activity Recognition API** + **WorkManager** + **Foreground Service** | Event-driven trip recording that sleeps during stationary periods and activates only during sustained vehicular transit. |

---

## 3. Core User Flows & Screen Specifications

### 3.1 Screen A: The 3D Globe (Home Screen)
* **Visual Aesthetic:** Full-bleed dark-mode 3D globe (ocean `ground`, landmasses `navy`, subtle borders `line`) with a soft atmospheric horizon glow in `blue`.
* **Route Rendering (Color-Coded by Transit Mode):** UI colors and line styles are defined in `ui.md` §3.2 and are authoritative there.
  * **Flights (`FLIGHT`):** Solid `flight-tint` **Great Circle arcs**, lifted slightly off the globe surface with a soft glow.
  * **Trains / Rail (`TRAIN`):** Solid `orange` station-to-station or recorded tracks.
  * **Road Trips (`CAR` / `BUS`):** Solid `green` polylines following recorded GPS paths.
  * **Ferries / Sea (`FERRY`):** Dashed (5 on, 5 off) `ferry` maritime paths.
* **Interactive Controls:**
  * **Year & Mode Filter Bar:** Floating top pill allowing instant filtering (`All Time`, `2026`, `2025`... + toggle chips per transit mode).
  * **Pending Trips Badge:** Top-right pill showing the count of unreviewed auto-detected trips (e.g., `2 New Trips`).
  * **Draggable Bottom Sheet:** Collapsed state displays quick lifetime counters; expanded state reveals the chronological **Trip Feed** with search and grouping.
  * **Primary FAB (`+`):** Opens the **Add & Import Hub**.

### 3.2 Screen B: Travel Passport (Stats & "Wrapped" View)
* **Passport Header Card:** Personalized digital passport cover featuring User Alias, Home Base city, Total Countries/Territories Unlocked, and Total Distance.
* **Telemetry Modules:**
  * **Lifetime Totals Grid:** Total Distance (`km` / `mi`), Total Time in Transit, Total Legs Completed, and Furthest Single Journey.
  * **Mode Breakdown Bar:** Proportional horizontal stacked bar comparing distance and hours across Flight, Train, Car, Bus, and Ferry.
  * **Top Records & Leaderboards (Personal):** Top 5 Visited Cities/Airports, Most Visited Country, Longest Continuous Trip, and Yearly Travel Streak.
* **Share Card Generator:**
  * Renders high-contrast **9:16 (Stories)** or **4:5 (Feed)** summary graphics featuring a rendered snapshot of the user's 3D globe route web alongside their top 4 stats, exported via Android's native `Intent.ACTION_SEND`.

### 3.3 Screen C: Add & Import Hub
1. **Quick Manual Entry:**
   * Select Transit Mode (`Flight`, `Train`, `Car`, `Bus`, `Ferry`, `Other`).
   * Origin & Destination search fields querying the bundled offline OurAirports/GeoNames SQLite database.
   * Date/Time pickers + optional metadata (Carrier/Operator, Vehicle/Aircraft model, Seat/Cabin class, Notes).
   * Auto-calculates distance (Haversine Great Circle distance for flights; estimated or routed distance for ground/sea if no polyline is provided).
2. **Bulk & File Importers (via `ActivityResultContracts.OpenDocument`):**
   * **Google Takeout / Timeline JSON:** Parses `Semantic Location History` / `Records.json` activity segments (`FLYING`, `IN_TRAIN`, `IN_PASSENGER_VEHICLE`, `IN_FERRY`) with a preview checklist before saving.
   * **GPX / KML / GeoJSON:** Imports raw GPS tracks from external devices, simplifies point density using the Ramer-Douglas-Peucker algorithm, and converts to an encoded polyline.
   * **Photo EXIF Scanner:** Scans local gallery timestamps and GPS metadata via Android Photo Picker to detect multi-day or out-of-town clusters and suggest historical trips.
   * **Full Local Backup / Restore:** Exports and imports the entire Passport SQLite dataset as a portable `.json` archive so users can migrate phones without cloud accounts.

### 3.4 Screen D: Trip Detection Inbox (Location Permission Flow)
* **Prominent Privacy Disclosure:** Prior to requesting `ACCESS_FINE_LOCATION` and `ACCESS_BACKGROUND_LOCATION`, present a dedicated plain-English disclosure screen stating:
  * *"Your location history never leaves this device."*
  * *"We only record journeys exceeding 30 km (18 mi) so daily commutes and errands are ignored."*
* **Battery-Efficient Detection State Machine:**
  1. **Idle State:** `ActivityRecognitionClient` listens passively for `IN_VEHICLE` transitions with near-zero battery impact.
  2. **Candidate Verification:** When `IN_VEHICLE` sustains for >10 minutes and displacement exceeds 15 km, promote to active tracking (`FusedLocationProviderClient` at 60-second intervals via a lightweight Foreground Service).
  3. **Finalization & Filtering:** When stationary (`STILL` / `WALKING`) for >30 minutes, verify total trip distance $\ge 30\text{ km}$. Reverse-geocode origin/destination offline and place into the **Review Inbox**.
* **User Triage Action:** User opens a pending trip $\rightarrow$ confirms the exact transit mode (e.g., distinguishing *Train* vs. *Car*) $\rightarrow$ taps **Save to Passport** or **Discard**.

---

## 4. Local Data Schema (Room / SQLite)

### `trips` (Optional Parent Container, e.g., "Summer Eurotrip 2026")
| Column | Type | Description |
| :--- | :--- | :--- |
| `id` | `LONG (PK)` | Auto-generated primary key |
| `name` | `TEXT` | User-defined trip title |
| `startDate` | `LONG` | Epoch milliseconds |
| `endDate` | `LONG` | Epoch milliseconds |
| `notes` | `TEXT?` | Optional trip journal notes |

### `trip_legs` (Core Atomic Journey Unit)
| Column | Type | Description |
| :--- | :--- | :--- |
| `id` | `LONG (PK)` | Auto-generated primary key |
| `tripId` | `LONG? (FK)` | Optional link to parent `trips` table |
| `mode` | `TEXT` | `FLIGHT`, `TRAIN`, `CAR`, `BUS`, `FERRY`, `OTHER` |
| `source` | `TEXT` | `MANUAL`, `AUTO_GPS`, `GPX`, `TAKEOUT`, `PHOTO_EXIF` |
| `status` | `TEXT` | `CONFIRMED` or `PENDING_REVIEW` |
| `originName` | `TEXT` | Human-readable start city/station/airport |
| `originCode` | `TEXT?` | IATA/station code (e.g., `JFK`, `BOS`) |
| `originCountryIso` | `TEXT` | ISO 3166-1 alpha-2 code (e.g., `US`, `JP`) |
| `originLat` / `originLng` | `REAL` | Start coordinates |
| `destName` | `TEXT` | Human-readable destination name |
| `destCode` | `TEXT?` | IATA/station code |
| `destCountryIso` | `TEXT` | ISO 3166-1 alpha-2 code |
| `destLat` / `destLng` | `REAL` | End coordinates |
| `departureTimestamp` | `LONG` | Epoch milliseconds |
| `arrivalTimestamp` | `LONG` | Epoch milliseconds |
| `distanceMeters` | `REAL` | Total distance in meters |
| `operatorName` | `TEXT?` | Airline, rail operator, or carrier |
| `vehicleModel` | `TEXT?` | Aircraft type, train class, or vehicle name |
| `seatOrCabin` | `TEXT?` | Seat number or cabin class |
| `encodedPolyline` | `TEXT?` | Google Encoded Polyline string (`null` for point-to-point arcs) |

### `visited_places` (Materialized Summary Table)
| Column | Type | Description |
| :--- | :--- | :--- |
| `placeId` | `TEXT (PK)` | Unique GeoNames/OurAirports identifier |
| `name` | `TEXT` | City or airport name |
| `countryIso` | `TEXT` | ISO country code |
| `adminRegion` | `TEXT?` | State, province, or prefecture |
| `lat` / `lng` | `REAL` | Coordinates for map pin clustering |
| `visitCount` | `INTEGER` | Total arrivals/departures logged |
| `firstVisited` / `lastVisited` | `LONG` | Epoch milliseconds |

---

## 5. Edge Cases & Technical Safeguards
1. **Airplane Mode & High-Altitude GPS Dropouts:** Commercial aircraft block GPS signals or trigger speed anomalies. If the detector observes sustained speeds $>350\text{ km/h}$ or a multi-hour signal gap terminating near a known airport in the offline database, the app automatically classifies the leg as `FLIGHT` and renders a clean Great Circle arc rather than jagged GPS artifacts.
2. **Database Bloat from Long GPS Tracks:** Raw 1Hz–0.016Hz GPS logs over a multi-day road trip can accumulate tens of thousands of points. Upon trip completion, run **Ramer-Douglas-Peucker path simplification** (tolerance $\approx 25\text{ meters}$) before encoding the polyline—cutting storage footprint by ~90% with zero visual degradation on the 3D globe.
3. **Google Play Store Background Location Compliance:** Using `ACCESS_BACKGROUND_LOCATION` requires strict policy adherence. Display a persistent, low-priority notification while actively recording a long journey (which satisfies Android Foreground Service requirements and prevents aggressive OEM battery killers from terminating tracking) alongside a master pause toggle in Settings.

---

## 6. Development Milestones
* **Milestone 1 — Core Data & Offline Lookup:** Implement Room database schema, bundle pre-indexed OurAirports/GeoNames SQLite asset, and build the Quick Manual Entry flow.
* **Milestone 2 — 3D Dark-Mode Globe:** Integrate MapLibre Native with 3D globe projection, custom dark style JSON, offline fallback PMTiles, Great Circle arc interpolation, and mode-colored polyline rendering.
* **Milestone 3 — Passport Stats & Importers:** Build the aggregation engine, Travel Passport screen, shareable image generator, GPX/Takeout parsers, and full JSON backup/restore.
* **Milestone 4 — Background Trip Detection:** Implement Activity Recognition transitions, Foreground Location Service, Ramer-Douglas-Peucker simplification, and the Pending Trip Review Inbox.