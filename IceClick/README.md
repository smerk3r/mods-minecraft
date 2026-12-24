# IceClick

**IceClick 1.0.0** — client-side utility mod for Minecraft Java 1.21.11, Fabric, Java 21.

## Included in this first build

- **Ice Break** — repeats the normal block-breaking interaction while the attack key is held. It still uses vanilla reach, block-breaking rules and server validation.
- **Ice Place** — repeats the normal block interaction while the use key is held.
- **Quick Bridge** — uses the same vanilla crosshair hit and placement path; it does not place blocks under/behind walls or extend reach.
- **Ice Reload Monitor** — reserved toggle for reload diagnostics. This initial build does not claim to make resource-pack loading 2x faster; reliable reload acceleration requires profiling the actual reload pipeline and compatibility testing.
- **Right Shift** opens the menu. Settings are saved in `config/iceclick.properties`.

The assist-distance setting is currently a UI/config placeholder and does not change Minecraft interaction reach.

## Build

Use JDK 21 and run:

```bash
gradle build
```

The remapped mod JAR is produced in `build/libs/`.

## GitHub Actions

Every push to the repository runs the Gradle build and uploads the JAR as an Actions artifact.
