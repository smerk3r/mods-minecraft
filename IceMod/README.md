# IceMod

Fabric client mod for Minecraft Java 1.21.11 (Java 21).

## Modules
- **IceSprint** — requests sprint automatically while moving forward, on the ground, with enough hunger, and not sneaking or swimming.
- **IceOptimize** — caches short-lived line-of-sight checks and skips rendering ordinary mobs when a solid collider blocks the camera-to-mob-center ray. Entity AI, ticking, spawning, and networking remain unchanged.

## Configuration
Edit `.minecraft/config/icemod.properties` and restart the game:
```properties
iceSprint.enabled=true
iceOptimize.hideMobsBehindBlocks=true
iceOptimize.visibilityCacheTicks=3
```

## Limitations
This client-side mod cannot reduce server-side mob spawning or mob AI/ticking. It does not cache or freeze moving piston block states: stale block-state reuse can break piston animation and world correctness. Piston-specific work must be based on profiling before changing the renderer.

## Build
Use Java 21 and Gradle 9.2.1: `gradle --no-daemon clean build`.
