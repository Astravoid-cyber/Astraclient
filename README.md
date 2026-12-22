# ASTRACLIENT

**A performance-conscious Minecraft Java client mod for Fabric.**

ASTRACLIENT is an independently developed client-side mod with its own settings, HUD widgets and performance profiles. It is not a renamed copy of a third-party client or mod.

## Current target

| Item | Target |
|---|---|
| Minecraft | Java Edition 26.2 |
| Loader | Fabric |
| Java | 25 |
| Project type | Client-side Fabric mod |
| Priorities | Stability, performance, useful utilities and a clean interface |

## Current implementation

**Pre-release / under construction.**

- Right Shift opens the ASTRACLIENT settings screen.
- Performance profiles: MAXIMUM_FPS, LOW, BALANCED, HIGH, ULTRA and CUSTOM.
- Performance profiles adjust selected vanilla graphics options.
- The first profile application saves an ASTRACLIENT-owned snapshot of the original graphics values; CUSTOM restores that snapshot.
- HUD profiles: MINIMAL, PVP, SURVIVAL, STREAMER and CUSTOM.
- FPS and XYZ coordinate HUD widgets.
- Custom profile supports independently toggling the FPS and coordinate widgets.
- HUD widget settings and selected profiles persist in the ASTRACLIENT config.

The current HUD uses simple fixed positions and text rendering. A draggable editor, additional widgets and the custom menu are not implemented yet.

## Build

The repository's GitHub Actions workflow builds the mod using Java 25 and Gradle 9.9.4.

1. Open the repository's **Actions** tab.
2. Select the latest successful **Build ASTRACLIENT** run.
3. Under **Artifacts**, download `astraclient-minecraft-26.2`.
4. Use a Minecraft 26.2 Fabric instance with a compatible Fabric Loader and Fabric API.

The artifact is a CI build, not a promise of runtime-tested compatibility. Back up your instance before testing pre-release builds.

## Development status

See [Implementation Status](docs/IMPLEMENTATION-STATUS.md) for implemented features, CI results and what still needs in-game testing.

## Design principles

1. Verify Minecraft 26.2 support and Fabric API compatibility before adding features.
2. Prioritise measured performance; avoid expensive rendering and unnecessary background work.
3. Keep the HUD clean, configurable and free of overlapping widgets.
4. Preserve third-party names, authorship, licence notices and required credits. Redistribution depends on each project's licence and terms.
5. Implement ASTRACLIENT modules independently and do not copy third-party source or assets without permission.
6. Mark features complete only after build and runtime verification.

## Bug reports

Include Minecraft, Fabric Loader, Fabric API and Java versions, the ASTRACLIENT build, reproduction steps and relevant `latest.log` or crash report. Remove personal information before sharing logs.

## Disclaimer

ASTRACLIENT is an independent project, not an official Minecraft, Mojang, Microsoft, Fabric or third-party mod project. Third-party projects remain the property of their respective authors.
