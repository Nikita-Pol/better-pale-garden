package net.nikibropol.betterpalegarden.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.CubemapTextureProvider;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.nikibropol.betterpalegarden.BetterPaleGarden;
import net.nikibropol.betterpalegarden.config.ModConfig;

public class ModPanorama {
    public static final Identifier VANILLA = Identifier.withDefaultNamespace("textures/gui/title/background/panorama");
    private static final Identifier PALE = Identifier.fromNamespaceAndPath(BetterPaleGarden.MOD_ID, "textures/gui/panorama/panorama");

    private static Identifier choose(Identifier original) {
        return ModConfig.get().paleGarden.modPanorama ? PALE : original;
    }

    // without all 6 images the game doesn't start, so the vanilla panorama is used
    public static Identifier chooseExisting(Identifier original, ResourceManager resourceManager) {
        Identifier chosen = choose(original);
        for (int side = 0; side < 6; side++) {
            if (resourceManager.getResource(chosen.withSuffix("_" + side + ".png")).isEmpty()) return original;
        }
        return chosen;
    }

    public static void reload() {
        TextureManager textures = Minecraft.getInstance().getTextureManager();
        textures.registerProvider(VANILLA, new CubemapTextureProvider());
        textures.getTexture(VANILLA); // load now, loading during rendering crashes the game
    }
}
