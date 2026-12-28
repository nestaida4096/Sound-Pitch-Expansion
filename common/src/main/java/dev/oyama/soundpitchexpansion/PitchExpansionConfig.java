package dev.oyama.soundpitchexpansion;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Startup-only configuration. No file access occurs during sound playback. */
public final class PitchExpansionConfig {
    private static volatile boolean initialized;
    private static volatile boolean enabled;
    private static boolean firstPitchCallLogged;

    private PitchExpansionConfig() {}

    public static synchronized void initialize(Path configDirectory) {
        if (initialized) return;
        Path file = configDirectory.resolve("sound-pitch-expansion.properties");
        Properties properties = new Properties();
        try {
            Files.createDirectories(configDirectory);
            if (Files.notExists(file)) {
                properties.setProperty("enabled", "true");
                try (java.io.BufferedWriter writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
                    properties.store(writer, "Sound Pitch Expansion - read once at startup");
                }
            } else {
                try (java.io.BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
                    properties.load(reader);
                }
            }
            String value = properties.getProperty("enabled", "true").trim();
            if (!"true".equalsIgnoreCase(value) && !"false".equalsIgnoreCase(value))
                throw new IllegalArgumentException("enabled must be true or false");
            enabled = Boolean.parseBoolean(value);
            initialized = true;
            System.out.println("[SoundPitchExpansion] config loaded: enabled=" + enabled + ", file=" + file);
        } catch (IOException | IllegalArgumentException exception) {
            enabled = false;
            initialized = true;
            System.err.println("[SoundPitchExpansion] Config load failed; expansion disabled: " + file);
            exception.printStackTrace(System.err);
        }
    }

    public static boolean isEnabled() { return initialized && enabled; }
    public static boolean isUsablePitch(float pitch) { return Float.isFinite(pitch) && pitch > 0.0F; }

    /**
     * Called by the SoundEngine mixin. Logs the first invocation so runtime
     * reports can distinguish a missing mixin from a disabled config or a
     * pitch value that was already clamped before reaching SoundEngine.
     */
    public static synchronized float overridePitch(float requestedPitch, float vanillaPitch) {
        boolean active = isEnabled();
        float result = active && isUsablePitch(requestedPitch) ? requestedPitch : vanillaPitch;
        if (!firstPitchCallLogged) {
            firstPitchCallLogged = true;
            System.out.println("[SoundPitchExpansion] SoundEngine mixin active: enabled=" + active
                    + ", requestedPitch=" + requestedPitch + ", vanillaPitch=" + vanillaPitch
                    + ", resultPitch=" + result);
        }
        return result;
    }
}
