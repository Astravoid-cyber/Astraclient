# ASTRACLIENT Development Roadmap

Target: Minecraft Java 26.2 + Fabric

Status: Phased product roadmap. Items below are planned until implemented and tested. This roadmap does not claim that a playable build currently exists.

## Product principles

- One ASTRACLIENT experience with modular feature groups.
- Independent performance and HUD profiles.
- High customizability without forcing expensive effects on lower-end PCs.
- Every visible control must work; no fake toggles or dead-end buttons.
- Preserve access to normal Minecraft worlds, servers and settings.
- Keep the original OneClient installation untouched.
- Respect third-party licences, attribution, trademarks and distribution terms.
- Validate every dependency and feature against Minecraft 26.2 + Fabric before including it.
- Prefer stable, low-overhead features; benchmark before and after additions.

## Phase 0 — Foundation and verification

**Goal:** Establish a reliable, reproducible 26.2 project before adding the full feature set.

Deliverables:
- Confirm the actual repository structure, build system, Java toolchain and Fabric Loom setup.
- Confirm Minecraft 26.2 mappings, Fabric Loader and Fabric API versions from authoritative release metadata.
- Inspect the reference archive and extract each mod's metadata: mod ID, version, environment, dependencies, breaks/conflicts, nested jars and licence.
- Create a curated compatibility matrix: verified, needs testing, incompatible, unknown.
- Check redistribution terms; link to official download pages where redistribution is not permitted.
- Establish a clean build, launch test and crash-log collection process.
- Keep a separate ASTRACLIENT instance/config path; never alter OneClient.
- Add baseline performance measurements on the target low-end laptop and record test conditions.

Exit criteria:
- Clean reproducible build.
- Project launches to a test world.
- Dependency and licence audit exists.
- Baseline measurements are recorded.

## Phase 1 — Core client shell and settings foundation

**Goal:** Make the client coherent and configurable before feature expansion.

Deliverables:
- ASTRACLIENT main menu with working Play/Singleplayer, Multiplayer, Options and Quit routes.
- Options hub with category navigation.
- Versioned settings schema and safe config persistence.
- Independent performance profiles and HUD profiles.
- Profile save, rename, duplicate, import/export and reset flows for ASTRACLIENT-owned settings.
- Global settings search.
- Keyboard navigation, readable layout and accessibility basics.
- Low-overhead mode: disable optional menu animations, blur and particles.
- Restart-required labels and safe handling for missing optional mods.

Exit criteria:
- All visible buttons work.
- Settings persist after restart.
- Switching performance profiles never changes HUD layouts.
- Invalid or missing optional configuration does not crash the client.

## Phase 2 — Performance and stability

**Goal:** Make a dependable low-end baseline and allow stronger hardware to opt into more.

Deliverables:
- Performance profiles: Maximum FPS, Low, Balanced, High, Ultra and Custom.
- Only expose real settings from verified compatible mods or ASTRACLIENT itself.
- Conservative defaults for integrated graphics and older CPUs.
- Optional expensive visual features off by default in low-end profiles.
- Performance monitor: FPS, frame-time, memory and available system information.
- Benchmark workflow with repeatable scenes and before/after results.
- Crash diagnostics and recovery guidance.
- Avoid unsafe automatic JVM argument changes or unsupported hardware claims.

Exit criteria:
- Each profile tested with documented hardware, world and settings.
- No unsupported FPS promises.
- No known severe regression from the baseline.
- User can revert settings safely.

## Phase 3 — HUD and interface customisation

**Goal:** Deliver the advanced HUD editor as a first-class feature.

Deliverables:
- Per-widget enable/disable and visibility conditions where supported.
- Drag, position, anchors, scale, spacing, alignment and lock controls.
- Per-widget style options: colour, opacity, background, border, text/icon size.
- Collision/overlap prevention and reset controls.
- Saved HUD layouts: Minimal, PvP, Survival, Streamer and Custom.
- HUD preview and safe editing screen.
- Sensible update intervals; hidden widgets should not perform unnecessary work.
- Verify every widget and avoid overlapping duplicate functionality.

Exit criteria:
- HUD layouts persist.
- Widget movement and scaling work at different GUI scales/resolutions.
- No major FPS regression when the HUD is visible.
- Missing widget dependencies are handled gracefully.

