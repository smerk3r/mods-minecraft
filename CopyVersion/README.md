# CopyVersion

CopyVersion is a Fabric mod for **Minecraft Java 1.21.11** (Java 21). It brings selected environmental and building features inspired by Minecraft Java 26.4 into a 1.21.11 world.

## Current implementation

- Packed Ice Bricks and Snow Bricks, with basic crafting recipes.
- Calcite Pillar, using the vanilla pillar axis states.
- Ice Crystal, using directional cluster placement, support checks, and low-level light.
- Icicle, using vanilla pointed-dripstone placement and falling behavior.
- Brittle Ice, which schedules itself to break shortly after an entity steps on it.
- Ice cavern pockets generated naturally in newly generated chunks inside cold or snowy Overworld biomes. The generator uses a geode-style underground feature with an air cavity, packed-ice interior, calcite shell, and places Ice Crystals and Icicles on parts of the inner surface.
- Russian and English translations, block models/states, item models, recipes, and self-drop loot tables.

## Important scope notes

This is an **early compatibility port**, not a complete copy of 26.4. The underground generator currently creates rare ice-cavern pockets in cold biomes; it does not yet register a separate 3D `copyversion:ice_caves` biome in the Overworld biome source. Existing chunks are not retroactively changed: explore newly generated terrain. Some block textures still reference vanilla assets as placeholders.

The Frostbite mob and Ice Ball attack are not included. The project is focused on blocks and environmental world generation.

## Build

Run `gradle build` from this directory with JDK 21. The CI workflow in the repository builds the mod and uploads the JAR as the `CopyVersion-1.21.11` artifact.