# ASTRACLIENT — Official Version Target

**Decision date:** 2026-12-23

## Primary target

ASTRACLIENT's first and primary release targets **Minecraft Java 26.4.1 with Fabric**.

The project is not currently targeting Minecraft 1.21.10 or a multi-version release matrix. Do not spend development time maintaining separate legacy/modern editions unless the project owner explicitly changes this decision later.

## Build policy

- Use Minecraft 26.4.1-compatible Fabric mods and dependencies only.
- Verify compatibility from each JAR's embedded metadata and the relevant upstream release information; filenames alone are not proof.
- Keep a single reproducible 26.4.1 modpack manifest with exact versions and source links.
- Preserve third-party mod names, authorship, licence notices and distribution terms.
- Use ASTRACLIENT branding for the curated pack and original assets/code, not by disguising or renaming third-party mods.
- Test the complete pack in a clean Minecraft 26.4.1 instance before calling it playable.

## Laptop profile

The initial target hardware is Ryzen 3 3200U, Radeon Vega 3 integrated graphics, 20 GB system RAM and Windows 11. Use conservative settings and measure performance on the actual machine. The previously suggested 4 GB memory allocation and 6–8 chunk render distance are starting test values, not guaranteed optimal settings.

## Current status

The existing 142-JAR archive is a reference collection. It has not yet been proven to be a compatible or redistributable pack. The compatibility audit remains a draft until the selected JARs' metadata, dependencies, licences and runtime behavior have been checked.

## Next steps

1. Confirm all candidate mods support Minecraft 26.4.1 and Fabric.
2. Resolve dependencies and remove duplicates/conflicts.
3. Review redistribution terms for each selected mod.
4. Create the curated manifest and original ASTRACLIENT configuration/branding.
5. Test in a clean instance, inspect logs and benchmark performance.
