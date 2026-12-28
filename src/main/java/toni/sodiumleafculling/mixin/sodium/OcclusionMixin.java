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
@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockOcclusionCache.class, remap = false)
public abstract class OcclusionMixin {
    @Inject(method = "shouldDrawSide", at = @At("HEAD"), cancellable = true, remap = false)
    private void sodium_leaf_culling$hideLeafFace(BlockState state, BlockGetter view, BlockPos pos, Direction facing, CallbackInfoReturnable<Boolean> cir) {
        if (LeafCulling.hideFace(state, view, pos, facing)) cir.setReturnValue(false);
    }
}
