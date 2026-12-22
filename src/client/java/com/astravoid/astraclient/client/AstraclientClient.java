package com.astravoid.astraclient.client;

import com.astravoid.astraclient.Astraclient;
import com.astravoid.astraclient.client.config.ClientSettingsStore;
import net.fabricmc.api.ClientModInitializer;

public final class AstraclientClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientSettingsStore settings = new ClientSettingsStore();
        settings.load();

        Astraclient.LOGGER.info(
                "ASTRACLIENT client initialized with performance profile '{}' and HUD profile '{}'.",
                settings.getPerformanceProfile(),
                settings.getHudProfile()
        );
    }
}
