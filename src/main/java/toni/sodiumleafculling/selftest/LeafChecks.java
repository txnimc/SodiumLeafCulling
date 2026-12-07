package toni.sodiumleafculling.selftest;

import toni.sodiumleafculling.LeafCulling;
import toni.sodiumleafculling.LeafCullingConfig;
import toni.sodiumleafculling.LeafCullingQuality;
import toni.sodiumleafculling.playtest.PlaytestChecks;

/** Playtest checks (dev/playtest/client/leaves.txt): the mode, and what the meshing threads did since the last reset. */
public final class LeafChecks {
    private LeafChecks() {
    }

    public static void register() {
        // java active  -> the Sodium mixins were added (not the case with Xenon or without Sodium)
        PlaytestChecks.register("active", () -> PlaytestChecks.result(toni.sodiumleafculling.mixin.LeafCullingMixinPlugin.active, toni.sodiumleafculling.mixin.LeafCullingMixinPlugin.active ? "Sodium mixins added" : "switched off"));
        PlaytestChecks.register("inactive", () -> PlaytestChecks.result(!toni.sodiumleafculling.mixin.LeafCullingMixinPlugin.active, toni.sodiumleafculling.mixin.LeafCullingMixinPlugin.active ? "Sodium mixins added" : "switched off"));

        // java mode HOLLOW  -> switch the mode like the settings page does (chunks placed after that use it)
        PlaytestChecks.registerWithArgument("mode", arg -> {
            LeafCullingConfig.setQuality(LeafCullingQuality.valueOf(arg.trim()));
            LeafCullingConfig.save();
            LeafCulling.FACES_HIDDEN.reset();
            LeafCulling.SOLID_LEAVES.reset();
            return PlaytestChecks.result(true, LeafCullingConfig.quality().name());
        });

        // java hidden yes|no, java solid yes|no  -> since the last `java mode`: leaf faces were dropped / leaves were meshed solid
        PlaytestChecks.registerWithArgument("hidden", arg -> expect(arg, LeafCulling.FACES_HIDDEN.sum(), "faces hidden"));
        PlaytestChecks.registerWithArgument("solid", arg -> expect(arg, LeafCulling.SOLID_LEAVES.sum(), "solid leaf quads or blocks"));
    }

    private static PlaytestChecks.Result expect(String arg, long count, String what) {
        boolean wanted = arg.trim().equals("yes");
        return PlaytestChecks.result(wanted == (count > 0), count + " " + what);
    }
}
