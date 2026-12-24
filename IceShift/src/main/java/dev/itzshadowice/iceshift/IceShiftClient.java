package dev.itzshadowice.iceshift;

import net.fabricmc.api.ClientModInitializer;

public final class IceShiftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // The client mixin applies the Shift state directly to vanilla input
        // before Minecraft sends the normal player-input packet.
    }
}
