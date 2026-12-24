package dev.copyversion;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class CopyVersion implements ModInitializer {
    public static final String MOD_ID = "copyversion";

    public static final Block PACKED_ICE_BRICKS = registerBlock(
            "packed_ice_bricks", new Block(AbstractBlock.Settings.copy(Blocks.PACKED_ICE)));
    public static final Block SNOW_BRICKS = registerBlock(
            "snow_bricks", new Block(AbstractBlock.Settings.copy(Blocks.SNOW_BLOCK)));
    public static final Block CALCITE_PILLAR = registerBlock(
            "calcite_pillar", new Block(AbstractBlock.Settings.copy(Blocks.CALCITE)));
    public static final Block ICE_CRYSTAL = registerBlock(
            "ice_crystal", new Block(AbstractBlock.Settings.copy(Blocks.AMETHYST_BLOCK)
                    .luminance(state -> 5)));
    public static final Block BRITTLE_ICE = registerBlock(
            "brittle_ice", new Block(AbstractBlock.Settings.copy(Blocks.BLUE_ICE)));
    public static final Block ICICLE = registerBlock(
            "icicle", new Block(AbstractBlock.Settings.copy(Blocks.POINTED_DRIPSTONE)));

    private static Block registerBlock(String name, Block block) {
        Identifier id = Identifier.of(MOD_ID, name);
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, new Item.Settings()));
        return block;
    }

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(PACKED_ICE_BRICKS);
            entries.add(SNOW_BRICKS);
            entries.add(CALCITE_PILLAR);
            entries.add(ICE_CRYSTAL);
            entries.add(BRITTLE_ICE);
            entries.add(ICICLE);
        });
    }
}
