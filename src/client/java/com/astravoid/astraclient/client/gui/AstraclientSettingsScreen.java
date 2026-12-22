package com.astravoid.astraclient.client.gui;

import com.astravoid.astraclient.client.config.ClientSettingsStore;
import com.astravoid.astraclient.client.performance.PerformanceProfileManager;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * First usable ASTRACLIENT settings surface.
 * Performance selections apply real Minecraft graphics options and persist.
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
        int buttonWidth = Math.min(260, this.width - 40);
        int left = (this.width - buttonWidth) / 2;
        int top = this.height / 2 - 48;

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
        }).bounds(left, top + 28, buttonWidth, 20).build();
        this.addRenderableWidget(hudButton);

        Button closeButton = Button.builder(Component.literal("Back"), button -> onClose())
                .bounds(left, top + 68, buttonWidth, 20)
                .build();
        this.addRenderableWidget(closeButton);
    }

    private Component performanceLabel() {
        return Component.literal("Performance profile: " + settings.getPerformanceProfile().name());
    }

    private Component hudLabel() {
        return Component.literal("HUD profile: " + settings.getHudProfile().name());
    }

    @Override
    public void onClose() {
        this.minecraft.gui.setScreen(this.parent);
    }
}
