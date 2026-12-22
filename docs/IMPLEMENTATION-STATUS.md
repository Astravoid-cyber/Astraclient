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

Important limitations:
- The performance and HUD selectors currently save profile identifiers only. They do not yet apply graphics changes or render different HUD layouts.
- The settings screen is a functional first UI pass, not the finished visual design.
- The custom main menu, actual performance controls, HUD widgets/editor, and other roadmap systems are not implemented yet.

## Verification status

- Source and build files committed: yes.
- GitHub Actions build: passed on Java 25 / Gradle 9.9.4 (run 51079917807).
- Gradle configuration-cache resource-processing issue: fixed.
- Java compilation and Gradle packaging: passed in CI.
- Build artifact uploaded by CI: no.
- Local Gradle build executed: no.
- Minecraft client launch test: no.
- In-game settings persistence test: no.

A successful CI build confirms that the project compiles and packages. It does not confirm that the mod launches or behaves correctly in Minecraft. A profile identifier is not an optimisation by itself; performance profiles must only be marked functional after their controls are connected to real settings and tested in-game.
