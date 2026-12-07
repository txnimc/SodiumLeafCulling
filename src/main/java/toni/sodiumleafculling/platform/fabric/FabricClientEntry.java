package toni.sodiumleafculling.platform.fabric;

//? fabric {
import toni.sodiumleafculling.SodiumLeafCullingClient;
import net.fabricmc.api.ClientModInitializer;

public final class FabricClientEntry implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SodiumLeafCullingClient.init();
    }
}
//?}
