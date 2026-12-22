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

Not yet implemented:
- Custom main menu.
- Options screens and settings UI.
- Actual performance changes for the profile identifiers.
- HUD widgets/editor.
- Mod/resource-pack/keybind managers.
- Map, waypoints, cosmetics, and other optional systems.

## Verification status

- Source and build files committed: yes.
- GitHub Actions build executed: pending.
- Local Gradle build executed: pending.
- Minecraft client launch test: pending.
- In-game settings persistence test: pending.

A profile identifier is not an optimisation by itself. Performance profiles must only be marked functional after their controls are connected to real settings and tested in-game.
