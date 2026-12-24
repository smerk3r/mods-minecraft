# CopyVersion

A Fabric mod for Minecraft Java 1.21.11 / Java 21.

## Current prototype (0.1.0)
- Registers six new placeable blocks inspired by the Minecraft Java 26.4 Deep Freeze feature set.
- Adds the blocks to the Building Blocks creative tab.
- Includes English and Russian names.
- Uses vanilla in-game textures as temporary visual references; no Mojang asset files are redistributed.

## Planned work
- Custom block geometry and behavior (crystal clusters, multi-part icicles, brittle ice cracking).
- Ice Caves biome registration and natural underground generation below cold Overworld biomes.
- Cave decoration, crystal patches, snow and ice formations.
- Additional non-combat environmental features from the 26.4 update.

This is an early prototype, not a complete recreation of 26.4. The custom biome and generation are not implemented yet.

## Build
Use JDK 21 and run:
`gradle build`

The remapped mod JAR is produced in `build/libs/`.
