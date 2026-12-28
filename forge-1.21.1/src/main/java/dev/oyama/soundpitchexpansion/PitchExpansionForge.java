package dev.oyama.soundpitchexpansion;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;

@Mod("sound_pitch_expansion")
public final class PitchExpansionForge {
    public PitchExpansionForge() {
        PitchExpansionConfig.initialize(FMLPaths.CONFIGDIR.get());
    }
}
