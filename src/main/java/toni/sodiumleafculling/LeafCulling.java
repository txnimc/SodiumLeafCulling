package toni.sodiumleafculling;

import java.util.concurrent.atomic.LongAdder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import toni.sodiumleafculling.playtest.Playtest;

/**
 * The culling rules. Called by the Sodium mixins (mixin/sodium) on chunk meshing threads: no shared state but the
 * setting and two counters that only count during a playtest.
 */
public final class LeafCulling {
    private static final Direction[] DIRECTIONS = Direction.values();
    private static final boolean COUNTING = Playtest.ACTIVE;
    public static final LongAdder FACES_HIDDEN = new LongAdder();
    public static final LongAdder SOLID_LEAVES = new LongAdder();

    private LeafCulling() {
    }

    /** True: don't draw this face of the block. Asked for every block face Sodium would draw. */
    public static boolean hideFace(BlockState self, BlockGetter view, BlockPos pos, Direction facing) {
        if (self == null || view == null || !(self.getBlock() instanceof LeavesBlock)) return false;
        LeafCullingQuality quality = LeafCullingConfig.quality();
        boolean hide = false;
        if (quality == LeafCullingQuality.HOLLOW) {
            hide = deepInLeaves(view, pos, facing, 2);
        } else if (quality.isSolid()) {
            BlockPos otherPos = pos.relative(facing);
            hide = view.getBlockState(otherPos).getBlock() instanceof LeavesBlock && surroundedByLeaves(view, otherPos, quality);
        }
        if (hide && COUNTING) FACES_HIDDEN.increment();
        return hide;
    }

    /** True: draw this leaf block as a solid block (no transparency, so no overdraw behind it). */
    public static boolean renderSolid(BlockState state, BlockGetter view, BlockPos pos) {
        if (state == null || view == null || !(state.getBlock() instanceof LeavesBlock)) return false;
        LeafCullingQuality quality = LeafCullingConfig.quality();
        if (!quality.isSolid() || !surroundedByLeaves(view, pos, quality)) return false;
        if (COUNTING) SOLID_LEAVES.increment();
        return true;
    }

    /** Every side (in the aggressive mode: every horizontal side) is a leaf block or a solid block. */
    public static boolean surroundedByLeaves(BlockGetter view, BlockPos pos, LeafCullingQuality quality) {
        boolean aggressive = quality == LeafCullingQuality.SOLID_AGGRESSIVE;
        BlockPos.MutableBlockPos side = new BlockPos.MutableBlockPos();
        for (Direction direction : DIRECTIONS) {
            if (aggressive && direction.getAxis() == Direction.Axis.Y) continue;
            side.setWithOffset(pos, direction);
            BlockState state = view.getBlockState(side);
            if (state.getBlock() instanceof LeavesBlock) continue;
            if (isSolid(state, view, side)) continue;
            return false;
        }
        return true;
    }

    /** The next `depth` blocks in that direction are all leaves. */
    public static boolean deepInLeaves(BlockGetter view, BlockPos pos, Direction facing, int depth) {
        BlockPos.MutableBlockPos next = new BlockPos.MutableBlockPos().set(pos);
        for (int i = 1; i <= depth; i++) {
            next.move(facing);
            BlockState state = view.getBlockState(next);
            if (i == 1 && state.getBlock() instanceof AirBlock) return false;
            if (!(state.getBlock() instanceof LeavesBlock)) return false;
        }
        return true;
    }

    private static boolean isSolid(BlockState state, BlockGetter view, BlockPos pos) {
        //? if >=26.1 {
        return state.isSolidRender();
        //?} else {
        /*return state.isSolidRender(view, pos);
        *///?}
    }
}
