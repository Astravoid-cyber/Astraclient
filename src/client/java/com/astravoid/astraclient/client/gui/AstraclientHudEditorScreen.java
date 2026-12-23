package com.astravoid.astraclient.client.gui;

import com.astravoid.astraclient.client.config.ClientSettingsStore;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Simple low-overhead editor for positioning ASTRACLIENT's text HUD widgets.
 */
public final class AstraclientHudEditorScreen extends Screen {
    private static final int FPS_WIDTH = 64;
    private static final int FPS_HEIGHT = 14;
    private static final int COORDINATES_WIDTH = 156;
    private static final int COORDINATES_HEIGHT = 14;

    private final Screen parent;
    private final ClientSettingsStore settings;
    private DragTarget dragging = DragTarget.NONE;
    private int dragOffsetX;
    private int dragOffsetY;

    public AstraclientHudEditorScreen(Screen parent, ClientSettingsStore settings) {
        super(Component.literal("ASTRACLIENT HUD EDITOR"));
        this.parent = parent;
        this.settings = settings;
    }

    @Override
    protected void init() {
        int buttonWidth = 120;
        this.addRenderableWidget(net.minecraft.client.gui.components.Button.builder(
                Component.literal("Done"), button -> onClose())
                .bounds((this.width - buttonWidth) / 2, this.height - 52, buttonWidth, 20)
                .build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 18, 0xFFFFFFFF);
        graphics.drawCenteredString(this.font, "Drag either widget. Changes save when you release the mouse.",
                this.width / 2, 38, 0xFFB8B8B8);

        drawWidget(graphics, "FPS: 144", settings.getFpsX(), settings.getFpsY(),
                FPS_WIDTH, FPS_HEIGHT, DragTarget.FPS);
        drawWidget(graphics, "XYZ: 120 72 -45", settings.getCoordinatesX(),
                settings.getCoordinatesY(), COORDINATES_WIDTH, COORDINATES_HEIGHT, DragTarget.COORDINATES);

        graphics.drawCenteredString(this.font, "Press ESC or click Done to return",
                this.width / 2, this.height - 28, 0xFFB8B8B8);
        super.render(graphics, mouseX, mouseY, delta);
    }

    private void drawWidget(GuiGraphics graphics, String label, int x, int y,
                            int width, int height, DragTarget target) {
        int color = dragging == target ? 0xAA8B2635 : 0xAA24242C;
        graphics.fill(x - 4, y - 3, x + width, y + height, color);
        graphics.fill(x - 4, y - 3, x + width, y - 2, 0xFFB83246);
        graphics.drawString(this.font, label, x, y, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            if (inside(mouseX, mouseY, settings.getFpsX(), settings.getFpsY(), FPS_WIDTH, FPS_HEIGHT)) {
                dragging = DragTarget.FPS;
                dragOffsetX = (int) mouseX - settings.getFpsX();
                dragOffsetY = (int) mouseY - settings.getFpsY();
                return true;
            }
            if (inside(mouseX, mouseY, settings.getCoordinatesX(), settings.getCoordinatesY(),
                    COORDINATES_WIDTH, COORDINATES_HEIGHT)) {
                dragging = DragTarget.COORDINATES;
                dragOffsetX = (int) mouseX - settings.getCoordinatesX();
                dragOffsetY = (int) mouseY - settings.getCoordinatesY();
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (dragging != DragTarget.NONE && button == 0) {
            int width = dragging == DragTarget.FPS ? FPS_WIDTH : COORDINATES_WIDTH;
            int height = dragging == DragTarget.FPS ? FPS_HEIGHT : COORDINATES_HEIGHT;
            int x = clamp((int) mouseX - dragOffsetX, 4, Math.max(4, this.width - width));
            int y = clamp((int) mouseY - dragOffsetY, 4, Math.max(4, this.height - height - 36));
            if (dragging == DragTarget.FPS) {
                settings.setFpsPosition(x, y);
            } else {
                settings.setCoordinatesPosition(x, y);
            }
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0 && dragging != DragTarget.NONE) {
            dragging = DragTarget.NONE;
            settings.save();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    private static boolean inside(double mouseX, double mouseY, int x, int y, int width, int height) {
        return mouseX >= x - 4 && mouseX <= x + width && mouseY >= y - 3 && mouseY <= y + height;
    }

    private static int clamp(int value, int minimum, int maximum) {
        return Math.max(minimum, Math.min(maximum, value));
    }

    @Override
    public void onClose() {
        settings.save();
        this.minecraft.gui.setScreen(this.parent);
    }

    private enum DragTarget {
        NONE, FPS, COORDINATES
    }
}
