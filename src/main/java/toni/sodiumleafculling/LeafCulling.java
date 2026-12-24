package toni.sodiumleafculling;

import java.util.concurrent.atomic.LongAdder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;

/**
 * The culling rules. Called by the Sodium mixins (mixin/sodium) on chunk meshing threads: no shared state but the
 * setting and two counters that only count during a playtest.
 */
public final class LeafCulling {
    private static final Direction[] DIRECTIONS = Direction.values();
    private static final boolean COUNTING = System.getProperty("comparator.playtest.mod") != null;
    public static final LongAdder FACES_HIDDEN = new LongAdder();
    public static final LongAdder SOLID_LEAVES = new LongAdder();

    private LeafCulling() {
    }

    /** A leaf block: vanilla's class, or any block in the leaves tag (modded leaves that are not LeavesBlock). */
    public static boolean isLeaves(BlockState state) {
        return state.getBlock() instanceof LeavesBlock || state.is(net.minecraft.tags.BlockTags.LEAVES);
    }

    /** True: don't draw this face of the block. Asked for every block face Sodium would draw. */
    public static boolean hideFace(BlockState self, BlockGetter view, BlockPos pos, Direction facing) {
        if (self == null || view == null || !(isLeaves(self))) return false;
        LeafCullingQuality quality = LeafCullingConfig.quality();
        boolean hide = false;
        if (quality == LeafCullingQuality.HOLLOW) {
            hide = deepInLeaves(view, pos, facing, 2);
        } else if (quality.isSolid()) {
            BlockPos otherPos = pos.relative(facing);
            // only behind a leaf that really is opaque: behind a see-through one the canopy would look hollow
            hide = drawnSolid(view.getBlockState(otherPos), view, otherPos, quality);
        }
        if (hide && COUNTING) FACES_HIDDEN.increment();
        return hide;
    }

    /** True: draw this leaf block as a solid block (no transparency, so no overdraw behind it). */
    public static boolean renderSolid(BlockState state, BlockGetter view, BlockPos pos) {
        if (state == null || view == null) return false;
        LeafCullingQuality quality = LeafCullingConfig.quality();
        if (!quality.isSolid() || !drawnSolid(state, view, pos, quality)) return false;
        if (COUNTING) SOLID_LEAVES.increment();
        return true;
    }

    /** The leaf block at that position ends up as an opaque block. Both rules above must agree on this. */
    private static boolean drawnSolid(BlockState state, BlockGetter view, BlockPos pos, LeafCullingQuality quality) {
        return isLeaves(state) && surroundedByLeaves(view, pos, quality) && !bushy(state) && !ShaderPacks.cutHolesInSolidLeaves();
    }

    private record ModelInfo(Object model, boolean bushy) {
    }

    private static final java.util.concurrent.ConcurrentHashMap<BlockState, ModelInfo> MODELS = new java.util.concurrent.ConcurrentHashMap<>();

    /**
     * The leaf model has quads that are not on a block face (bushy leaves from resource packs or Better Foliage). Such a
     * block is never drawn solid: its overhanging quads would turn opaque. Remembered per model, so a resource pack
     * change is seen.
     */
    public static boolean bushy(BlockState state) {
        Object model = model(state);
        ModelInfo known = MODELS.get(state);
        if (known != null && known.model() == model) return known.bushy();
        boolean bushy;
        try {
            bushy = hasFreeQuads(model, state);
        } catch (RuntimeException e) {
            bushy = false;
        }
        MODELS.put(state, new ModelInfo(model, bushy));
        return bushy;
    }

    private static Object model(BlockState state) {
        //? if >=26.1 {
        return net.minecraft.client.Minecraft.getInstance().getModelManager().getBlockStateModelSet().get(state);
        //?} else {
        /*return net.minecraft.client.Minecraft.getInstance().getBlockRenderer().getBlockModel(state);
        *///?}
    }

    private static boolean hasFreeQuads(Object model, BlockState state) {
        //? if >=26.1 {
        var parts = new java.util.ArrayList<net.minecraft.client.renderer.block.dispatch.BlockStateModelPart>();
        ((net.minecraft.client.renderer.block.dispatch.BlockStateModel) model).collectParts(net.minecraft.util.RandomSource.create(42L), parts);
        for (var part : parts) {
            if (!part.getQuads(null).isEmpty()) return true;
        }
        return false;
        //?} else {
        /*return !((net.minecraft.client.resources.model.BakedModel) model).getQuads(state, null, net.minecraft.util.RandomSource.create(42L)).isEmpty();
        *///?}
    }

    /** Every side (in the aggressive mode: every horizontal side) is a leaf block or a solid block. */
    public static boolean surroundedByLeaves(BlockGetter view, BlockPos pos, LeafCullingQuality quality) {
        boolean aggressive = quality == LeafCullingQuality.SOLID_AGGRESSIVE;
        BlockPos.MutableBlockPos side = new BlockPos.MutableBlockPos();
        for (Direction direction : DIRECTIONS) {
            if (aggressive && direction.getAxis() == Direction.Axis.Y) continue;
            side.setWithOffset(pos, direction);
            BlockState state = view.getBlockState(side);
            if (isLeaves(state)) continue;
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
            if (!(isLeaves(state))) return false;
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
