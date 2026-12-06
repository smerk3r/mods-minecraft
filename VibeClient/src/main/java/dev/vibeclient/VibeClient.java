package dev.vibeclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class VibeClient implements ClientModInitializer {
    public static boolean showFps = true;
    public static boolean showCoordinates = true;
    public static boolean showArmor = true;
    private static boolean rightShiftWasDown = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean down = GLFW.glfwGetKey(client.getWindow().getWindow(),
                    GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
            if (down && !rightShiftWasDown && client.screen == null) {
                client.setScreen(new VibeScreen());
            }
            rightShiftWasDown = down;
        });

        HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath("vibeclient", "main_hud"),
                VibeClient::renderHud
        );
    }

    private static void renderHud(GuiGraphics graphics, net.minecraft.client.DeltaTracker deltaTracker) {
        Minecraft client = Minecraft.getInstance();
        if (client.player == null || client.options.hideGui) return;

        int x = 10, y = 10, line = 12;
        int white = 0xFFF2F0FF, purple = 0xFFB58CFF;
        int count = (showFps ? 1 : 0) + (showCoordinates ? 1 : 0) + (showArmor ? 1 : 0);
        if (count == 0) return;

        graphics.fill(x - 5, y - 5, x + 150, y + count * line + 5, 0xB9101020);
        graphics.fill(x - 5, y - 5, x - 2, y + count * line + 5, purple);

        if (showFps) {
            graphics.drawString(client.font, "FPS  " + client.getFps(), x + 3, y, white, false);
            y += line;
        }
        if (showCoordinates) {
            var p = client.player.position();
            graphics.drawString(client.font,
                    String.format("XYZ  %.1f / %.1f / %.1f", p.x, p.y, p.z),
                    x + 3, y, white, false);
            y += line;
        }
        if (showArmor) {
            graphics.drawString(client.font, "ARMOR  " + client.player.getArmorValue(),
                    x + 3, y, white, false);
        }
    }
}
