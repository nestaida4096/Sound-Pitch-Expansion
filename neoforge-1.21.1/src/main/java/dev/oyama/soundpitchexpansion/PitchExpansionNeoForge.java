package dev.oyama.soundpitchexpansion;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;

@Mod("sound_pitch_expansion")
public final class PitchExpansionNeoForge {
    public PitchExpansionNeoForge() {
        PitchExpansionConfig.initialize(FMLPaths.CONFIGDIR.get());
    }
}
