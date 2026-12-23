package com.astravoid.astraclient.client.config;

import com.astravoid.astraclient.Astraclient;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Properties;

/**
 * Stores ASTRACLIENT-owned settings separately from Minecraft and third-party mod configs.
 * Performance and HUD profiles are deliberately independent.
 */
public final class ClientSettingsStore {
    private static final String PERFORMANCE_KEY = "profile.performance";
    private static final String HUD_KEY = "profile.hud";
    private static final String HUD_FPS_KEY = "hud.widget.fps";
    private static final String HUD_COORDINATES_KEY = "hud.widget.coordinates";
    private static final String HUD_FPS_X_KEY = "hud.widget.fps.x";
    private static final String HUD_FPS_Y_KEY = "hud.widget.fps.y";
    private static final String HUD_COORDINATES_X_KEY = "hud.widget.coordinates.x";
    private static final String HUD_COORDINATES_Y_KEY = "hud.widget.coordinates.y";

    private final Path configDirectory =
            FabricLoader.getInstance().getConfigDir().resolve("astraclient");
    private final Path settingsFile = configDirectory.resolve("client.properties");

    private PerformanceProfile performanceProfile = PerformanceProfile.BALANCED;
    private HudProfile hudProfile = HudProfile.MINIMAL;
    private boolean fpsWidgetEnabled = true;
    private boolean coordinatesWidgetEnabled = false;
    private int fpsX = 8;
    private int fpsY = 8;
    private int coordinatesX = 8;
    private int coordinatesY = 20;

    public void load() {
        if (!Files.exists(settingsFile)) {
            save();
            return;
        }

        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(settingsFile)) {
            properties.load(input);
            performanceProfile = PerformanceProfile.fromId(
                    properties.getProperty(PERFORMANCE_KEY, PerformanceProfile.BALANCED.id())
            );
            hudProfile = HudProfile.fromId(
                    properties.getProperty(HUD_KEY, HudProfile.MINIMAL.id())
            );
            fpsWidgetEnabled = Boolean.parseBoolean(properties.getProperty(HUD_FPS_KEY, "true"));
            coordinatesWidgetEnabled = Boolean.parseBoolean(properties.getProperty(HUD_COORDINATES_KEY, "false"));
            fpsX = readPosition(properties, HUD_FPS_X_KEY, 8);
            fpsY = readPosition(properties, HUD_FPS_Y_KEY, 8);
            coordinatesX = readPosition(properties, HUD_COORDINATES_X_KEY, 8);
            coordinatesY = readPosition(properties, HUD_COORDINATES_Y_KEY, 20);
        } catch (IOException exception) {
            Astraclient.LOGGER.error("Could not load ASTRACLIENT settings; using safe defaults.", exception);
            performanceProfile = PerformanceProfile.BALANCED;
            hudProfile = HudProfile.MINIMAL;
        }
    }

    public void save() {
        Properties properties = new Properties();
        properties.setProperty(PERFORMANCE_KEY, performanceProfile.id());
        properties.setProperty(HUD_KEY, hudProfile.id());
        properties.setProperty(HUD_FPS_KEY, Boolean.toString(fpsWidgetEnabled));
        properties.setProperty(HUD_COORDINATES_KEY, Boolean.toString(coordinatesWidgetEnabled));
        properties.setProperty(HUD_FPS_X_KEY, Integer.toString(fpsX));
        properties.setProperty(HUD_FPS_Y_KEY, Integer.toString(fpsY));
        properties.setProperty(HUD_COORDINATES_X_KEY, Integer.toString(coordinatesX));
        properties.setProperty(HUD_COORDINATES_Y_KEY, Integer.toString(coordinatesY));

        Path temporaryFile = settingsFile.resolveSibling(settingsFile.getFileName() + ".tmp");
        try {
            Files.createDirectories(configDirectory);
            try (OutputStream output = Files.newOutputStream(temporaryFile)) {
                properties.store(output, "ASTRACLIENT settings. Do not edit while the game is running.");
            }

            try {
                Files.move(temporaryFile, settingsFile,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException ignored) {
                Files.move(temporaryFile, settingsFile, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException exception) {
            Astraclient.LOGGER.error("Could not save ASTRACLIENT settings.", exception);
            try {
                Files.deleteIfExists(temporaryFile);
            } catch (IOException cleanupException) {
                Astraclient.LOGGER.warn("Could not clean up temporary settings file.", cleanupException);
            }
        }
    }

    public PerformanceProfile getPerformanceProfile() {
        return performanceProfile;
    }

    public void setPerformanceProfile(PerformanceProfile profile) {
        if (profile == null) {
            throw new IllegalArgumentException("Performance profile cannot be null.");
        }
        performanceProfile = profile;
        save();
    }

    public HudProfile getHudProfile() {
        return hudProfile;
    }

    public void setHudProfile(HudProfile profile) {
        if (profile == null) {
            throw new IllegalArgumentException("HUD profile cannot be null.");
        }
        hudProfile = profile;
        save();
    }

    public boolean isFpsWidgetEnabled() {
        return fpsWidgetEnabled;
    }

    public void setFpsWidgetEnabled(boolean enabled) {
        fpsWidgetEnabled = enabled;
        save();
    }

    public boolean isCoordinatesWidgetEnabled() {
        return coordinatesWidgetEnabled;
    }

    public void setCoordinatesWidgetEnabled(boolean enabled) {
        coordinatesWidgetEnabled = enabled;
        save();
    }

    private static int readPosition(Properties properties, String key, int fallback) {
        try {
            return Math.max(0, Integer.parseInt(properties.getProperty(key, Integer.toString(fallback))));
        } catch (NumberFormatException ignored) {
            return fallback;
        }
    }

    public int getFpsX() { return fpsX; }
    public int getFpsY() { return fpsY; }
    public int getCoordinatesX() { return coordinatesX; }
    public int getCoordinatesY() { return coordinatesY; }

    public void setFpsPosition(int x, int y) {
        fpsX = Math.max(0, x);
        fpsY = Math.max(0, y);
        save();
    }

    public void setCoordinatesPosition(int x, int y) {
        coordinatesX = Math.max(0, x);
        coordinatesY = Math.max(0, y);
        save();
    }

    public enum PerformanceProfile {
        MAXIMUM_FPS("maximum_fps"),
        LOW("low"),
        BALANCED("balanced"),
        HIGH("high"),
        ULTRA("ultra"),
        CUSTOM("custom");

        private final String id;

        PerformanceProfile(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }

        public static PerformanceProfile fromId(String id) {
            for (PerformanceProfile profile : values()) {
                if (profile.id.equalsIgnoreCase(id)) {
                    return profile;
                }
            }
            return BALANCED;
        }
    }

    public enum HudProfile {
        MINIMAL("minimal"),
        PVP("pvp"),
        SURVIVAL("survival"),
        STREAMER("streamer"),
        CUSTOM("custom");

        private final String id;

        HudProfile(String id) {
            this.id = id;
        }

        public String id() {
            return id;
        }

        public static HudProfile fromId(String id) {
            for (HudProfile profile : values()) {
                if (profile.id.equalsIgnoreCase(id)) {
                    return profile;
                }
            }
            return MINIMAL;
        }
    }
}
