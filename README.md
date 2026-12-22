# ASTRACLIENT

**A curated Minecraft Java 26.2 Fabric modpack.**

ASTRACLIENT aims to deliver a polished, configurable Minecraft experience that stays responsive on modest hardware. It is a modpack with its own identity—not a renamed copy of third-party mods.

## Current target

| Item | Target |
|---|---|
| Minecraft | Java Edition 26.2 |
| Loader | Fabric |
| Product | Ready-to-play modpack |
| Priorities | Stability, performance, useful features, clean UI |
| Initial hardware profile | Ryzen 3 3200U, Radeon Vega 3, 20 GB RAM, Windows 11 |

## Status

**Pre-release / under construction.** This repository currently contains planning and audit documents. It does not yet contain a verified playable modpack.

- [Version target](docs/VERSION-TARGET.md)
- [Reference pack audit](docs/REFERENCE-PACK-AUDIT.md)
- [Compatibility audit draft](docs/COMPATIBILITY-AUDIT-DRAFT-1.md)
- [Reference and development plan](docs/ASTRACLIENT-REFERENCE-PLAN.md)

## Design principles

1. Verify Minecraft 26.2 support, Fabric compatibility, dependencies, conflicts and client/server requirements before including a mod.
2. Prioritise measured performance. Shaders and expensive visual effects should be optional.
3. Keep the HUD clean, configurable and free of duplicate indicators.
4. Preserve third-party names, authorship, licence notices and required credits. Redistribution depends on each project's licence and terms.
5. Create ASTRACLIENT branding and original modules independently.
6. Mark features complete only after testing in a clean instance.

## Planned layout

- `docs/` — decisions, compatibility notes, test records and credits
- `pack/` — curated manifest and launcher export after validation
- `config/` — tested default configurations
- `assets/` — original ASTRACLIENT branding
- `src/` — independently developed ASTRACLIENT components, if needed

## Bug reports

Include Minecraft, Fabric Loader and Java versions, pack revision, reproduction steps and relevant `latest.log` or crash report. Remove personal information before sharing logs.

## Disclaimer

ASTRACLIENT is an independent project, not an official Minecraft, Mojang, Microsoft, Fabric or third-party mod project. Third-party projects remain the property of their respective authors.
