package dev.copyversion.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.AmethystClusterBlock;

/**
 * Small directional crystal that keeps the placement and support rules
 * of vanilla amethyst clusters, while emitting a cool low-level light.
 */
public final class IceCrystalBlock extends AmethystClusterBlock {
    public IceCrystalBlock(AbstractBlock.Settings settings) {
        super(10.0F, 7.0F, settings.luminance(state -> 7));
    }
}
