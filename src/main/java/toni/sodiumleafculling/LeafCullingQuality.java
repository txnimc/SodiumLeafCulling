package toni.sodiumleafculling;

/** How leaves are culled. The names are the ones the 1.x releases stored. */
public enum LeafCullingQuality {
    /** Leaves are drawn as Sodium draws them. */
    NONE,
    /** Only the outer two layers of a canopy are drawn. */
    HOLLOW,
    /** Leaves enclosed on all six sides are drawn as solid blocks, and the faces against them are dropped. */
    SOLID,
    /** The same, for leaves enclosed on their four sides (above and below don't count). */
    SOLID_AGGRESSIVE;

    public boolean isSolid() {
        return this == SOLID || this == SOLID_AGGRESSIVE;
    }
}
