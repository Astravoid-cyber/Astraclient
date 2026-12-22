# ASTRACLIENT Implementation Status

Target: Minecraft Java 26.2 + Fabric

## Milestone 1 — Project foundation

Implemented:
- Fabric Loom project configuration for Minecraft 26.2.
- Main and client entrypoints.
- ASTRACLIENT-owned configuration directory.
- Persistent performance and HUD profile identifiers.
- Safe defaults and atomic settings-file replacement where supported.
- GitHub Actions build workflow using Java 25 and Gradle 9.9.4.
- Right Shift keybind and initial in-game settings screen.
- English keybind/category translations.

## Milestone 2 — Performance profiles

Implemented:
- MAXIMUM_FPS, LOW, BALANCED, HIGH, ULTRA and CUSTOM profiles.
- Profiles apply Minecraft graphics options through their OptionInstance APIs.
- Controls include render and simulation distance, entity distance, graphics preset, clouds, particles, ambient occlusion, entity shadows, biome blend, weather radius, chunk fade and anisotropic filtering.
- Original values are saved to a separate ASTRACLIENT baseline file before the first preset is applied.
- CUSTOM restores the saved baseline.
- Minecraft's own options save method persists the changed values.

The profile values are starting presets, not guaranteed FPS results. Performance must be measured in-game on the target device.

## Milestone 3 — First HUD widgets

Implemented:
- A named Fabric HUD layer registered through HudElementRegistry.
- FPS text widget.
- Player XYZ coordinate text widget.
- Profile-driven visibility:
  - MINIMAL: FPS.
  - PVP: FPS and coordinates.
  - SURVIVAL: coordinates.
  - STREAMER: FPS and coordinates.
  - CUSTOM: independently configured FPS and coordinate widgets.
- FPS and coordinate widget toggles are available in the settings screen and persist in ASTRACLIENT's own configuration.
- Choosing an individual widget toggle switches the HUD profile to CUSTOM.
- Widgets use fixed, separated anchors and text-only rendering to keep per-frame work small.
- The layer checks the 26.2 HUD hidden state and does not render without a player/world.

This is the first HUD foundation, not the final draggable HUD editor. Widget positioning, scale, styling, independent toggles and saved custom layouts remain planned.

## CI and artifact verification

- HUD foundation build commit: 65872c115b1dec0368237cf29047f273abb33f4c; GitHub Actions run 51082067271 compiled and packaged successfully.
- Custom HUD widget controls build commit: 900622cb0afaca4b4e7e1affca0fb588d46f4e6b; GitHub Actions run 51082429295 completed its build and artifact-upload steps successfully.
- The workflow uploaded the artifact named `astraclient-minecraft-26.2` for both successful milestones.
- Latest artifact size reported by GitHub: 18,763 bytes.
- Latest artifact retention expiry reported by GitHub: 2027-01-05.
- Build artifact upload is now part of the workflow.

## Not yet verified

- Minecraft client launch and in-game behaviour.
- Performance profile switching and baseline restoration in a live game.
- HUD visibility and layout in a live game.
- Actual FPS improvement on the target laptop.
- Compatibility with other mods, resource packs and shaders.

A successful CI build proves source compilation and packaging. It does not prove runtime behaviour or performance. Do not describe untested runtime features as verified.
