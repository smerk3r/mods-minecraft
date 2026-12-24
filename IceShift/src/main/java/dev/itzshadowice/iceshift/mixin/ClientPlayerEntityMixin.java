package dev.itzshadowice.iceshift.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.PlayerInput;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Latches sneak for the lifetime of a screen when that screen was opened
 * while the player was sneaking. Releasing Shift after opening a container
 * therefore does not make the player stand up.
 */
@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerEntityMixin {
    @Shadow
    private Input input;

    private static boolean iceshift$screenWasOpen;
    private static boolean iceshift$sneakLatched;

    @Inject(method = "tickMovementInput", at = @At("TAIL"))
    private void iceshift$keepSneakingInScreen(CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();

        if (client.currentScreen == null) {
            iceshift$screenWasOpen = false;
            iceshift$sneakLatched = false;
            return;
        }

        long window = client.getWindow().getHandle();
        boolean shiftDown = GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT_SHIFT) == GLFW.GLFW_PRESS
                || GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT_SHIFT) == GLFW.GLFW_PRESS;

        // Decide only once, as the screen opens. Do not follow the physical
        // key after that: the sneak state stays latched until the screen closes.
        if (!iceshift$screenWasOpen) {
            iceshift$screenWasOpen = true;
            iceshift$sneakLatched = ((ClientPlayerEntity) (Object) this).isSneaking() || shiftDown;
        }

        if (!iceshift$sneakLatched) {
            return;
        }

        PlayerInput current = this.input.playerInput;
        if (!current.sneak()) {
            this.input.playerInput = new PlayerInput(
                    current.forward(), current.backward(), current.left(), current.right(),
                    current.jump(), true, current.sprint()
            );
        }

        ((ClientPlayerEntity) (Object) this).setSneaking(true);
    }
}
