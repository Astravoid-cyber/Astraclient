package com.astravoid.astraclient.client.gui;

import com.astravoid.astraclient.client.config.ClientSettingsStore;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.input.MouseButtonEvent;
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
        this.addRenderableWidget(Button.builder(
                Component.literal("Done"), button -> onClose())
                .bounds((this.width - buttonWidth) / 2, this.height - 52, buttonWidth, 20)
                .build());
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        super.extractRenderState(graphics);
        graphics.centeredText(this.font, this.title, this.width / 2, 18, 0xFFFFFFFF);
        graphics.centeredText(this.font,
                Component.literal("Drag either widget. Changes save when you release the mouse."),
                this.width / 2, 38, 0xFFB8B8B8);

        drawWidget(graphics, "FPS: 144", settings.getFpsX(), settings.getFpsY(),
                FPS_WIDTH, FPS_HEIGHT, DragTarget.FPS);
        drawWidget(graphics, "XYZ: 120 72 -45", settings.getCoordinatesX(),
                settings.getCoordinatesY(), COORDINATES_WIDTH, COORDINATES_HEIGHT, DragTarget.COORDINATES);

        graphics.centeredText(this.font, Component.literal("Press ESC or click Done to return"),
                this.width / 2, this.height - 28, 0xFFB8B8B8);
    }

    private void drawWidget(GuiGraphicsExtractor graphics, String label, int x, int y,
                            int width, int height, DragTarget target) {
        int color = dragging == target ? 0xAA8B2635 : 0xAA24242C;
        graphics.fill(x - 4, y - 3, x + width, y + height, color);
        graphics.fill(x - 4, y - 3, x + width, y - 2, 0xFFB83246);
        graphics.text(this.font, label, x, y, 0xFFFFFFFF);
    }

    @Override
    public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
        if (event.isLeftMouse()) {
            double mouseX = event.x();
            double mouseY = event.y();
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
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean mouseDragged(MouseButtonEvent event, double dragX, double dragY) {
        if (dragging != DragTarget.NONE && event.isLeftMouse()) {
            int width = dragging == DragTarget.FPS ? FPS_WIDTH : COORDINATES_WIDTH;
            int height = dragging == DragTarget.FPS ? FPS_HEIGHT : COORDINATES_HEIGHT;
            int x = clamp((int) event.x() - dragOffsetX, 4, Math.max(4, this.width - width));
            int y = clamp((int) event.y() - dragOffsetY, 4, Math.max(4, this.height - height - 36));
            if (dragging == DragTarget.FPS) {
                settings.setFpsPosition(x, y);
            } else {
                settings.setCoordinatesPosition(x, y);
            }
            return true;
        }
        return super.mouseDragged(event, dragX, dragY);
    }

    @Override
    public boolean mouseReleased(MouseButtonEvent event) {
        if (event.isLeftMouse() && dragging != DragTarget.NONE) {
            dragging = DragTarget.NONE;
            settings.save();
            return true;
        }
        return super.mouseReleased(event);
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
