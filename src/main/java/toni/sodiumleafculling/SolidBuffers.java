package toni.sodiumleafculling;

import me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers;

/** Added to Sodium's block renderer by a mixin: the buffers of the chunk section it is meshing right now. */
public interface SolidBuffers {
    void sodium_leaf_culling$setBuffers(ChunkBuildBuffers buffers);
}
