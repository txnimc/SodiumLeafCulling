package toni.sodiumleafculling.mixin.sodium;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.sodiumleafculling.LeafContext;
import toni.sodiumleafculling.LeafCulling;

/**
 * "Should this block face be drawn?": leaf faces the mode hides are answered with no. Sodium 0.9 (26.x) asks its block
 * render context, older Sodium and Embeddium ask their BlockOcclusionCache. Only added by LeafCullingMixinPlugin.
 * Targets are named without descriptors and never remapped: they are Sodium's own methods.
 */
//? if >=26.1 {
@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = net.caffeinemc.mods.sodium.client.render.model.AbstractBlockRenderContext.class, remap = false)
public abstract class OcclusionMixin implements LeafContext {
    @Shadow protected BlockState state;
    @Shadow protected BlockPos pos;
    @Shadow protected net.caffeinemc.mods.sodium.client.world.LevelSlice slice;

    @Override
    public BlockState sodium_leaf_culling$state() {
        return this.state;
    }

    @Override
    public BlockPos sodium_leaf_culling$pos() {
        return this.pos;
    }

    @Override
    public BlockGetter sodium_leaf_culling$view() {
        return this.slice;
    }

    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true, remap = false)
    private void sodium_leaf_culling$hideLeafFace(Direction facing, CallbackInfoReturnable<Boolean> cir) {
        if (LeafCulling.hideFace(this.state, this.slice, this.pos, facing)) cir.setReturnValue(false);
    }
}
//?}
//? if >=1.21 <26.1 {
/*@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache.class, remap = false)
public abstract class OcclusionMixin {
    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true, remap = false)
    private void sodium_leaf_culling$hideLeafFace(BlockState state, BlockGetter view, BlockPos pos, Direction facing, CallbackInfoReturnable<Boolean> cir) {
        if (LeafCulling.hideFace(state, view, pos, facing)) cir.setReturnValue(false);
    }
}
*///?}
//? if <1.21 {
/*@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache.class, remap = false)
public abstract class OcclusionMixin {
    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true, remap = false)
    private void sodium_leaf_culling$hideLeafFace(BlockState state, BlockGetter view, BlockPos pos, Direction facing, CallbackInfoReturnable<Boolean> cir) {
        if (LeafCulling.hideFace(state, view, pos, facing)) cir.setReturnValue(false);
    }
}
*///?}
