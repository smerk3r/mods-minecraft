package dev.itzshadowice.iceshift.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.player.Input;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Keeps the player's sneak input latched for as long as a screen is open,
 * provided Shift was held when the screen first opened.
 */
@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    @Shadow
    public ClientInput input;

    private static boolean iceshift$screenWasOpen;
    private static boolean iceshift$sneakLatched;

    @Inject(method = "applyInput", at = @At("TAIL"))
    private void iceshift$keepSneakingWhileScreenOpen(CallbackInfo ci) {
        Minecraft client = Minecraft.getInstance();

        // In Minecraft 26.2, screen ownership moved from Minecraft to Gui.
        if (client.gui.screen() == null) {
            iceshift$screenWasOpen = false;
            iceshift$sneakLatched = false;
            return;
        }

        boolean shiftDown = client.options.keyShift.isDown();

        if (!iceshift$screenWasOpen) {
            iceshift$screenWasOpen = true;
            iceshift$sneakLatched =
                    ((LocalPlayer) (Object) this).isShiftKeyDown() || shiftDown;
        }

        if (!iceshift$sneakLatched) {
            return;
        }

        Input current = this.input.keyPresses;
        if (!current.shift()) {
            this.input.keyPresses = new Input(
                    current.forward(),
                    current.backward(),
                    current.left(),
                    current.right(),
                    current.jump(),
                    true,
                    current.sprint()
            );
        }

        ((LocalPlayer) (Object) this).setShiftKeyDown(true);
    }
}
