# IceShift — Minecraft 26.1

**Author:** ItzShadowIce  
**Minecraft:** Java Edition 26.1  
**Loader:** Fabric  
**Java:** 25  
**Mod version:** 1.0.2

## What it does

When you open a screen while holding Shift, IceShift keeps your player sneaking even after you release Shift. The sneak state remains latched until the screen is closed.

- Works with the inventory and container screens.
- Shift-clicking items still uses the normal Minecraft key state: physically hold Shift to transfer items.
- Closing the screen resets the latch and returns sneak control to normal.

## Install

1. Install Fabric Loader for Minecraft 26.1.
2. Make sure the launcher uses Java 25 or newer.
3. Put the IceShift JAR into the `.minecraft/mods` folder.
4. Launch the Fabric 26.1 profile.

This is a client-side mod; the server does not need IceShift.

## Build

Run `gradle --no-daemon clean build` from this directory with Java 25.
