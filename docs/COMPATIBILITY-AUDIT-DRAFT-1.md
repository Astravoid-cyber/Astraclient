# ASTRACLIENT Compatibility Audit — Draft 1

**Audit date:** 2026-12-22  
**Target:** Minecraft Java 26.2 + Fabric  
**Evidence:** filenames and embedded metadata recorded in `REFERENCE-PACK-AUDIT.md`, plus current Fabric documentation and release listings.  
**Status:** Static review only — no game launch or runtime compatibility test has been performed.

## 1. Baseline confirmed from upstream sources

- Fabric's 26.2 announcement identifies Fabric Loader 0.19.3 as the stable loader at publication and recommends Loom 1.17 / Gradle 9.5.1 for developers. Check the Fabric installer for the current stable loader before creating the instance.
- Fabric API has a 26.2 release line; the listed 0.161.2+26.2 release is dated 2026-12-13. The archive includes `fabric-api-0.161.2+26.2.jar`, which matches that release identifier.
- Fabric Loader reads each JAR's `fabric.mod.json` to identify its mod ID, environment, entrypoints and dependencies. Required dependencies must be satisfied; declared conflicts/breaks matter too.

Sources:
- https://fabricmc.net/2026/06/15/262.html
- https://modrinth.com/mod/fabric-api/changelog?g=26.2&l=fabric
- https://docs.fabricmc.net/develop/loader/fabric-mod-json

## 2. Version strings needing individual verification

These entries have filenames that name a game version other than 26.2. This is a **review queue**, not proof they are incompatible: a mod can support multiple versions, but its actual metadata and release page must confirm that.

| JAR | Filename version clue | Action |
|---|---|---|
| `asynclogger-2.2.3+26.1.2-fabric.jar` | 26.1.2 | Verify supported game-version range |
| `betternightvision-1.0.7+26.3-fabric.jar` | 26.3 | Verify 26.2 support; otherwise exclude |
| `cull-fewer-leaves-1.1.3+26.1-fabric.jar` | 26.1 | Verify 26.2 support |
| `droppeditemtweaks-2.0.3+26.3-fabric.jar` | 26.3 | Verify 26.2 support |
| `FastServerPings-1.1.5+26.4.jar` | 26.4 | Verify 26.2 support; otherwise exclude |
| `rendertweaks-2.4.1+26.4-fabric.jar` | 26.4 | Verify 26.2 support; otherwise exclude |
| `sciophobia-2.0.2+26.3-fabric.jar` | 26.3 | Verify 26.2 support |
| `scrolltweaks-1.0.7+26.1.2-fabric.jar` | 26.1.2 | Verify supported game-version range |
| `secureskins-1.0.1+26.1.1-fabric.jar` | 26.1.1 | Verify supported game-version range |
| `slipstream-26.3-fabric-0.2.0.jar` | 26.3 | Verify 26.2 support; otherwise exclude |

Also inspect entries whose filenames do not make the target version clear, including `architectury`, `collective`, `gla`, `hotwire`, `macos-input-fixes`, `scalablelux`, `WindowsPriorityBoost`, and all JARs whose metadata could not be parsed.

## 3. Candidate groups for the first test profile

These are candidates to test, not a declaration that every item should be enabled together.

### A. Performance-focused candidates
- Sodium
- Lithium
- FerriteCore
- ModernFix
- ImmediatelyFast
- EntityCulling
- ScalableLux
- C2ME (alpha build in the supplied archive; isolate and test carefully)

The supplied inventory could not parse metadata for Sodium, Sodium Extra and ImmediatelyFast. Verify their exact IDs, versions, dependencies and 26.2 release support before selecting them. C2ME is an alpha build, so keep it out of the initial baseline until a separate test shows it is stable.

VMP is primarily a multiplayer/server performance candidate; do not assume it improves a solo client. Benchmark it only if the intended play mode needs it.

### B. Visual and rendering options — opt-in, conservative defaults
- Iris and shader-related additions
- BetterGrass / Continuity
- Dynamic Lights
- Entity model/texture/sound feature mods
- Skyboxify / Smooth Skies
- Blur and particle effects

For the Vega 3 laptop profile, begin with shaders off, reduced particles, no extra blur, and modest render distance. Add visual options one at a time and measure frame-time/FPS impact.

### C. HUD and interface overlap review
Potentially overlapping HUD/UI entries include:
- EvergreenHUD
- VanillaHUD
- uku's Armor HUD
- Detail Armor Bar Reconstructed
- Better Mount HUD
- EffectTimerPlus
- Status Effect Bars
- Shield Status
- PolyCrosshair
- Overlay Tweaks
- Better Screens / EclipseUI

Do not enable all overlapping HUD providers by default. Choose one main HUD foundation, then add only the specific indicators that are missing. Check for duplicate armor, mount, effect, shield, crosshair and status displays.

### D. Libraries and configuration dependencies
The archive includes libraries/config frameworks such as Architectury, Cloth Config, Fabric Language Kotlin, Fzzy Config, MidnightLib, LibJF, Resourceful Config, YACL, UniLib, WalksyLib, TCDCommons and others.

Do not remove a library just because it has no visible in-game feature. First check every selected mod's `depends`, `recommends`, nested JARs and version ranges. Include only dependencies needed by the chosen set.

## 4. Initial laptop test profile

Hardware target recorded for this project: Ryzen 3 3200U, Radeon Vega 3 integrated graphics, 20 GB RAM, Windows 11.

Start with a deliberately light profile:
- Allocate 4 GB RAM initially; increase only if logs and memory use show a real need.
- Shaders off.
- Render distance: 6–8 chunks for the first benchmark.
- Simulation distance: 4–5 chunks.
- Particles: decreased.
- Clouds: off or fast.
- Entity distance: reduced.
- Keep the default resource pack and avoid high-resolution packs.
- Test at the laptop's normal display resolution first; reduce resolution only as a separate benchmark.
- Keep a clean copy of the instance and world before adding or updating mods.

Record average FPS, 1% lows if available, memory use, load time and any crash log. Compare the same world, location, camera direction and settings for every test.

## 5. Test order

1. Create a clean 26.2 Fabric instance with the current stable Loader and the matching Fabric API.
2. Launch once with no extra mods; confirm the base instance works.
3. Add only verified core performance mods in a small batch.
4. Launch and inspect `latest.log` and crash reports.
5. Add one HUD/UI group; check for duplicate elements and layout collisions.
6. Add visual mods one at a time; benchmark after each addition.
7. Add remaining utility mods in small batches.
8. Verify multiplayer/server requirements separately; client-only mods and server-required mods are not interchangeable.
9. Export a reproducible manifest with exact filenames, versions, source links, and licence/attribution notes.

## 6. Release gates

A mod may enter the first public pack only when:
- its exact 26.2 compatibility is confirmed;
- required dependencies are present and compatible;
- no unresolved conflict or crash is known;
- its client/server environment is appropriate;
- redistribution terms permit inclusion (or the pack uses a compliant download-on-install workflow);
- it passes the test profile without unacceptable performance regression.

## 7. Important limitations

This audit does not certify that the 142 JARs work together. Filename version tags are clues, not authoritative compatibility declarations. A successful metadata parse also does not prove runtime stability. The next technical step is to inspect every selected JAR's actual `fabric.mod.json`, resolve dependencies, and then test a small curated set in a clean instance.
