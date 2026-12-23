package com.astravoid.astraclient.client.performance;

import com.astravoid.astraclient.Astraclient;
import com.astravoid.astraclient.client.config.ClientSettingsStore.PerformanceProfile;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.GraphicsPreset;
import net.minecraft.server.level.ParticleStatus;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Applies lightweight graphics presets while preserving the player's original
 * values in an ASTRACLIENT-owned file. CUSTOM restores that saved baseline.
 */
public final class PerformanceProfileManager {
    private static final Path BASELINE_FILE = FabricLoader.getInstance()
            .getConfigDir().resolve("astraclient/performance-baseline.properties");

    private PerformanceProfileManager() {
    }

    public static void apply(Options options, PerformanceProfile profile) {
        if (profile == PerformanceProfile.CUSTOM) {
            restoreBaseline(options);
            options.save();
            return;
        }

        captureBaselineIfMissing(options);

        switch (profile) {
            case MAXIMUM_FPS -> set(options, 6, 4, 0.5, GraphicsPreset.FAST,
                    CloudStatus.OFF, ParticleStatus.MINIMAL, false, false, 0, 3, 0.0, 0);
            case LOW -> set(options, 8, 5, 0.6, GraphicsPreset.FAST,
                    CloudStatus.OFF, ParticleStatus.MINIMAL, false, false, 0, 4, 0.0, 0);
            case BALANCED -> set(options, 10, 6, 0.75, GraphicsPreset.FAST,
                    CloudStatus.FAST, ParticleStatus.DECREASED, false, true, 1, 5, 0.15, 0);
            case HIGH -> set(options, 14, 8, 1.0, GraphicsPreset.FANCY,
                    CloudStatus.FAST, ParticleStatus.ALL, true, true, 2, 7, 0.3, 1);
            case ULTRA -> set(options, 20, 12, 1.5, GraphicsPreset.FANCY,
                    CloudStatus.FANCY, ParticleStatus.ALL, true, true, 3, 10, 0.5, 2);
            case CUSTOM -> restoreBaseline(options);
        }

        options.save();
        Astraclient.LOGGER.info("Applied ASTRACLIENT performance profile '{}'.", profile.id());
    }

    private static void set(
            Options options,
            int renderDistance,
            int simulationDistance,
            double entityDistance,
            GraphicsPreset graphics,
            CloudStatus clouds,
            ParticleStatus particles,
            boolean ambientOcclusion,
            boolean entityShadows,
            int biomeBlend,
            int weatherRadius,
            double chunkFade,
            int anisotropy
    ) {
        options.renderDistance().set(renderDistance);
        options.simulationDistance().set(simulationDistance);
        options.entityDistanceScaling().set(entityDistance);
        options.graphicsPreset().set(graphics);
        options.cloudStatus().set(clouds);
        options.particles().set(particles);
        options.ambientOcclusion().set(ambientOcclusion);
        options.entityShadows().set(entityShadows);
        options.biomeBlendRadius().set(biomeBlend);
        options.weatherRadius().set(weatherRadius);
        options.chunkSectionFadeInTime().set(chunkFade);
        options.maxAnisotropyBit().set(anisotropy);
    }

    private static void captureBaselineIfMissing(Options options) {
        if (Files.exists(BASELINE_FILE)) {
            return;
        }

        Properties values = new Properties();
        put(values, "renderDistance", options.renderDistance());
        put(values, "simulationDistance", options.simulationDistance());
        put(values, "entityDistanceScaling", options.entityDistanceScaling());
        put(values, "graphicsPreset", options.graphicsPreset());
        put(values, "cloudStatus", options.cloudStatus());
        put(values, "particles", options.particles());
        put(values, "ambientOcclusion", options.ambientOcclusion());
        put(values, "entityShadows", options.entityShadows());
        put(values, "biomeBlendRadius", options.biomeBlendRadius());
        put(values, "weatherRadius", options.weatherRadius());
        put(values, "chunkSectionFadeInTime", options.chunkSectionFadeInTime());
        put(values, "maxAnisotropyBit", options.maxAnisotropyBit());

        try {
            Files.createDirectories(BASELINE_FILE.getParent());
            try (OutputStream output = Files.newOutputStream(BASELINE_FILE)) {
                values.store(output, "ASTRACLIENT original Minecraft graphics settings");
            }
            Astraclient.LOGGER.info("Saved the original Minecraft graphics settings for profile restore.");
        } catch (IOException exception) {
            Astraclient.LOGGER.error("Could not save the performance baseline; profile changes may not be reversible.", exception);
        }
    }

    private static void restoreBaseline(Options options) {
        if (!Files.exists(BASELINE_FILE)) {
            Astraclient.LOGGER.warn("No saved performance baseline exists; CUSTOM will leave current graphics settings unchanged.");
            return;
        }

        Properties values = new Properties();
        try (InputStream input = Files.newInputStream(BASELINE_FILE)) {
            values.load(input);
            restore(values, "renderDistance", options.renderDistance(), Integer::valueOf);
            restore(values, "simulationDistance", options.simulationDistance(), Integer::valueOf);
            restore(values, "entityDistanceScaling", options.entityDistanceScaling(), Double::valueOf);
            restoreEnum(values, "graphicsPreset", options.graphicsPreset(), GraphicsPreset.class);
            restoreEnum(values, "cloudStatus", options.cloudStatus(), CloudStatus.class);
            restoreEnum(values, "particles", options.particles(), ParticleStatus.class);
            restore(values, "ambientOcclusion", options.ambientOcclusion(), Boolean::valueOf);
            restore(values, "entityShadows", options.entityShadows(), Boolean::valueOf);
            restore(values, "biomeBlendRadius", options.biomeBlendRadius(), Integer::valueOf);
            restore(values, "weatherRadius", options.weatherRadius(), Integer::valueOf);
            restore(values, "chunkSectionFadeInTime", options.chunkSectionFadeInTime(), Double::valueOf);
            restore(values, "maxAnisotropyBit", options.maxAnisotropyBit(), Integer::valueOf);
            Astraclient.LOGGER.info("Restored the saved Minecraft graphics settings.");
        } catch (IOException | IllegalArgumentException exception) {
            Astraclient.LOGGER.error("Could not restore the saved performance baseline.", exception);
        }
    }

    private static <T> void put(Properties values, String key, OptionInstance<T> option) {
        Object value = option.get();
        values.setProperty(key, value instanceof Enum<?> enumValue
                ? enumValue.name()
                : String.valueOf(value));
    }

    private static <T> void restore(
            Properties values,
            String key,
            OptionInstance<T> option,
            java.util.function.Function<String, T> parser
    ) {
        String value = values.getProperty(key);
        if (value != null) {
            option.set(parser.apply(value));
        }
    }

    private static <T extends Enum<T>> void restoreEnum(
            Properties values,
            String key,
            OptionInstance<T> option,
            Class<T> enumType
    ) {
        restore(values, key, option, value -> Enum.valueOf(enumType, value));
    }
}
