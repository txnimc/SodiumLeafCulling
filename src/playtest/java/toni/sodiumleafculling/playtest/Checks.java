package toni.sodiumleafculling.playtest;

import toni.sodiumleafculling.*;

import ol1v3.comparator.api.CheckSet;

/** Sodium Leaf Culling's playtest checks (`java <name>` in dev/playtest scripts). Only part of dev runs, never of the release jar. */
public final class Checks implements CheckSet {
    @Override
    public void register() {
        LeafChecks.register();
    }
}
