# ASTRACLIENT Implementation Status

Target: Minecraft Java 26.2 + Fabric

## Milestone 1 — Project foundation

Implemented in source:
- Fabric Loom project configuration aligned with the official Fabric 26.2 example.
- Main and client entrypoints.
- ASTRACLIENT-owned configuration directory.
- Persistent performance and HUD profile identifiers, stored independently.
- Safe defaults when settings are missing or invalid.
- Temporary-file save followed by atomic replacement where supported.
- GitHub Actions build workflow using Java 25 and Gradle 9.9.4.
- Initial in-game ASTRACLIENT settings screen.
- Right Shift keybind to open the settings screen while the client is running.
- Click-to-cycle performance and HUD profile selectors; selections save immediately.
- English translations for the keybind and its Controls category.

## Milestone 2 — First performance-profile implementation

Implemented in source:
- Performance profiles now change actual Minecraft 26.2 graphics options.
- Profiles control render distance, simulation distance, entity distance, graphics preset, clouds, particles, ambient occlusion, entity shadows, biome blending, weather radius, chunk fade, and anisotropic filtering.
- The first non-CUSTOM profile saves a separate ASTRACLIENT-owned snapshot of the user's original values.
- Selecting CUSTOM restores that saved snapshot rather than guessing at defaults.
- Graphics settings are saved through Minecraft's own options save method.
- The manager uses Minecraft's option objects rather than editing options.txt directly.

Profile tuning is a starting point, not a guaranteed FPS result. MAXIMUM_FPS and LOW are intentionally conservative; HIGH and ULTRA increase visual load. The best setting depends on the world, resource packs, other mods, and device temperature.

## Verification status

- Source and build files committed: yes.
- Previous GitHub Actions build: passed on Java 25 / Gradle 9.9.4 (run 51079917807).
- Performance profile implementation committed: yes.
- Build after performance implementation: pending.
- Build artifact uploaded by CI: no.
- Local Gradle build executed: no.
- Minecraft client launch test: no.
- In-game profile switching and baseline restoration test: no.

A successful CI build confirms compilation and packaging only. It does not prove runtime behaviour or FPS improvement. The profile manager must pass a new CI build and then be tested in Minecraft before being treated as fully verified.
