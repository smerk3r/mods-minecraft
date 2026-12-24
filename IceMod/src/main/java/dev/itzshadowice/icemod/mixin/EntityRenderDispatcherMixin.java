package dev.itzshadowice.icemod.mixin;

import dev.itzshadowice.icemod.IceModConfig;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

@Mixin(EntityRenderManager.class)
public abstract class EntityRenderDispatcherMixin {
    private static final Map<Integer, VisibilityEntry> ICEMOD$CACHE = new HashMap<>();

    @Inject(method = "shouldRender", at = @At("RETURN"), cancellable = true)
    private <E extends Entity> void icemod$skipOccludedMobs(
            E entity, Frustum frustum, double x, double y, double z,
            CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue() || !IceModConfig.hideOccludedMobs || !(entity instanceof MobEntity)) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null || entity == client.player) return;

        double distanceSquared = entity.squaredDistanceTo(client.player);
        if (distanceSquared < 16.0 || distanceSquared > 1600.0) return;

        long tick = client.world.getTime();
        VisibilityEntry entry = ICEMOD$CACHE.get(entity.getId());
        boolean blocked;
        if (entry != null && tick - entry.tick() < IceModConfig.visibilityCacheTicks) {
            blocked = entry.blocked();
        } else {
            Vec3d camera = client.gameRenderer.getCamera().getCameraPos();
            Vec3d target = entity.getBoundingBox().getCenter();
            HitResult hit = client.world.raycast(new RaycastContext(
                    camera, target, RaycastContext.ShapeType.COLLIDER,
                    RaycastContext.FluidHandling.NONE, client.player));
            blocked = hit.getType() == HitResult.Type.BLOCK;
            ICEMOD$CACHE.put(entity.getId(), new VisibilityEntry(tick, blocked));
            if (ICEMOD$CACHE.size() > 2048) {
                Iterator<Integer> it = ICEMOD$CACHE.keySet().iterator();
                for (int i = 0; i < 512 && it.hasNext(); i++) { it.next(); it.remove(); }
            }
        }
        if (blocked) cir.setReturnValue(false);
    }

    private record VisibilityEntry(long tick, boolean blocked) {}
}
