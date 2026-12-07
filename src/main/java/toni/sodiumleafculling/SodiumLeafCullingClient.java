package toni.sodiumleafculling;

import toni.sodiumleafculling.platform.Platform;
import toni.sodiumleafculling.playtest.PlaytestChecks;

/** Client-only setup, called by each loader's client entry after {@link SodiumLeafCulling#init}. Never runs on a dedicated server. */
public final class SodiumLeafCullingClient {
    private SodiumLeafCullingClient() {
    }

    public static void init() {
        LeafCullingConfig.load();

        // The setting in Sodium's video settings, when Sodium Options API is there (reached by name: it is optional).
        if (Platform.get().isModLoaded("sodium_options_api")) {
            try {
                Class.forName("toni.sodiumleafculling.compat.OptionsPage").getMethod("register").invoke(null);
            } catch (ReflectiveOperationException | LinkageError e) {
                SodiumLeafCulling.LOG.warn("Could not add the leaf culling setting to Sodium's settings", e);
            }
        } else {
            SodiumLeafCulling.LOG.info("Sodium Options API is not installed: the mode is set in config/{} only", LeafCullingConfig.FILE_NAME);
        }

        // Checks a playtest script can run with `java <name>` (dev/playtest/README.md). Registering is free; they only
        // run during a playtest. Add one for each feature you want checked from inside the game.
        PlaytestChecks.register("mod_loaded", () -> PlaytestChecks.result(Platform.get() != null,
            "platform " + (Platform.get() == null ? "missing" : Platform.get().loader())));
        toni.sodiumleafculling.selftest.LeafChecks.register();
        SodiumLeafCulling.LOG.info("{} client ready", SodiumLeafCulling.NAME);
    }
}
