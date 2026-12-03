# AGENTS.md — Milemark

Instructions for coding agents working in this repository. Read this file before
changing anything.

## What this project is

Milemark is an Android v1.0 multi-modal travel passport and 3D globe: Jetpack
Compose + Material 3, Room, MapLibre with a dark globe, offline-first, always
free, ad-free, account-free and telemetry-free.

Sources of truth:

- `design.md` — product, data schema, detection rules, tech stack.
- `ui.md` — visual language, components, screens, states, motion, accessibility.
- `Todo.md` — the only task tracker. `todo.md` is a symlink to it.
- `AGENTS.md` — this file: how to work.

## Working rules

1. **Ask, don't assume.** When a requirement, product detail, design choice,
   wording, data decision or release detail is ambiguous, ask the user with the
   available question tool and wait. Do not silently pick an option. Routine
   engineering defaults (patch versions of already-chosen libraries, formatting,
   private helper names) do not need a question.
2. **One commit per task.** Every checkbox in `Todo.md` is one task and one
   commit. Do not batch unrelated tasks.
3. **Push at sub-milestone boundaries.** When the last task of a sub-milestone
   (for example `1.3`) is `[x]`, pull, rebase and push to `origin/main`. Never
   force-push and never rewrite pushed history.
4. **Keep `Todo.md` current.** Mark `[~]` when starting a task, `[x]` when it is
   done, and update the same commit. If a task is blocked, leave `[ ]` and note
   the blocking decision. Never mark a task done unless its `done when` check
   actually passes.
5. **Milestones stay granular.** Keep the three-level shape: milestone,
   sub-milestone, one-action task. When adding work, split it until each task is
   finishable and verifiable in one sitting. Add a `done when` clause.
6. **No product changes without a task.** If work is needed that is not in
   `Todo.md`, add the task first (ask if its scope is unclear), then do it.
7. **Never add** telemetry, analytics, crash reporting, ads, accounts, sign-in,
   paywalls, subscriptions or metered services. The product is free and local.
8. **Offline first.** No screen may block on the network. Map tiles, place
   lookup and stats must work with zero connectivity.
9. **Respect the documents.** `ui.md` governs UI; `design.md` governs product
   and data. Where they conflict, do not guess — the Open Decisions in
   `Todo.md` must be resolved first.
10. **Resolve Open Decisions with the user.** Never close one by choosing an
    option. Ask, record the answer in `Todo.md`, then implement.

## Task workflow

1. Read `Todo.md` and pick the next unchecked task in the current milestone.
2. Flip `[ ]` to `[~]` and commit that change with the work in progress (or as
   the first commit of the task).
3. Make the smallest change that satisfies the task's `done when` clause.
4. Build and test: `./gradlew :app:assembleDebug` and the relevant unit tests.
5. Flip `[~]` to `[x]` in `Todo.md`.
6. Commit with the task id in the message.
7. If that was the last task of the sub-milestone: `git pull --rebase`, then
   `git push origin main`.

## Commit format

```
<type>(<task-id>): <imperative summary>
```

Types: `feat`, `fix`, `refactor`, `test`, `docs`, `build`, `chore`.
Examples:

- `feat(1.7.1): add haversine distance`
- `test(1.7.2): cover haversine with known pairs`
- `docs(0.1.4): add AGENTS.md working rules`

Keep the subject under 72 characters. Explain why in the body when it is not
obvious.

## Definition of done

A task is done only when:

- the `done when` clause is satisfied and can be demonstrated;
- `./gradlew :app:assembleDebug` succeeds;
- relevant unit tests pass;
- no accessibility regression is introduced (content descriptions, 44 dp targets);
- `Todo.md` is updated in the same commit.

## Build and test

Once the Gradle project exists:

```bash
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```

## Project layout (target)

```text
app/src/main/java/<package>/       Compose UI, data, domain
app/src/main/res/                  resources, icons, fonts
app/src/main/assets/               bundled geo SQLite, PMTiles, map style
app/src/test/                      unit tests and fixtures
app/schemas/                       exported Room schemas
gradle/libs.versions.toml          version catalog
Todo.md                            task tracker (todo.md is a symlink)
design.md / ui.md                  product and UI specs
```

## Hard constraints

- Local-first, account-free, no cloud servers, no telemetry.
- Always free: every dependency and asset must be open-source or free forever.
- Battery-conscious: passive detection first, active tracking only for
  candidates, everything over 30 km for the review inbox.
- Uncertain trips go to review, never straight to the map.
