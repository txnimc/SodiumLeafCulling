package toni.sodiumleafculling.mixin.sodium;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import toni.sodiumleafculling.SolidBuffers;

/** Tells the block renderer which buffers the section goes into (BlockRendererMixin). Only added by LeafCullingMixinPlugin. */
@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = me.jellysquid.mods.sodium.client.render.chunk.tasks.ChunkRenderRebuildTask.class, remap = false)
public abstract class RebuildTaskMixin {
    //? if >=1.17 {
    @Inject(method = "performBuild", at = @At("HEAD"), remap = false)
    private void sodium_leaf_culling$buffers(me.jellysquid.mods.sodium.client.gl.compile.ChunkBuildContext context,
            me.jellysquid.mods.sodium.client.util.task.CancellationSource cancellation, CallbackInfoReturnable<?> cir) {
        ((SolidBuffers) context.cache.getBlockRenderer()).sodium_leaf_culling$setBuffers(context.buffers);
    }
    //?} else {
    /*@Inject(method = "performBuild", at = @At("HEAD"), remap = false)
    private void sodium_leaf_culling$buffers(me.jellysquid.mods.sodium.client.render.pipeline.context.ChunkRenderCacheLocal cache,
            me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers buffers,
            me.jellysquid.mods.sodium.client.util.task.CancellationSource cancellation, CallbackInfoReturnable<?> cir) {
        ((SolidBuffers) cache.getBlockRenderer()).sodium_leaf_culling$setBuffers(buffers);
    }
    *///?}
}
