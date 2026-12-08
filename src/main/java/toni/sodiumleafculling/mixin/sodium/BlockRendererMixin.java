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
//? if >=26.1 {
@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer.class, remap = false)
public abstract class BlockRendererMixin {
    @Redirect(method = "renderModel", remap = false, at = @At(value = "INVOKE", remap = false,
        target = "Lnet/minecraft/client/renderer/block/ModelBlockRenderer;forceOpaque(ZLnet/minecraft/world/level/block/state/BlockState;)Z"))
    private boolean sodium_leaf_culling$solidLeaves(boolean cutoutLeaves, BlockState state) {
        if (net.minecraft.client.renderer.block.ModelBlockRenderer.forceOpaque(cutoutLeaves, state)) return true;
        LeafContext context = (LeafContext) this;
        return LeafCulling.renderSolid(state, context.sodium_leaf_culling$view(), context.sodium_leaf_culling$pos());
    }
}
//?}
//? if >=1.21 <26.1 {
/*@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer.class, remap = false)
public abstract class BlockRendererMixin {
    @Redirect(method = "processQuad", remap = false, at = @At(value = "INVOKE", remap = false,
        target = "Lnet/caffeinemc/mods/sodium/client/render/chunk/terrain/material/DefaultMaterials;forRenderLayer"))
    private net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.Material sodium_leaf_culling$solidLeaves(net.minecraft.client.renderer.RenderType layer) {
        LeafContext context = (LeafContext) this;
        if (LeafCulling.renderSolid(context.sodium_leaf_culling$state(), context.sodium_leaf_culling$view(), context.sodium_leaf_culling$pos())) {
            return net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials.SOLID;
        }
        return net.caffeinemc.mods.sodium.client.render.chunk.terrain.material.DefaultMaterials.forRenderLayer(layer);
    }
}
*///?}
//? if fabric && <1.21 {
/*@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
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
*///?}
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
