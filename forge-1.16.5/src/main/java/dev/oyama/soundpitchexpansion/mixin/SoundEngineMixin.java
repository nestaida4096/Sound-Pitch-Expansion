package dev.oyama.soundpitchexpansion.mixin;

import dev.oyama.soundpitchexpansion.PitchExpansionConfig;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.SoundEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SoundEngine.class)
abstract class SoundEngineMixin {
    @Inject(method = "calculatePitch", at = @At("RETURN"), cancellable = true)
    private void soundpitchexpansion$removePitchClamp(ISound sound, CallbackInfoReturnable<Float> cir) {
        if (!PitchExpansionConfig.isEnabled()) return;
        float pitch = sound.getPitch();
        if (PitchExpansionConfig.isUsablePitch(pitch)) cir.setReturnValue(pitch);
    }
}
