package dev.itzshadowice.iceshift;

import net.fabricmc.api.ClientModInitializer;

public final class IceShiftClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Sneak latching is handled by the client-side LocalPlayer mixin.
    }
}
