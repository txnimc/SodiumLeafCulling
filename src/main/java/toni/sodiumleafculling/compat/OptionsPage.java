package toni.sodiumleafculling.compat;

import net.minecraft.network.chat.Component;
import toni.sodiumleafculling.LeafCullingConfig;
import toni.sodiumleafculling.LeafCullingQuality;
import toni.sodiumleafculling.SodiumLeafCulling;
import toni.sodiumoptionsapi.api.options.OptionFlag;
import toni.sodiumoptionsapi.api.options.OptionImpact;
import toni.sodiumoptionsapi.api.options.SodiumOptions;

/**
 * The setting in Sodium's video settings, through Sodium Options API: the same code gives a page in official Sodium
 * (1.21.1 and up) and in Sodium 0.5 / Embeddium (1.20.1). Only loaded when Sodium Options API is installed
 * (SodiumLeafCullingClient reaches it by name).
 */
public final class OptionsPage {
    private OptionsPage() {
    }

    public static void register() {
        SodiumOptions.register(SodiumLeafCulling.MOD_ID, options -> options
            .setName("Leaf Culling")   // in Sodium's menu "Sodium" would be said twice
            .setNonTintedIcon(SodiumLeafCulling.id("icon.png"))
            .setColorTheme(0x97E060)   // the green of the mod's logo
            .addPage(options.createOptionPage(SodiumLeafCulling.id("leaves"))
                .setName(Component.translatable("sodiumleafculling.options.page"))
                .addOptionGroup(options.createOptionGroup(SodiumLeafCulling.id("culling"))
                    .addOption(options.createEnumOption(SodiumLeafCulling.id("quality"), LeafCullingQuality.class)
                        .setName(Component.translatable("sodiumleafculling.options.leaf_culling.name"))
                        .setTooltip(Component.translatable("sodiumleafculling.options.leaf_culling.tooltip"))
                        .setElementNameProvider(quality -> Component.translatable("options.leaf_culling." + quality.name().toLowerCase(java.util.Locale.ROOT)))
                        .setImpact(OptionImpact.MEDIUM)
                        .setFlags(OptionFlag.REQUIRES_RENDERER_RELOAD)
                        .setDefaultValue(LeafCullingConfig.DEFAULT)
                        .setBinding(LeafCullingConfig::setQuality, LeafCullingConfig::quality)
                        .setStorageHandler(LeafCullingConfig::save)))));
    }
}
