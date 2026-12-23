package net.nikibropol.betterpalegarden.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.renderer.ShaderManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.Resource;
import net.nikibropol.betterpalegarden.BetterPaleGarden;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;

@Mixin(ShaderManager.class)
public class ShaderManagerMixin {
    // load game without Sodium Shader
    @ModifyExpressionValue(
            method = "prepare(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)Lnet/minecraft/client/renderer/ShaderManager$Configs;",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/packs/resources/ResourceManager;listResources(Ljava/lang/String;Ljava/util/function/Predicate;)Ljava/util/Map;"))
    private Map<Identifier, Resource> nbp$skipSodiumShader(Map<Identifier, Resource> files) {
        if (!FabricLoader.getInstance().isModLoaded("sodium")) {
            files.keySet().removeIf(id -> id.getNamespace().equals(BetterPaleGarden.MOD_ID));
        }
        return files;
    }
}
