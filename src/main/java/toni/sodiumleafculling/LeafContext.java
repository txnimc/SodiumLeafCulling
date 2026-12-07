package toni.sodiumleafculling;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

/** What Sodium's block render context (0.8 and newer) knows about the block being meshed. Added to it by a mixin. */
public interface LeafContext {
    BlockState sodium_leaf_culling$state();

    BlockPos sodium_leaf_culling$pos();

    /** The chunk section's block view, or null outside chunk meshing. */
    BlockGetter sodium_leaf_culling$view();
}
