package toni.sodiumleafculling;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import toni.sodiumleafculling.platform.Platform;

/**
 * The one setting, in config/sodium_leaf_culling.json. Read on chunk meshing threads, so it is a volatile field; a
 * change only shows after the chunks are rebuilt (the settings page asks Sodium for a renderer reload).
 */
public final class LeafCullingConfig {
    public static final String FILE_NAME = "sodium_leaf_culling.json";
    public static final LeafCullingQuality DEFAULT = LeafCullingQuality.SOLID_AGGRESSIVE;

    private static volatile LeafCullingQuality quality = DEFAULT;

    private LeafCullingConfig() {
    }

    public static LeafCullingQuality quality() {
        return quality;
    }

    public static void setQuality(LeafCullingQuality value) {
        quality = value == null ? DEFAULT : value;
    }

    private static Path file() {
        return Platform.get().configDir().resolve(FILE_NAME);
    }

    public static void load() {
        Path file = file();
        if (!Files.exists(file)) {
            save();
            return;
        }
        try {
            JsonObject json = JsonParser.parseString(Files.readString(file, StandardCharsets.UTF_8)).getAsJsonObject();
            quality = LeafCullingQuality.valueOf(json.get("quality").getAsString().trim().toUpperCase(java.util.Locale.ROOT));
        } catch (IOException | RuntimeException e) {
            SodiumLeafCulling.LOG.warn("Could not read config/{}, using {}", FILE_NAME, DEFAULT, e);
            quality = DEFAULT;
        }
    }

    public static void save() {
        JsonObject json = new JsonObject();
        json.addProperty("_comment", "quality: NONE, HOLLOW, SOLID or SOLID_AGGRESSIVE");
        json.addProperty("quality", quality.name());
        try {
            Files.createDirectories(file().getParent());
            Files.writeString(file(), new GsonBuilder().setPrettyPrinting().create().toJson(json) + "\n", StandardCharsets.UTF_8);
        } catch (IOException e) {
            SodiumLeafCulling.LOG.warn("Could not write config/{}", FILE_NAME, e);
        }
    }
}
