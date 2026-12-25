package dev.itzshadowice.iceclick;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.BlockHitResult;

public final class IceClickClient implements ClientModInitializer {
    private BlockPos breakingPos;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::onEndTick);
    }

    private void onEndTick(Minecraft client) {
        if (client.player == null || client.level == null || client.gameMode == null) {
            breakingPos = null;
            return;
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

        // Fast Place is enabled by default. Normal game/server interaction checks remain active.
        if (client.options.keyUse.isDown()
                && client.hitResult instanceof BlockHitResult hit) {
            client.gameMode.useItemOn(client.player, InteractionHand.MAIN_HAND, hit);
        }
    }
}
