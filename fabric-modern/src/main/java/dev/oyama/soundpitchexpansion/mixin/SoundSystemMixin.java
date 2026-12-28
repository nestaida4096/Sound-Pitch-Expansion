package dev.oyama.soundpitchexpansion.mixin;

import dev.oyama.soundpitchexpansion.PitchExpansionConfig;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundSystem.class)
abstract class SoundSystemMixin {
    @Inject(method = "getAdjustedPitch", at = @At("RETURN"), cancellable = true)
    private void soundpitchexpansion$removePitchClamp(SoundInstance sound, CallbackInfoReturnable<Float> cir) {
        if (!PitchExpansionConfig.isEnabled()) return;
        float pitch = sound.getPitch();
        if (PitchExpansionConfig.isUsablePitch(pitch)) cir.setReturnValue(pitch);
    }
}
