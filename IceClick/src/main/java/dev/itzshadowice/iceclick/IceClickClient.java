package dev.itzshadowice.iceclick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public final class IceClickClient implements ClientModInitializer {
    public static final IceClickConfig CONFIG = new IceClickConfig();

    private KeyBinding openMenu;
    private BlockPos breakingPos;
    private int tickCounter;

    @Override
    public void onInitializeClient() {
        CONFIG.load();
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.iceclick.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.iceclick.general"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
    }

    private void onEndTick(MinecraftClient client) {
        if (openMenu.wasPressed()) {
            client.setScreen(new IceClickScreen());
        }

        if (client.player == null || client.world == null || client.interactionManager == null) {
            breakingPos = null;
            return;
        }

        tickCounter++;
        int interval = Math.max(1, CONFIG.intervalTicks);
        if (tickCounter % interval != 0) return;

        if (CONFIG.fastBreak && client.options.attackKey.isPressed()
                && client.crosshairTarget instanceof BlockHitResult hit
                && hit.getType() == BlockHitResult.Type.BLOCK) {
            BlockPos target = hit.getBlockPos();
            if (!target.equals(breakingPos)) {
                client.interactionManager.attackBlock(target, hit.getSide());
                breakingPos = target.toImmutable();
            } else {
                client.interactionManager.updateBlockBreakingProgress(target, hit.getSide());
            }
        } else {
            if (breakingPos != null) {
                client.interactionManager.cancelBlockBreaking();
                breakingPos = null;
            }
        }

        if ((CONFIG.fastPlace || CONFIG.quickBridge) && client.options.useKey.isPressed()
                && client.crosshairTarget instanceof BlockHitResult hit
                && hit.getType() == BlockHitResult.Type.BLOCK) {
            // Reuses the current vanilla raycast hit. No extended reach or through-wall placement.
            client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hit);
        }
    }
}
