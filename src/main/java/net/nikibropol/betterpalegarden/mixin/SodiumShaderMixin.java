package net.nikibropol.betterpalegarden.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.resources.Identifier;
import net.nikibropol.betterpalegarden.client.PaleFogClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(targets = "net.caffeinemc.mods.sodium.client.render.chunk.ShaderChunkRenderer")
public class SodiumShaderMixin {
    @WrapOperation(method = {"createShader", "createOITShader"},
            at = @At(value = "INVOKE",
                    target = "Lcom/mojang/renderpearl/api/pipeline/RenderPipeline$Builder;withFragmentShader(Lnet/minecraft/resources/Identifier;)Lcom/mojang/renderpearl/api/pipeline/RenderPipeline$Builder;"))
    private RenderPipeline.Builder nbp$fragment(RenderPipeline.Builder builder, Identifier original,
                                                Operation<RenderPipeline.Builder> op) {
        op.call(builder, Identifier.fromNamespaceAndPath("better-pale-garden", "blocks/block_layer_opaque"));
        return PaleFogClient.KEEP_ECHO ? builder.withShaderDefine("KEEP_ECHO") : builder;
    }
}
