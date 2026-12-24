package net.nikibropol.betterpalegarden.mixin;

import net.minecraft.client.renderer.SkyRenderer;
import net.nikibropol.betterpalegarden.client.PaleFogClient;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(SkyRenderer.class)
public class SkyRendererMixin {
    @ModifyVariable(method = "renderSkyDisc", at = @At("HEAD"), argsOnly = true)
    private Vector3fc nbp$greySky(Vector3fc skyColor) {
        float g = PaleFogClient.greyAmount();
        if (g <= 0f) return skyColor;

        float lum = skyColor.x() * 0.299f + skyColor.y() * 0.587f + skyColor.z() * 0.114f;
        return new Vector3f(skyColor).lerp(new Vector3f(lum), g);
    }
}
