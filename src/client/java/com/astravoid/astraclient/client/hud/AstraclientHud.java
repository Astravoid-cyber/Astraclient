package com.astravoid.astraclient.client.hud;

import com.astravoid.astraclient.client.config.ClientSettingsStore;
import com.astravoid.astraclient.client.config.ClientSettingsStore.HudProfile;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

/**
 * Lightweight, profile-driven HUD layer.
 * Text-only widgets use fixed anchors to avoid expensive layout and rendering work.
 */
public final class AstraclientHud {
    private static final Identifier HUD_ID =
            Identifier.fromNamespaceAndPath("astraclient", "client_hud");

    private AstraclientHud() {
    }

    public static void register(ClientSettingsStore settings) {
        HudElementRegistry.addLast(HUD_ID, graphics -> {
            Minecraft client = Minecraft.getInstance();
            if (client.player == null || client.level == null || client.gui.hud.isHidden()) {
                return;
            }

            HudProfile profile = settings.getHudProfile();
            boolean showFps;
            boolean showCoordinates;

            if (profile == HudProfile.CUSTOM) {
                showFps = settings.isFpsWidgetEnabled();
                showCoordinates = settings.isCoordinatesWidgetEnabled();
            } else {
                showFps = profile != HudProfile.SURVIVAL;
                showCoordinates = profile == HudProfile.PVP
                        || profile == HudProfile.SURVIVAL
                        || profile == HudProfile.STREAMER;
            }

            if (showFps) {
                graphics.text(client.font, "FPS: " + client.getFps(),
                        settings.getFpsX(), settings.getFpsY(), 0xFFFFFFFF);
            }

            if (showCoordinates) {
                var position = client.player.blockPosition();
                String coordinates = "XYZ: " + position.getX() + " "
                        + position.getY() + " " + position.getZ();
                graphics.text(client.font, coordinates,
                        settings.getCoordinatesX(), settings.getCoordinatesY(), 0xFFFFFFFF);
            }
        });
    }
}
