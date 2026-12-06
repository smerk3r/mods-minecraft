package dev.vibeclient;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public final class VibeScreen extends Screen {
    private static final int PURPLE = 0xFFB58CFF;
    private static final int TEXT = 0xFFF2F0FF;
    private static final int MUTED = 0xFF9994AA;
    private final int panelWidth = 340;
    private final int panelHeight = 246;
    private int panelLeft, panelTop;

    public VibeScreen() {
        super(Component.literal("VibeClient"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        g.fill(0, 0, width, height, 0xB9000009);
        panelLeft = (width - panelWidth) / 2;
        panelTop = (height - panelHeight) / 2;

        g.fill(panelLeft, panelTop, panelLeft + panelWidth, panelTop + panelHeight, 0xF0141422);
        g.fill(panelLeft, panelTop, panelLeft + panelWidth, panelTop + 3, PURPLE);
        g.renderOutline(panelLeft, panelTop, panelWidth, panelHeight, 0xFF39334C);

        g.drawString(font, "VIBECLIENT", panelLeft + 20, panelTop + 17, TEXT, false);
        g.drawString(font, "1.0.0  /  FABRIC 1.21.11", panelLeft + 20, panelTop + 31, MUTED, false);
        g.fill(panelLeft + 20, panelTop + 49, panelLeft + panelWidth - 20, panelTop + 50, 0xFF343044);
        g.drawString(font, "VISUALS", panelLeft + 20, panelTop + 63, PURPLE, false);

        drawModule(g, mouseX, mouseY, 0, "FPS Counter", "Show current frames per second", VibeClient.showFps);
        drawModule(g, mouseX, mouseY, 1, "Coordinates", "Display your XYZ position", VibeClient.showCoordinates);
        drawModule(g, mouseX, mouseY, 2, "Armor Status", "Display equipped armor points", VibeClient.showArmor);

        int closeY = panelTop + panelHeight - 37;
        boolean hover = inside(mouseX, mouseY, panelLeft + panelWidth - 112, closeY, 92, 23);
        g.fill(panelLeft + panelWidth - 112, closeY, panelLeft + panelWidth - 20, closeY + 23,
                hover ? 0xFF7654A8 : 0xFF4A3869);
        g.drawCenteredString(font, "CLOSE", panelLeft + panelWidth - 66, closeY + 7, TEXT);
        g.drawString(font, "RIGHT SHIFT  ·  OPEN / CLOSE", panelLeft + 20, closeY + 7, MUTED, false);
    }

    private void drawModule(GuiGraphics g, int mx, int my, int index,
                            String name, String description, boolean enabled) {
        int y = panelTop + 82 + index * 43;
        boolean hover = inside(mx, my, panelLeft + 18, y, panelWidth - 36, 36);
        g.fill(panelLeft + 18, y, panelLeft + panelWidth - 18, y + 36,
                hover ? 0xFF292538 : 0xFF201F2D);
        g.drawString(font, name, panelLeft + 29, y + 6, TEXT, false);
        g.drawString(font, description, panelLeft + 29, y + 19, MUTED, false);

        int left = panelLeft + panelWidth - 65;
        g.fill(left, y + 10, left + 34, y + 26, enabled ? 0xFF7956B5 : 0xFF484653);
        int knob = enabled ? left + 20 : left + 3;
        g.fill(knob, y + 12, knob + 11, y + 24, 0xFFFFFFFF);
        g.drawString(font, enabled ? "ON" : "OFF", left - 29, y + 14,
                enabled ? PURPLE : MUTED, false);
    }

    @Override
    public boolean mouseClicked(double mx, double my, int button) {
        if (button != 0) return super.mouseClicked(mx, my, button);
        for (int i = 0; i < 3; i++) {
            int y = panelTop + 82 + i * 43;
            if (inside(mx, my, panelLeft + 18, y, panelWidth - 36, 36)) {
                switch (i) {
                    case 0 -> VibeClient.showFps = !VibeClient.showFps;
                    case 1 -> VibeClient.showCoordinates = !VibeClient.showCoordinates;
                    case 2 -> VibeClient.showArmor = !VibeClient.showArmor;
                }
                return true;
            }
        }
        int closeY = panelTop + panelHeight - 37;
        if (inside(mx, my, panelLeft + panelWidth - 112, closeY, 92, 23)) {
            onClose();
            return true;
        }
        return super.mouseClicked(mx, my, button);
    }

    private static boolean inside(double x, double y, int l, int t, int w, int h) {
        return x >= l && x <= l + w && y >= t && y <= t + h;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT || keyCode == GLFW.GLFW_KEY_ESCAPE) {
            onClose();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean isPauseScreen() { return false; }
}
