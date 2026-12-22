# ASTRACLIENT — Reference and Development Plan

## Project goal

ASTRACLIENT is a ready-to-play Minecraft Java modpack with a distinct identity, carefully selected features, sensible default configuration, and performance tuned for the target laptop.

The intended target is Minecraft Java 26.2. Confirm the exact Minecraft and Fabric Loader versions against the actual mod files before building or publishing.

## Reference collection

The supplied archive was described as containing 142 JAR files. Treat those files as a feature and compatibility reference—not as permission to copy, rename, repackage, or claim ownership of third-party mods.

Do not infer individual mod names, versions, authors, dependencies, or licences from the count alone. Inventory the actual archive and inspect each embedded mod descriptor.

## Required workflow

1. Inventory every JAR using its metadata and embedded mod descriptor where available.
2. Record each mod's actual name, mod ID, version, author, licence, dependencies, supported Minecraft versions, and purpose.
3. Group the collection by user-facing feature, including performance, visuals, HUD, navigation, accessibility, interface, and quality of life.
4. Check duplicate functionality, dependency conflicts, loader compatibility, and likely performance costs.
5. Include existing mods only when their licences and redistribution terms permit it, preserving original identities and required notices.
6. For features needing a distinct ASTRACLIENT identity, develop original code and original assets. Do not disguise copied source code or rename third-party mods.
7. Create coherent ASTRACLIENT branding, configurations, keybind defaults, and setup instructions.
8. Test the assembled pack from a clean instance. Verify launch, promised features, compatibility, and performance before calling it ready.

## Hardware constraints

Previously supplied target hardware:
- AMD Ryzen 3 3200U
- Radeon Vega 3 integrated graphics
- 20 GB system RAM
- 1 TB HDD

Use conservative defaults for integrated graphics and a mechanical hard drive. Avoid enabling every visual feature by default. Measure performance before and after changes and document the test environment.

## Quality requirements

- Stable launch and no unresolved dependency errors.
- Clear, non-overlapping HUD layout with configurable positions and visibility.
- World map available when requested, without unnecessary always-on rendering.
- Performance-oriented defaults suitable for the target hardware.
- Clear controls and configuration documentation.
- No feature marked complete until tested.

## Copyright and attribution

Third-party mods retain their original names, authorship, licences, and notices unless their licence expressly permits different treatment. Check each licence before redistribution. Where redistribution is not permitted or unclear, do not bundle the JAR; provide the official project link and installation guidance instead.

ASTRACLIENT branding applies to the overall modpack and independently developed components. New original modules may use distinct ASTRACLIENT-related names, but must not reuse third-party code or assets without permission.

## Current status

This document is the project brief, not a completed 142-mod audit. The original archive must be available in the working session to produce a verified per-mod inventory and feature map.
