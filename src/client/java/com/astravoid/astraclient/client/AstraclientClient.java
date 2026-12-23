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

public final class AstraclientClient implements ClientModInitializer {
    private static final ClientSettingsStore SETTINGS = new ClientSettingsStore();

    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("astraclient", "main")
    );

    @Override
    public void onInitializeClient() {
        SETTINGS.load();
        AstraclientHud.register(SETTINGS);

        // GLFW key code 344 is Right Shift. Use Minecraft's keyboard input type
        // so this client does not need to import LWJGL directly.
        KeyMapping openSettings = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.astraclient.open_settings",
                InputConstants.Type.KEYBOARD,
                344,
                CATEGORY
        ));

        boolean[] initialProfileApplied = {false};
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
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
