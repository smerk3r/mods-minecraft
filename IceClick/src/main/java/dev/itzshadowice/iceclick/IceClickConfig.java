package dev.itzshadowice.iceclick;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class IceClickConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("iceclick.properties");

    public boolean fastBreak = false;
    public boolean fastPlace = false;
    public boolean quickBridge = false;
    public boolean reloadMonitor = true;
    public int intervalTicks = 2;
    public int assistDistance = 1;

    public void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
            fastBreak = Boolean.parseBoolean(p.getProperty("fastBreak", "false"));
            fastPlace = Boolean.parseBoolean(p.getProperty("fastPlace", "false"));
            quickBridge = Boolean.parseBoolean(p.getProperty("quickBridge", "false"));
            reloadMonitor = Boolean.parseBoolean(p.getProperty("reloadMonitor", "true"));
            intervalTicks = clamp(parseInt(p.getProperty("intervalTicks"), 2), 1, 8);
            assistDistance = clamp(parseInt(p.getProperty("assistDistance"), 1), 1, 4);
        } catch (IOException ignored) {
            // Keep safe defaults if the config cannot be read.
        }
    }

    public void save() {
        Properties p = new Properties();
        p.setProperty("fastBreak", Boolean.toString(fastBreak));
        p.setProperty("fastPlace", Boolean.toString(fastPlace));
        p.setProperty("quickBridge", Boolean.toString(quickBridge));
        p.setProperty("reloadMonitor", Boolean.toString(reloadMonitor));
        p.setProperty("intervalTicks", Integer.toString(intervalTicks));
        p.setProperty("assistDistance", Integer.toString(assistDistance));
        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream out = Files.newOutputStream(FILE)) {
                p.store(out, "IceClick settings");
            }
        } catch (IOException ignored) {
            // A read-only config directory should not crash the game.
        }
    }

    private static int parseInt(String value, int fallback) {
        try { return Integer.parseInt(value); }
        catch (NumberFormatException ignored) { return fallback; }
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }
}
