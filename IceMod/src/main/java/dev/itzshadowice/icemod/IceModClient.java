package dev.itzshadowice.icemod;

import net.fabricmc.api.ClientModInitializer;

public final class IceModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        IceModConfig.load();
    }
}
