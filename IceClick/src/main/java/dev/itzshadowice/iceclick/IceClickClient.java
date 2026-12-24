package dev.itzshadowice.iceclick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public final class IceClickClient implements ClientModInitializer {
    public static final IceClickConfig CONFIG = new IceClickConfig();

    private KeyBinding openMenu;
    private BlockPos breakingPos;

    @Override
    public void onInitializeClient() {
        CONFIG.load();
        openMenu = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.iceclick.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyBinding.Category.create(Identifier.of("iceclick", "general"))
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

        // No configurable interval: process held inputs on every client tick.
        if (CONFIG.fastBreak && client.options.attackKey.isPressed()
                && client.crosshairTarget instanceof BlockHitResult hit) {
            BlockPos target = hit.getBlockPos();
            if (!target.equals(breakingPos)) {
                client.interactionManager.attackBlock(target, hit.getSide());
                breakingPos = target.toImmutable();
            } else {
                client.interactionManager.updateBlockBreakingProgress(target, hit.getSide());
            }
        } else if (breakingPos != null) {
            client.interactionManager.cancelBlockBreaking();
            breakingPos = null;
        }

        if ((CONFIG.fastPlace || CONFIG.quickBridge) && client.options.useKey.isPressed()
                && client.crosshairTarget instanceof BlockHitResult hit) {
            // Immediate first attempt and one repeat per client tick; vanilla/server cooldowns still apply.
            client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hit);
        }
    }
}
