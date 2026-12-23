package net.nikibropol.betterpalegarden.mixin;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.ARGB;
import net.minecraft.world.attribute.EnvironmentAttributeSystem;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.level.Level;
import net.nikibropol.betterpalegarden.client.PaleFogClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnvironmentAttributeSystem.class)
public class EnvironmentAttributeSystemMixin {
    @Unique
    private static final int NBP_PALE_SKY = 0xFF7F8A7F;
    @Unique
    private static final int NBP_PALE_FOG = 0xFF817770;

    // for custom Pale Garden
    @Inject(method = "addDefaultLayers", at = @At(value = "INVOKE", shift = At.Shift.AFTER,
            target = "Lnet/minecraft/world/attribute/EnvironmentAttributeSystem;addBiomeLayer(Lnet/minecraft/world/attribute/EnvironmentAttributeSystem$Builder;Lnet/minecraft/core/HolderLookup;Lnet/minecraft/world/level/biome/BiomeManager;)V"))
    private static void nbp$paleColors(EnvironmentAttributeSystem.Builder builder, Level level, CallbackInfo ci) {
        if (!(level instanceof ClientLevel)) return;
        builder.addTimeBasedLayer(EnvironmentAttributes.SKY_COLOR, (sky, tickId) ->
                ARGB.srgbLerp(PaleFogClient.intensity(), sky, NBP_PALE_SKY));
        builder.addTimeBasedLayer(EnvironmentAttributes.FOG_COLOR, (fog, tickId) ->
                ARGB.srgbLerp(PaleFogClient.intensity(), fog, NBP_PALE_FOG));
    }
}
