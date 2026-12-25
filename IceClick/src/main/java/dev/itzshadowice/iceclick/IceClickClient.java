package dev.itzshadowice.iceclick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public final class IceClickClient implements ClientModInitializer {
    private BlockPos breakingPos;
    private boolean wasForwardPressed;
    private boolean autoSprintEnabled;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
    }

    private void onEndTick(Minecraft client) {
        if (client.player == null || client.level == null || client.gameMode == null) {
            wasForwardPressed = false;
            breakingPos = null;
            return;
        }

        // A single W press toggles Auto Sprint. Sprint is applied only while moving forward.
        boolean forwardPressed = client.options.keyUp.isDown();
        if (forwardPressed && !wasForwardPressed) {
            autoSprintEnabled = !autoSprintEnabled;
        }
        wasForwardPressed = forwardPressed;

        if (autoSprintEnabled && client.player.input.hasForwardImpulse()) {
            client.player.setSprinting(true);
        } else if (!autoSprintEnabled) {
            client.player.setSprinting(false);
        }

        // Fast Break is enabled by default. Vanilla block progress and server rules still apply.
        if (client.options.keyAttack.isDown()
                && client.hitResult instanceof BlockHitResult hit) {
            BlockPos target = hit.getBlockPos();
            if (!target.equals(breakingPos)) {
                client.gameMode.startDestroyBlock(target, hit.getDirection());
                breakingPos = target.immutable();
            } else {
                client.gameMode.continueDestroyBlock(target, hit.getDirection());
            }
        } else if (breakingPos != null) {
            client.gameMode.stopDestroyBlock();
            breakingPos = null;
        }

        // Fast Place: only a real block hit within four blocks is accepted.
        // A MISS/air hit is never passed to the interaction manager.
        if (client.options.keyUse.isDown()
                && client.hitResult instanceof BlockHitResult hit
                && hit.getType() == HitResult.Type.BLOCK
                && !client.level.getBlockState(hit.getBlockPos()).isAir()
                && client.player.getEyePosition().distanceToSqr(hit.getLocation()) <= 16.0) {
            client.gameMode.useItemOn(client.player, InteractionHand.MAIN_HAND, hit);
        }
    }
}
