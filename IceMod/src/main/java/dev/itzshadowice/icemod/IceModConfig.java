package dev.itzshadowice.icemod;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class IceModConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("icemod.properties");

    public static boolean autoSprint = true;
    public static boolean hideOccludedMobs = true;
    public static int visibilityCacheTicks = 3;

    private IceModConfig() {}

    public static void load() {
        Properties p = new Properties();
        if (Files.exists(FILE)) {
            try (InputStream in = Files.newInputStream(FILE)) {
                p.load(in);
            } catch (IOException e) {
                System.err.println("[IceMod] Could not read config: " + e.getMessage());
            }
        }

        autoSprint = Boolean.parseBoolean(p.getProperty("iceSprint.enabled", "true"));
        hideOccludedMobs = Boolean.parseBoolean(p.getProperty("iceOptimize.hideMobsBehindBlocks", "true"));
        try {
            visibilityCacheTicks = Math.max(1, Math.min(10,
                    Integer.parseInt(p.getProperty("iceOptimize.visibilityCacheTicks", "3"))));
        } catch (NumberFormatException ignored) {
            visibilityCacheTicks = 3;
        }

        p.setProperty("iceSprint.enabled", Boolean.toString(autoSprint));
        p.setProperty("iceOptimize.hideMobsBehindBlocks", Boolean.toString(hideOccludedMobs));
        p.setProperty("iceOptimize.visibilityCacheTicks", Integer.toString(visibilityCacheTicks));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "IceMod settings. Restart Minecraft after changing these values.");
            }
        } catch (IOException e) {
            System.err.println("[IceMod] Could not save config: " + e.getMessage());
        }
    }
}
