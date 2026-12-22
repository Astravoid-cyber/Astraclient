# ASTRACLIENT Implementation Status

Target: Minecraft Java 26.2 + Fabric

## Milestone 1 — Project foundation

Implemented in source:
- Fabric Loom project configuration based on the official Fabric example project for Minecraft 26.2.
- Main and client entrypoints.
- ASTRACLIENT-owned configuration directory.
- Persistent performance and HUD profile identifiers, stored independently.
- Safe defaults when settings are missing or invalid.
- Temporary-file save followed by atomic replacement where supported.
- GitHub Actions build workflow using Java 25 and Gradle 9.9.4.
- Initial in-game ASTRACLIENT settings screen.
- Right Shift keybind to open the settings screen while the client is running.
- Click-to-cycle performance and HUD profile selectors; selections save immediately.

Important limitations:
- The performance and HUD selectors currently save profile identifiers only. They do not yet apply graphics changes or render different HUD layouts.
- The settings screen is a functional first UI pass, not the finished visual design.
- The custom main menu, performance controls, HUD widgets/editor, and other roadmap systems are not implemented yet.

## Verification status

- Source and build files committed: yes.
- Initial GitHub Actions build: failed during resource processing because the Gradle resource-expansion closure was not configuration-cache safe.
- Gradle resource-expansion fix: committed; verification of the fixed build is pending.
- Java compilation of the new settings screen: pending CI result.
- Local Gradle build executed: no.
- Minecraft client launch test: no.
- In-game settings persistence test: no.

A profile identifier is not an optimisation by itself. Performance profiles must only be marked functional after their controls are connected to real settings and tested in-game.
