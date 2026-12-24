# IceShift

**IceShift** is a lightweight, client-side Fabric mod for Minecraft Java Edition **1.21.11**.

- **Author:** ItzShadowIce
- **Loader:** Fabric
- **Java:** 21
- **Side:** Client only — the server does not need the mod installed.

## What it does

If you open an inventory or container screen while sneaking (for example, hold Shift and right-click a shulker box), IceShift remembers that sneak state. You can then release Shift: your character remains crouched while the screen is open. The sneak state is released when you close the screen.

This is separate from the inventory's normal Shift-click behavior: Shift-clicking items still uses the physical Shift key, so item transfers work as vanilla Minecraft expects.

IceShift updates the vanilla player-input state. It does not send extra keep-alive packets, scan the world, or run background tasks.

## Install

1. Install Fabric Loader for Minecraft 1.21.11.
2. Put `IceShift-1.0.1.jar` in your `.minecraft/mods` folder.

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
| 1.21.11 | Fabric | 21 | Build checked in GitHub Actions; in-game behavior should still be tested |

## License

MIT. See [LICENSE](LICENSE).
