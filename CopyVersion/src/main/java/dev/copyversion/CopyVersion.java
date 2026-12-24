package dev.copyversion;

import dev.copyversion.block.BrittleIceBlock;
import dev.copyversion.block.IceCrystalBlock;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBiomeTags;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.PillarBlock;
import net.minecraft.block.PointedDripstoneBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.PlacedFeature;

public final class CopyVersion implements ModInitializer {
    public static final String MOD_ID = "copyversion";

    private static final RegistryKey<PlacedFeature> ICE_CAVERN_FEATURE =
            RegistryKey.of(RegistryKeys.PLACED_FEATURE, Identifier.of(MOD_ID, "ice_cavern"));

    public static final Block PACKED_ICE_BRICKS = registerBlock(
            "packed_ice_bricks", new Block(AbstractBlock.Settings.copy(Blocks.PACKED_ICE)));
    public static final Block SNOW_BRICKS = registerBlock(
            "snow_bricks", new Block(AbstractBlock.Settings.copy(Blocks.SNOW_BLOCK)));
    public static final Block CALCITE_PILLAR = registerBlock(
            "calcite_pillar", new PillarBlock(AbstractBlock.Settings.copy(Blocks.CALCITE)));
    public static final Block ICE_CRYSTAL = registerBlock(
            "ice_crystal", new IceCrystalBlock(AbstractBlock.Settings.copy(Blocks.AMETHYST_CLUSTER)));
    public static final Block BRITTLE_ICE = registerBlock(
            "brittle_ice", new BrittleIceBlock(AbstractBlock.Settings.copy(Blocks.BLUE_ICE).slipperiness(0.98F)));
    public static final Block ICICLE = registerBlock(
            "icicle", new PointedDripstoneBlock(AbstractBlock.Settings.copy(Blocks.POINTED_DRIPSTONE)));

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

        // Ice caverns are generated in new chunks in cold and icy Overworld biomes.
        // This is a natural underground feature, not a portal or a separate dimension.
        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld().and(
                        BiomeSelectors.tag(ConventionalBiomeTags.IS_ICY)
                                .or(BiomeSelectors.tag(ConventionalBiomeTags.IS_SNOWY))),
                GenerationStep.Feature.UNDERGROUND_DECORATION,
                ICE_CAVERN_FEATURE
        );
    }
}
