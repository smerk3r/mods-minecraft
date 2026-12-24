# IceShift

**IceShift** is a lightweight, client-side Fabric mod for Minecraft Java Edition **1.21.11**.

- **Author:** ItzShadowIce
- **Loader:** Fabric
- **Java:** 21
- **Side:** Client only — the server does not need the mod installed.

## What it does

When you hold **Shift** and open an inventory or another screen (chest, crafting table, furnace, anvil, barrel, and similar interfaces), IceShift keeps the sneak input active. Releasing Shift while the screen is open releases sneak as well. Once the screen closes, vanilla Minecraft handles Shift normally again.

IceShift modifies the existing vanilla player-input state before Minecraft sends its normal input packet. It does not send extra keep-alive packets, scan the world, or run background tasks.

## Install

1. Install Fabric Loader for Minecraft 1.21.11.
2. Put `IceShift-1.0.0.jar` in your `.minecraft/mods` folder.

This is a client-side mod. The server and other players do not need IceShift installed.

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
