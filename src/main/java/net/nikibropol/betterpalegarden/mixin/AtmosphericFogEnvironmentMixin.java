package net.nikibropol.betterpalegarden.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import net.minecraft.util.Mth;
import net.nikibropol.betterpalegarden.client.PaleFogClient;
import net.nikibropol.betterpalegarden.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AtmosphericFogEnvironment.class)
public class AtmosphericFogEnvironmentMixin {

    @Inject(method = "setupFog", at = @At("TAIL"))
    private void nbp$paleFog(FogData fog, Camera camera, ClientLevel level,
                             float renderDistance, DeltaTracker deltaTracker, CallbackInfo ci) {
        float k = PaleFogClient.intensity();
        if (k <= 0.001F) return;

        ModConfig.PaleGarden config = ModConfig.get().paleGarden;
        float distance = Mth.lerp(PaleFogClient.night(), config.fogDistance, Math.min(config.fogDistance, config.nightFogDistance));
        fog.environmentalEnd = Mth.lerp(k, fog.environmentalEnd, Math.min(fog.environmentalEnd, distance));
        // the sky is only 16 blocks above the camera, so its fog must be closer
        fog.skyEnd = Mth.lerp(k, fog.skyEnd, Math.min(fog.skyEnd, distance / 3f));
        fog.cloudEnd = Mth.lerp(k, fog.cloudEnd, Math.min(fog.cloudEnd, distance));
    }
}
