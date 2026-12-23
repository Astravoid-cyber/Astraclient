package com.astravoid.astraclient.client.gui;

import com.astravoid.astraclient.client.config.ClientSettingsStore;
import com.astravoid.astraclient.client.performance.PerformanceProfileManager;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Initial ASTRACLIENT settings surface for performance and HUD configuration.
 */
public final class AstraclientSettingsScreen extends Screen {
    private final Screen parent;
    private final ClientSettingsStore settings;

    public AstraclientSettingsScreen(Screen parent, ClientSettingsStore settings) {
        super(Component.literal("ASTRACLIENT SETTINGS"));
        this.parent = parent;
        this.settings = settings;
    }

    @Override
    protected void init() {
        int buttonWidth = Math.min(280, this.width - 32);
        int left = (this.width - buttonWidth) / 2;
        int top = this.height / 2 - 62;

        Button performanceButton = Button.builder(performanceLabel(), button -> {
            ClientSettingsStore.PerformanceProfile[] profiles =
                    ClientSettingsStore.PerformanceProfile.values();
            int next = (settings.getPerformanceProfile().ordinal() + 1) % profiles.length;
            ClientSettingsStore.PerformanceProfile selected = profiles[next];
            settings.setPerformanceProfile(selected);
            PerformanceProfileManager.apply(this.minecraft.options, selected);
            button.setMessage(performanceLabel());
        }).bounds(left, top, buttonWidth, 20).build();
        this.addRenderableWidget(performanceButton);

        Button hudButton = Button.builder(hudLabel(), button -> {
            ClientSettingsStore.HudProfile[] profiles = ClientSettingsStore.HudProfile.values();
            int next = (settings.getHudProfile().ordinal() + 1) % profiles.length;
            settings.setHudProfile(profiles[next]);
            button.setMessage(hudLabel());
        }).bounds(left, top + 27, buttonWidth, 20).build();
        this.addRenderableWidget(hudButton);

        Button fpsButton = Button.builder(fpsLabel(), button -> {
            settings.setHudProfile(ClientSettingsStore.HudProfile.CUSTOM);
            settings.setFpsWidgetEnabled(!settings.isFpsWidgetEnabled());
            button.setMessage(fpsLabel());
            this.children().forEach(child -> {
                if (child instanceof Button other && other.getMessage().getString().startsWith("HUD profile:")) {
                    other.setMessage(hudLabel());
                }
            });
        }).bounds(left, top + 54, buttonWidth, 20).build();
        this.addRenderableWidget(fpsButton);

        Button coordinatesButton = Button.builder(coordinatesLabel(), button -> {
            settings.setHudProfile(ClientSettingsStore.HudProfile.CUSTOM);
            settings.setCoordinatesWidgetEnabled(!settings.isCoordinatesWidgetEnabled());
            button.setMessage(coordinatesLabel());
            this.children().forEach(child -> {
                if (child instanceof Button other && other.getMessage().getString().startsWith("HUD profile:")) {
                    other.setMessage(hudLabel());
                }
            });
        }).bounds(left, top + 81, buttonWidth, 20).build();
        this.addRenderableWidget(coordinatesButton);

        Button editorButton = Button.builder(Component.literal("Edit HUD layout"), button ->
                this.minecraft.gui.setScreen(new AstraclientHudEditorScreen(this, settings)))
                .bounds(left, top + 108, buttonWidth, 20)
                .build();
        this.addRenderableWidget(editorButton);

        Button closeButton = Button.builder(Component.literal("Back"), button -> onClose())
                .bounds(left, top + 135, buttonWidth, 20)
                .build();
        this.addRenderableWidget(closeButton);
    }

    private Component performanceLabel() {
        return Component.literal("Performance: " + settings.getPerformanceProfile().name());
    }

    private Component hudLabel() {
        return Component.literal("HUD profile: " + settings.getHudProfile().name());
    }

    private Component fpsLabel() {
        return Component.literal("FPS widget: " + (settings.isFpsWidgetEnabled() ? "ON" : "OFF"));
    }

    private Component coordinatesLabel() {
        return Component.literal("Coordinates: " + (settings.isCoordinatesWidgetEnabled() ? "ON" : "OFF"));
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }
}
