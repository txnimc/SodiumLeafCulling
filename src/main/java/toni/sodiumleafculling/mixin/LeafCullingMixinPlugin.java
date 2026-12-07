package toni.sodiumleafculling.mixin;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/**
 * Adds the Sodium mixins for this target's Sodium (or Embeddium), and none at all when the renderer is not there or
 * when Xenon is installed: Xenon is an Embeddium fork with its own leaf culling, so this mod switches itself off.
 * Runs before the game's classes may be loaded: nothing here may touch a Minecraft class or one of ours that does.
 */
public final class LeafCullingMixinPlugin implements IMixinConfigPlugin {
    private static final org.slf4j.Logger LOG = org.slf4j.LoggerFactory.getLogger("Sodium Leaf Culling");
    /** The Sodium mixins of this mod were added (false with Xenon, or without Sodium). */
    public static volatile boolean active;

    private static boolean present(String className) {
        return LeafCullingMixinPlugin.class.getClassLoader().getResource(className.replace('.', '/') + ".class") != null;
    }

    private static boolean xenon() {
        //? forge {
        /*try {
            return net.minecraftforge.fml.loading.LoadingModList.get().getModFileById("xenon") != null;
        } catch (RuntimeException | LinkageError e) {
            return false;
        }
        *///?} else {
        return false;
        //?}
    }

    @Override
    public List<String> getMixins() {
        List<String> mixins = new ArrayList<>();
        //? if >=1.21 {
        String renderer = "net.caffeinemc.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer";
        //?} else {
        /*String renderer = "me.jellysquid.mods.sodium.client.render.chunk.compile.pipeline.BlockRenderer";
        *///?}
        if (xenon()) {
            LOG.info("Xenon is installed and culls leaves itself: Sodium Leaf Culling is switched off");
            return mixins;
        }
        if (!present(renderer)) {
            LOG.info("Sodium's block renderer was not found: Sodium Leaf Culling is switched off");
            return mixins;
        }
        mixins.add("sodium.OcclusionMixin");
        mixins.add("sodium.BlockRendererMixin");
        //? if >=1.21 <26.1 {
        /*mixins.add("sodium.RenderContextMixin");
        *///?}
        active = true;
        return mixins;
    }

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
