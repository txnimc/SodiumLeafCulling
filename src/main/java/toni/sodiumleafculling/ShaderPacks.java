package toni.sodiumleafculling;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

/**
 * Asks Iris (or Oculus) whether a shader pack is on, by name: neither is a dependency. Called on chunk meshing threads;
 * Iris rebuilds the chunks when a pack is switched on or off, so the answer is never remembered.
 */
public final class ShaderPacks {
    private static final MethodHandle IN_USE = find();

    private ShaderPacks() {
    }

    private static MethodHandle find() {
        try {
            Class<?> api = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
            MethodHandles.Lookup lookup = MethodHandles.publicLookup();
            Object instance = lookup.findStatic(api, "getInstance", MethodType.methodType(api)).invoke();
            return lookup.findVirtual(api, "isShaderPackInUse", MethodType.methodType(boolean.class)).bindTo(instance);
        } catch (ClassNotFoundException e) {
            return null;
        } catch (Throwable e) {
            SodiumLeafCulling.LOG.warn("Could not ask Iris about shader packs", e);
            return null;
        }
    }

    public static boolean inUse() {
        if (IN_USE == null) return false;
        try {
            return (boolean) IN_USE.invokeExact();
        } catch (Throwable e) {
            return false;
        }
    }

    /**
     * Shader packs such as Complementary drop transparent pixels in the solid layer too, so a "solid" leaf still has
     * holes. Seen on Sodium 0.9 (26.x) and on Forge with Embeddium and Oculus; on 1.21.1 and Fabric 1.20.1 solid leaves
     * stay opaque with the same pack.
     */
    public static boolean cutHolesInSolidLeaves() {
        //? if >=26.1 {
        return inUse();
        //?}
        //? if forge {
        /*return inUse();
        *///?}
        //? if fabric && <1.21 {
        /*return false;
        *///?}
        //? if >=1.21 <26.1 {
        /*return false;
        *///?}
    }
}
