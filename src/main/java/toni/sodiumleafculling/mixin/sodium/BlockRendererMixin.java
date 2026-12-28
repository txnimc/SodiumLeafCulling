package toni.sodiumleafculling.mixin.sodium;

import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import toni.sodiumleafculling.LeafContext;
import toni.sodiumleafculling.LeafCulling;

/**
 * Enclosed leaves are meshed as solid blocks. Each Sodium generation picks the render layer in another place:
 * 0.9 (26.x) has vanilla's "force opaque" switch for fast leaves, 0.8 (1.21.1) picks a material per quad, 0.5 and
 * Embeddium (1.20.1) pick one per block model. Only added by LeafCullingMixinPlugin.
 */
//? if fabric && <1.21 {
@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer.class, remap = false)
public abstract class BlockRendererMixin {
    @Redirect(method = "renderModel", remap = false, at = @At(value = "INVOKE", remap = false,
        target = "Lme/jellysquid/mods/sodium/client/render/chunk/terrain/material/DefaultMaterials;forBlockState"))
    private me.jellysquid.mods.sodium.client.render.chunk.terrain.material.Material sodium_leaf_culling$solidLeaves(BlockState state,
            me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderContext context,
            me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers buffers) {
        if (LeafCulling.renderSolid(state, context.world(), context.pos())) {
            return me.jellysquid.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials.SOLID;
        }
        return me.jellysquid.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials.forBlockState(state);
    }
}
//?}
//? if forge {
/*@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer.class, remap = false)
public abstract class BlockRendererMixin {
    @Redirect(method = "renderModel", remap = false, at = @At(value = "INVOKE", remap = false,
        target = "Lme/jellysquid/mods/sodium/client/render/chunk/terrain/material/DefaultMaterials;forRenderLayer"))
    private me.jellysquid.mods.sodium.client.render.chunk.terrain.material.Material sodium_leaf_culling$solidLeaves(net.minecraft.client.renderer.RenderType layer,
            me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderContext context,
            me.jellysquid.mods.sodium.client.render.chunk.compile.ChunkBuildBuffers buffers) {
        if (LeafCulling.renderSolid(context.state(), context.world(), context.pos())) {
            return me.jellysquid.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials.SOLID;
        }
        return me.jellysquid.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials.forRenderLayer(layer);
    }
}
*///?}
