package net.nikibropol.betterpalegarden.mixin;

import net.minecraft.client.renderer.texture.CubemapTextureProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.nikibropol.betterpalegarden.client.ModPanorama;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(CubemapTextureProvider.class)
public class CubemapTextureProviderMixin {
    @ModifyVariable(method = "prepareState(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/texture/TextureContents;",
            at = @At("HEAD"), argsOnly = true)
    private Identifier nbp$panorama(Identifier original, ResourceManager resourceManager) {
        return original.equals(ModPanorama.VANILLA) ? ModPanorama.chooseExisting(original, resourceManager) : original;
    }
}
