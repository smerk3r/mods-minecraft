package dev.itzshadowice.icemod.mixin;

import dev.itzshadowice.icemod.IceModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
    @Shadow private Input input;

    @Inject(method = "tickMovementInput", at = @At("TAIL"))
    private void icemod$applyAutoSprint(CallbackInfo ci) {
        if (!IceModConfig.autoSprint) return;
        MinecraftClient client = MinecraftClient.getInstance();
        ClientPlayerEntity player = (ClientPlayerEntity) (Object) this;

        if (client.currentScreen != null || client.player != player || !player.isAlive()
                || player.isSneaking() || player.isTouchingWater() || player.isSubmergedInWater()
                || !player.isOnGround() || player.getHungerManager().getFoodLevel() <= 6) return;

        PlayerInput current = input.playerInput;
        if (current.forward() && !current.backward() && !current.sprint()) {
            input.playerInput = new PlayerInput(current.forward(), current.backward(),
                    current.left(), current.right(), current.jump(), current.sneak(), true);
        }
    }
}
