package toni.sodiumleafculling.mixin.sodium;

//? if >=1.21 <26.1 {
/*import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import toni.sodiumleafculling.LeafContext;

/^* Sodium 0.8 (1.21.1): lets BlockRendererMixin read the block being meshed from its parent class. ^/
@dev.kikugie.fletching_table.mixin.MixinIgnore // added by the mixin plugin, not by the generated list
@Mixin(value = net.caffeinemc.mods.sodium.client.render.frapi.render.AbstractBlockRenderContext.class, remap = false)
public abstract class RenderContextMixin implements LeafContext {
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
}
*///?}
