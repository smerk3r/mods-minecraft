package dev.itzshadowice.iceshift;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import org.lwjgl.glfw.GLFW;

/** Keeps the sneak state active while a client screen is open and Shift is held. */
public final class IceShiftClient implements ClientModInitializer {
    private static final int RESEND_INTERVAL_TICKS = 5;

    private boolean lastSneakSent;
    private int ticksUntilResend;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
    }

    private void onEndTick(MinecraftClient client) {
        ClientPlayerEntity player = client.player;
        if (player == null || player.networkHandler == null) {
            lastSneakSent = false;
            ticksUntilResend = 0;
            return;
        }

        if (client.currentScreen == null) {
            // Leave normal movement and vanilla key handling untouched.
            lastSneakSent = false;
            ticksUntilResend = 0;
            return;
        }

        long window = client.getWindow().getHandle();
        boolean shiftDown = isShiftDown(window);
        player.setSneaking(shiftDown);

        if (shiftDown) {
            if (!lastSneakSent || ticksUntilResend <= 0) {
                sendSneakPacket(player, ClientCommandC2SPacket.Mode.PRESS_SHIFT_KEY);
                lastSneakSent = true;
                ticksUntilResend = RESEND_INTERVAL_TICKS;
            } else {
                ticksUntilResend--;
            }
        } else if (lastSneakSent) {
            sendSneakPacket(player, ClientCommandC2SPacket.Mode.RELEASE_SHIFT_KEY);
            lastSneakSent = false;
            ticksUntilResend = 0;
        }
    }

    private static boolean isShiftDown(long window) {
        return GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT_SHIFT) == GLFW.GLFW_PRESS
                || GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;
    }

    private static void sendSneakPacket(ClientPlayerEntity player, ClientCommandC2SPacket.Mode mode) {
        player.networkHandler.sendPacket(new ClientCommandC2SPacket(player, mode));
    }
}
