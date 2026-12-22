# ASTRACLIENT Main Menu and Options System

Status: Product specification for Minecraft 26.2 + Fabric. This is a design and implementation plan, not a claim that these screens are already implemented.

## Goal

Give ASTRACLIENT its own polished identity from the moment Minecraft opens. Replace the standard-feeling entry experience with an ASTRACLIENT main menu and a coherent options/configuration experience. Preserve the useful functionality available in OneClient while implementing it independently in the ASTRACLIENT project.

**OneClient is read-only.** Never edit, delete, rename, replace, move, or overwrite the original OneClient installation or its files. Use it only as a reference for feature discovery and behavior comparison.

## Main menu

The custom start screen should include:

- ASTRACLIENT branding and version/build information.
- Play / Singleplayer.
- Multiplayer.
- Realms, if supported by the target Minecraft version and enabled environment.
- Options.
- Mod Manager.
- Cosmetics, if implemented and available offline/online as appropriate.
- Profile selector for ASTRACLIENT settings.
- Language and accessibility entry points where supported.
- Quit.

### Menu behavior

- Keep navigation clear, responsive, keyboard-accessible and controller-friendly where practical.
- Support background selection and optional subtle animation, with a low-performance mode.
- Keep transitions and effects configurable; no mandatory blur or expensive particles.
- Show useful status information without clutter.
- Do not add buttons that are placeholders. A feature must work or be clearly marked unavailable/coming later.
- Preserve access to standard Minecraft screens and world/server flows.

## Custom Options experience

Create a central ASTRACLIENT settings hub with clear categories:

1. **General** — language-related integration where supported, UI scale, accessibility, startup behavior, reset and profile controls.
2. **Performance** — profile selection, rendering/performance controls and explanations for restart-required settings.
3. **HUD** — full HUD editor, individual widgets, saved layouts and preview.
4. **Visuals** — theme, colours, menu background, animation, blur, particles and optional visual features.
5. **Controls** — keybinds, conflicts, toggles and shortcuts.
6. **Gameplay** — supported quality-of-life features such as Toggle Sprint/Sneak and Smooth Zoom.
7. **World & Map** — world map/minimap settings when the relevant compatible implementation is installed.
8. **Chat** — supported chat improvements and display preferences.
9. **Cosmetics** — supported cosmetic options and visibility/privacy controls.
10. **Mods** — mod list, versions, dependencies, configuration entry points and compatibility status.
11. **About & Support** — ASTRACLIENT version, credits, licences, diagnostics export and links.

Each category should only show controls backed by a real implementation or an installed compatible mod. Avoid fake toggles and duplicate controls.

## OneClient feature parity

The user wants the functionality they value in OneClient available in ASTRACLIENT. Build a read-only comparison inventory before claiming parity:

- Record each OneClient feature and its user-visible behavior.
- Record its menu location, settings, defaults, keybinds and dependencies where discoverable.
- Classify each item as: implement independently, integrate through a compatible third-party mod, not applicable to Minecraft 26.2, or not yet verified.
- Map each verified item to an ASTRACLIENT screen/category.
- Preserve third-party mod names, credits and licences; do not disguise third-party work as original ASTRACLIENT code.
- Do not copy proprietary source/assets or repackage OneClient binaries. Reimplement behavior independently or use properly licensed dependencies.

Known ASTRACLIENT feature goals to track include the custom main menu, Right Shift configuration GUI, HUD widgets, Fullbright, Toggle Sprint/Sneak, Smooth Zoom, world map/minimap, performance profiles, chat improvements, cosmetics and Mod Manager. Each must be verified on Minecraft 26.2 before being called complete.

## Settings architecture

- Main menu, options, HUD and performance profiles must share one consistent settings system.
- HUD profiles and performance profiles remain independent.
- Save user settings in the ASTRACLIENT instance/configuration directory only.
- Use versioned configuration files and migrate older ASTRACLIENT settings safely.
- Provide per-category reset and full ASTRACLIENT settings reset.
- Preserve custom profiles when changing presets.
- Show restart-required indicators when applicable.
- Handle missing optional mods gracefully; do not crash the client.
- Never modify unrelated Minecraft instances or the original OneClient installation.

## Performance and accessibility

- Offer a lightweight menu mode for lower-end PCs.
- Make expensive background effects, blur, particles and animations optional.
- Avoid continuously updating menu elements that are not visible.
- Keep text readable and controls navigable with keyboard.
- Provide reduced-motion and high-contrast options where practical.
- Do not promise FPS values; measure performance on target hardware.

## Implementation sequence

1. Inspect OneClient read-only and produce a verified feature/menu inventory.
2. Audit the ASTRACLIENT 26.2 project structure and existing screen entry points.
3. Implement the main menu navigation and working screen routes.
4. Implement the options hub and category framework.
5. Connect the existing settings/profile architecture, keeping HUD and performance profiles separate.
6. Add verified features and third-party configuration entry points.
7. Test menu navigation, keyboard controls, persistence, missing dependencies and low-end performance.
8. Publish a parity checklist showing implemented, partial, unavailable and unverified features.

## Acceptance criteria

- ASTRACLIENT opens into its own working main menu.
- Every visible menu button navigates to a functioning screen or action.
- The Options hub exposes the documented categories and only real settings.
- Users can reach Minecraft's standard world/server/options flows.
- ASTRACLIENT settings persist across restarts.
- Switching performance profiles never changes HUD layouts.
- The original OneClient installation remains untouched.
- OneClient parity is claimed only for features verified through the read-only comparison inventory.