## Phase 4 — Visual identity and custom menu

**Goal:** Give ASTRACLIENT a distinctive, lightweight identity.

Deliverables:
- Custom main-menu background and theme system.
- Theme Studio: accent colours, background choices, typography options where supported, transparency and UI scale.
- Configurable transitions, animation, blur and particles.
- Reduced-motion and high-contrast options.
- Custom menu mode for low-end systems.
- Consistent design across main menu, options, HUD editor and manager screens.

Exit criteria:
- Theme settings persist and can be reset.
- Expensive effects are optional.
- Menu remains responsive on low-end hardware.
- No dead-end or placeholder controls.

## Phase 5 — Mod and content management

**Goal:** Give users clear control over installed compatible content.

Deliverables:
- Mod Manager: search, filters, mod details, versions, dependency/conflict display and config entry points.
- Enable/disable only where safe and technically supported; clearly state when restart is required.
- Never delete or replace third-party jars automatically.
- Resource Pack Manager with enable/disable, ordering and compatibility warnings.
- Keybind Manager with conflict detection and search.
- Update Centre that checks official sources and asks before changing files.
- Display credits and licence information for third-party mods.

Exit criteria:
- Mod information matches actual installed metadata.
- Unsafe dependency removal is prevented.
- Updates never silently overwrite user files.
- Resource packs and keybinds can be managed without corrupting configuration.

## Phase 6 — World, map and gameplay utilities

**Goal:** Add useful in-game tools without bloating the core.

Deliverables:
- Full-screen world map and optional minimap, only through verified compatible implementations.
- Waypoints, markers and coordinate tools.
- Toggle Sprint/Sneak and Smooth Zoom where compatible.
- Fullbright only where permitted by the intended server rules and implemented transparently.
- Chat improvements and configurable chat display.
- World/map controls in their own settings category.
- Ensure multiplayer/server compatibility and do not bypass server restrictions.

Exit criteria:
- World/map data behaves correctly across worlds and dimensions.
- Waypoints do not leak between unrelated saves unless the user explicitly chooses shared storage.
- Features work on target version and do not create avoidable server issues.

## Phase 7 — Optional extras

**Goal:** Add convenience features after the core is stable.

Deliverables:
- Cosmetics with clear local/online behavior and privacy controls.
- Notification Centre.
- Screenshot gallery and organisation.
- Replay integration only if a compatible, maintained implementation is verified.
- Profile manager for separate play styles or instances.
- Optional support/diagnostics export with private data excluded by default.

Exit criteria:
- Each extra can be disabled independently.
- No required network account for core offline functionality.
- User data and privacy behavior are documented.

## Phase 8 — Quality assurance and release

**Goal:** Produce a trustworthy first public release.

Test matrix:
- Clean install and upgrade from previous ASTRACLIENT configuration.
- Minecraft 26.2 + supported Fabric Loader/API combination.
- Low-end integrated graphics and higher-end hardware.
- Singleplayer and multiplayer.
- Different resolutions and GUI scales.
- Missing optional mods and dependency conflicts.
- Config migration, backup, reset and import/export.
- Crash recovery and diagnostics.
- Performance comparison against the Phase 0 baseline.

Release requirements:
- Reproducible build and documented installation steps.
- Full changelog and known-issues list.
- Third-party credits and licence notices.
- No unverified feature claims.
- No bundled mod unless its licence and distribution terms allow it.
- Preserve a clean rollback path.

## Prioritisation

P0: Phase 0 foundation and compatibility verification.

P1: Phase 1 core shell/settings and Phase 2 performance/stability.

P2: Phase 3 HUD editor and Phase 4 visual identity.

P3: Phase 5 Mod/Resource Pack/Keybind management.

P4: Phase 6 world/map/gameplay utilities.

P5: Phase 7 optional extras, then Phase 8 release hardening.

Phases may overlap only when their dependencies are verified. Do not start adding optional features at the expense of stability or performance.

## Definition of done for every feature

A feature is complete only when:
1. It is implemented in the actual 26.2 project.
2. Its UI controls perform the advertised action.
3. Its settings persist and reset correctly.
4. It handles missing dependencies and invalid config safely.
5. It has been tested in-game.
6. Its performance impact and licence/credit requirements are documented.
