# ASTRACLIENT Customization System

Status: Product specification for Minecraft 26.2 + Fabric. This document describes intended behavior; it is not a claim that the settings UI or profiles are implemented yet.

## Core principle

ASTRACLIENT must support different hardware without splitting into separate editions. Presets are starting points, not restrictions. Every supported setting remains manually adjustable, and users can save their own profiles.

## Built-in performance profiles

| Profile | Goal | Intended defaults |
|---|---|---|
| Potato / Maximum FPS | Older or integrated-graphics systems | Minimal visual effects, conservative render distance, low entity/simulation load, no shaders by default |
| Low | Prioritise smoothness | Lightweight visuals, restrained particles, modest distances |
| Balanced | Everyday play | Middle-ground visuals and performance |
| High | Strong gaming PCs | Higher visual quality and distances where supported |
| Ultra | High-end systems | Highest supported visual settings; optional demanding effects |
| Custom | User control | Uses the user's individual choices without preset overwrites |

Profile labels must not claim guaranteed FPS. Actual performance depends on hardware, world, server, drivers, and other mods.

## Manual settings

### Graphics and rendering
- Render distance and simulation distance
- Graphics quality and biome blend (where exposed by Minecraft)
- Entity distance and particle amount
- Clouds, weather, sky and other optional visual effects
- Dynamic lights and connected textures, where compatible
- Shader selection and shader quality, disabled by default on performance-focused profiles
- VSync and frame-rate cap

### Performance
- Individual supported optimization-mod toggles and options
- Memory allocation guidance (do not silently set unsafe JVM flags)
- Background/resource-intensive features
- Chunk-related options only when exposed by a compatible mod
- A clear explanation when a setting requires restart or world reload

Do not expose settings that the installed mod/version does not actually support. Do not duplicate or conflict with another mod's controls.

### HUD and interface
- Enable/disable each widget independently
- Drag, position, scale, anchor and spacing controls
- Per-widget opacity, background, border and text size where supported
- Hide individual elements and restore defaults
- Separate layouts for different screen sizes if feasible
- Prevent overlap by default; provide a reset-layout action

### Visual identity and quality of life
- Theme/accent colour and UI scale
- Animations, transitions, blur and particles independently configurable
- Sound/notification preferences
- Keybinds and feature toggles
- Optional compact interface mode

## Profile behavior and safety

1. Applying a preset changes only settings owned by ASTRACLIENT or settings explicitly mapped to supported mod APIs/config files.
2. Show a preview or confirmation before changing multiple settings.
3. Never overwrite a user's custom profile when switching presets. Save named profiles and provide import/export of ASTRACLIENT-owned settings.
4. Keep a backup of the previous configuration and provide **Reset ASTRACLIENT settings** separately from deleting user data.
5. Clearly label settings that require a restart.
6. If a mod is missing or incompatible, disable only the dependent control and explain why; do not crash the whole client.
7. Do not promise automatic hardware detection will choose perfect settings. Detection may recommend a starting profile, and the user can override everything.
8. Avoid writing to unrelated Minecraft instances or other clients. ASTRACLIENT must use its own instance/config location.

## Suggested first-run experience

- Offer a hardware-aware recommended starting profile: Maximum FPS, Low, Balanced, High, or Ultra.
- Explain that this is only a recommendation.
- Let the user choose **Customize manually** immediately.
- Include a **Benchmark later** option rather than forcing a benchmark.
- Provide a quick profile switcher in the settings screen.

## Implementation order

1. Define a versioned ASTRACLIENT settings schema and profile files.
2. Build the profile selector and persistence layer.
3. Implement safe mappings for the verified 26.2-compatible mods.
4. Add HUD layout controls and per-widget visibility.
5. Add visual settings and restart-required indicators.
6. Test each profile on low-resource and higher-resource hardware; record measured results rather than inventing performance claims.

## Acceptance criteria

- A user can change individual settings after choosing any preset.
- A custom profile survives restart and switching to another preset.
- Switching presets does not silently erase custom profiles.
- Missing optional mods do not crash the client.
- Settings UI clearly separates ASTRACLIENT settings from third-party mod settings.
- Defaults are conservative on low-end hardware, with expensive effects opt-in.
- All controls correspond to real implemented behavior; no fake toggles.
