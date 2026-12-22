package com.astravoid.astraclient.client.hud;

import com.astravoid.astraclient.client.config.ClientSettingsStore.HudProfile;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

import java.util.function.Supplier;

/**
 * Lightweight, allocation-conscious first HUD layer.
 *
 * The initial release intentionally keeps widgets text-only and uses fixed,
 * non-overlapping anchors. This avoids per-frame layout work and expensive
 * rendering while the configurable editor is developed.
 */
public final class AstraclientHud {
    private static final Identifier HUD_ID =
            Identifier.fromNamespaceAndPath("astraclient", "client_hud");

    private AstraclientHud() {
    }

    public static void register(Supplier<HudProfile> profileSupplier) {
        HudElementRegistry.addLast(HUD_ID, (graphics, deltaTracker) -> {
            Minecraft client = Minecraft.getInstance();
            if (client.player == null || client.level == null || client.gui.hud.isHidden()) {
                return;
            }

            HudProfile profile = profileSupplier.get();
            if (profile == null) {
                profile = HudProfile.MINIMAL;
            }

            boolean showFps = profile != HudProfile.SURVIVAL;
            boolean showCoordinates = profile == HudProfile.PVP
                    || profile == HudProfile.SURVIVAL
                    || profile == HudProfile.STREAMER
                    || profile == HudProfile.CUSTOM;

            if (showFps) {
                graphics.text(client.font, "FPS: " + client.getFps(), 8, 8, 0xFFFFFFFF);
            }

            if (showCoordinates) {
                var position = client.player.blockPosition();
                String coordinates = "XYZ: " + position.getX() + " "
                        + position.getY() + " " + position.getZ();
                graphics.text(client.font, coordinates, 8, 20, 0xFFFFFFFF);
            }
        });
    }
}
