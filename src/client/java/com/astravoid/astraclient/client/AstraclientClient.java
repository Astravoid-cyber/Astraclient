package com.astravoid.astraclient.client;

import com.astravoid.astraclient.Astraclient;
import com.astravoid.astraclient.client.config.ClientSettingsStore;
import com.astravoid.astraclient.client.gui.AstraclientSettingsScreen;
import com.astravoid.astraclient.client.hud.AstraclientHud;
import com.astravoid.astraclient.client.performance.PerformanceProfileManager;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class AstraclientClient implements ClientModInitializer {
    private static final ClientSettingsStore SETTINGS = new ClientSettingsStore();

    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("astraclient", "main")
    );

    @Override
    public void onInitializeClient() {
        SETTINGS.load();
        AstraclientHud.register(SETTINGS::getHudProfile);

        KeyMapping openSettings = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.astraclient.open_settings",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                CATEGORY
        ));

        boolean[] initialProfileApplied = {false};
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Wait for the first client tick so the options object is fully ready.
            if (!initialProfileApplied[0]) {
                PerformanceProfileManager.apply(client.options, SETTINGS.getPerformanceProfile());
                initialProfileApplied[0] = true;
            }

            while (openSettings.consumeClick()) {
                client.gui.setScreen(new AstraclientSettingsScreen(client.gui.screen(), SETTINGS));
            }
        });

        Astraclient.LOGGER.info(
                "ASTRACLIENT initialized. Performance profile: '{}'; HUD profile: '{}'.",
                SETTINGS.getPerformanceProfile(),
                SETTINGS.getHudProfile()
        );
    }
}
