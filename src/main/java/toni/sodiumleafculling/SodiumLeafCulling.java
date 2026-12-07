package toni.sodiumleafculling;

import toni.sodiumleafculling.platform.Platform;
import toni.sodiumleafculling.playtest.PlaytestBoot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Common entry point. Every loader's entry class (platform/<loader>) calls {@link #init} first, on the client and on
 * a dedicated server. Keep loader-specific code out of here: ask {@link Platform#get()} for what differs.
 */
public final class SodiumLeafCulling {
    public static final String MOD_ID = "sodium_leaf_culling";
    public static final String NAME = "Sodium Leaf Culling";
    public static final Logger LOG = LoggerFactory.getLogger(NAME);

    private SodiumLeafCulling() {
    }

    public static net.minecraft.resources.Identifier id(String path) {
        //? if >=1.21 {
        return net.minecraft.resources.Identifier.fromNamespaceAndPath(MOD_ID, path);
        //?} else {
        /*return new net.minecraft.resources.Identifier(MOD_ID, path);
        *///?}
    }

    public static void init(Platform platform) {
        Platform.set(platform);
        PlaytestBoot.init();
        LOG.info("{} loaded on {}", NAME, platform.loader());
    }
}
