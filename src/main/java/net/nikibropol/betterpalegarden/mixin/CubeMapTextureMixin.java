package net.nikibropol.betterpalegarden.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.texture.CubeMapTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.nikibropol.betterpalegarden.client.ModPanorama;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(CubeMapTexture.class)
public class CubeMapTextureMixin {
    @ModifyExpressionValue(method = "loadContents", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/texture/CubeMapTexture;resourceId()Lnet/minecraft/resources/Identifier;"))
    private Identifier nbp$panorama(Identifier original, ResourceManager resourceManager) {
        return original.equals(ModPanorama.VANILLA) ? ModPanorama.chooseExisting(original, resourceManager) : original;
    }
}
