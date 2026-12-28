package toni.sodiumleafculling.mixin.sodium;

import me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import toni.sodiumleafculling.LeafCulling;
import toni.sodiumleafculling.SolidBuffers;

/**
 * Enclosed leaves are meshed as solid blocks. This old Sodium picks the buffer of the block's render layer before it calls
 * the block renderer, which here takes the solid layer's instead. (Not done with a redirect of that call: Indium has one.)
 * Only added by LeafCullingMixinPlugin.
 */
@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = me.jellysquid.mods.sodium.client.render.pipeline.BlockRenderer.class, remap = false)
public abstract class BlockRendererMixin implements SolidBuffers {
    @Unique
    private ChunkBuildBuffers sodium_leaf_culling$buffers;

    @Override
    public void sodium_leaf_culling$setBuffers(ChunkBuildBuffers buffers) {
        this.sodium_leaf_culling$buffers = buffers;
    }

    //? if >=1.17 {
    @ModifyVariable(method = "renderModel", at = @At("HEAD"), argsOnly = true, remap = false)
    private me.jellysquid.mods.sodium.client.render.chunk.compile.buffers.ChunkModelBuilder sodium_leaf_culling$solidLeaves(
            me.jellysquid.mods.sodium.client.render.chunk.compile.buffers.ChunkModelBuilder buffer, BlockAndTintGetter world, BlockState state, BlockPos pos) {
    //?} else {
    /*@ModifyVariable(method = "renderModel", at = @At("HEAD"), argsOnly = true, remap = false)
    private me.jellysquid.mods.sodium.client.render.chunk.compile.buffers.ChunkModelBuffers sodium_leaf_culling$solidLeaves(
            me.jellysquid.mods.sodium.client.render.chunk.compile.buffers.ChunkModelBuffers buffer, BlockAndTintGetter world, BlockState state, BlockPos pos) {
    *///?}
        if (this.sodium_leaf_culling$buffers == null || !LeafCulling.renderSolid(state, world, pos)) return buffer;
        return this.sodium_leaf_culling$buffers.get(RenderType.solid());
    }
}
