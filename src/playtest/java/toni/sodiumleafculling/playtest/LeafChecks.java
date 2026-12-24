package toni.sodiumleafculling.playtest;

import toni.sodiumleafculling.LeafCulling;
import toni.sodiumleafculling.LeafCullingConfig;
import toni.sodiumleafculling.LeafCullingQuality;

/** Playtest checks (dev/playtest/client/leaves.txt): the mode, and what the meshing threads did since the last reset. */
public final class LeafChecks {
    private LeafChecks() {
    }

    public static void register() {
        // java active  -> the Sodium mixins were added (not the case with Xenon or without Sodium)
        ol1v3.comparator.api.Checks.register("active", () -> ol1v3.comparator.api.Checks.result(toni.sodiumleafculling.mixin.LeafCullingMixinPlugin.active, toni.sodiumleafculling.mixin.LeafCullingMixinPlugin.active ? "Sodium mixins added" : "switched off"));
        ol1v3.comparator.api.Checks.register("inactive", () -> ol1v3.comparator.api.Checks.result(!toni.sodiumleafculling.mixin.LeafCullingMixinPlugin.active, toni.sodiumleafculling.mixin.LeafCullingMixinPlugin.active ? "Sodium mixins added" : "switched off"));

        // java mode HOLLOW  -> switch the mode like the settings page does (chunks placed after that use it)
        ol1v3.comparator.api.Checks.registerWithArgument("mode", arg -> {
            LeafCullingConfig.setQuality(LeafCullingQuality.valueOf(arg.trim()));
            LeafCullingConfig.save();
            LeafCulling.FACES_HIDDEN.reset();
            LeafCulling.SOLID_LEAVES.reset();
            return ol1v3.comparator.api.Checks.result(true, LeafCullingConfig.quality().name());
        });

        // java hidden yes|no, java solid yes|no  -> since the last `java mode`: leaf faces were dropped / leaves were meshed solid
        ol1v3.comparator.api.Checks.registerWithArgument("hidden", arg -> expect(arg, LeafCulling.FACES_HIDDEN.sum(), "faces hidden"));
        ol1v3.comparator.api.Checks.registerWithArgument("solid", arg -> expect(arg, LeafCulling.SOLID_LEAVES.sum(), "solid leaf quads or blocks"));

        // java solid_mode  -> in a solid mode: faces dropped and leaves solid, or neither with a shader pack that cuts holes in solid leaves
        ol1v3.comparator.api.Checks.register("solid_mode", () -> {
            boolean wanted = !toni.sodiumleafculling.ShaderPacks.cutHolesInSolidLeaves();
            long hidden = LeafCulling.FACES_HIDDEN.sum();
            long solid = LeafCulling.SOLID_LEAVES.sum();
            return ol1v3.comparator.api.Checks.result(wanted == (hidden > 0) && wanted == (solid > 0),
                hidden + " faces hidden, " + solid + " solid, shader pack " + (toni.sodiumleafculling.ShaderPacks.inUse() ? "on" : "off"));
        });
    }

    private static ol1v3.comparator.api.Checks.Result expect(String arg, long count, String what) {
        boolean wanted = arg.trim().equals("yes");
        return ol1v3.comparator.api.Checks.result(wanted == (count > 0), count + " " + what);
    }
}
