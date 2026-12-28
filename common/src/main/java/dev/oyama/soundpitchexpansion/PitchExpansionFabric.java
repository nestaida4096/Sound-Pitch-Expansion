package dev.oyama.soundpitchexpansion;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public final class PitchExpansionFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        PitchExpansionConfig.initialize(FabricLoader.getInstance().getConfigDir());
    }
}
