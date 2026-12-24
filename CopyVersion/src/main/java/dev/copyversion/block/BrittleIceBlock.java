package dev.copyversion.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

/**
 * Thin ice that gives a short warning window after an entity steps on it.
 * The block then disappears without creating an entity-damaging effect.
 */
public final class BrittleIceBlock extends Block {
    private static final int BREAK_DELAY_TICKS = 35;

    public BrittleIceBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onSteppedOn(World world, BlockPos pos, BlockState state, Entity entity) {
        super.onSteppedOn(world, pos, state, entity);
        if (!world.isClient() && world.getBlockState(pos).isOf(this)) {
            world.scheduleBlockTick(pos, this, BREAK_DELAY_TICKS);
        }
    }

    @Override
    protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (world.getBlockState(pos).isOf(this)) {
            world.breakBlock(pos, false);
        }
    }
}
