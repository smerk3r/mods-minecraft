# IceShift

**IceShift** is a lightweight, client-side Fabric mod for Minecraft Java Edition **1.21.11**.

- **Author:** ItzShadowIce
- **Loader:** Fabric
- **Java:** 21
- **Side:** Client only — the server does not need the mod installed.

## What it does

When you hold **Shift** and open an inventory or another screen (chest, crafting table, furnace, anvil, barrel, and similar interfaces), IceShift keeps your sneaking state active. Releasing Shift while the screen is open releases sneak as well. Once the screen closes, vanilla Minecraft handles Shift normally again.

The mod checks the physical Shift keys and sends only occasional state updates while a screen remains open. It adds no HUD, menus, background services, or telemetry.

## Install

1. Install Fabric Loader for Minecraft 1.21.11.
2. Install Fabric API for Minecraft 1.21.11.
3. Put `IceShift-1.0.0.jar` in your `.minecraft/mods` folder.

This is a client-side mod. Other players and the server do not need IceShift installed.

## Build from source

Requires JDK 21 and Gradle 9.2.1 or newer.

```bash
gradle build
```

The mod JAR will be in `build/libs/`.

## Compatibility

| Minecraft | Loader | Java | Status |
|---|---|---:|---|
| 1.21.11 | Fabric | 21 | Source configured; build and in-game test pending |

## License

MIT. See [LICENSE](LICENSE).
