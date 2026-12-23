package net.nikibropol.betterpalegarden;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.extract.LevelExtractor;
import net.minecraft.world.InteractionResult;
import net.nikibropol.betterpalegarden.client.ModPanorama;
import net.nikibropol.betterpalegarden.client.PaleFogClient;
import net.nikibropol.betterpalegarden.client.PaleGrassTint;
import net.nikibropol.betterpalegarden.config.ModConfig;

public class BetterPaleGardenClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        AutoConfig.register(ModConfig.class, GsonConfigSerializer::new);
        AutoConfig.getConfigHolder(ModConfig.class).registerSaveListener((holder, config) -> {
            LevelExtractor extractor = Minecraft.getInstance().levelExtractor;
            extractor.allChanged(); // rebuild chunks for new grass color
            ModPanorama.reload();
            return InteractionResult.SUCCESS;
        });

        PaleFogClient.register();
        PaleGrassTint.register();
    }
}
