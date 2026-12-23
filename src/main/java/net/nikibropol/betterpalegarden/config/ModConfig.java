package net.nikibropol.betterpalegarden.config;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;
import net.fabricmc.loader.api.FabricLoader;

@Config(name = "better-pale-garden")
public class ModConfig implements ConfigData {

    @ConfigEntry.Category("pale_garden")
    @ConfigEntry.Gui.TransitiveObject
    public PaleGarden paleGarden = new PaleGarden();
    public static class PaleGarden {
        // Vanilla Plus has its own panoramas
        public boolean modPanorama = !FabricLoader.getInstance().isModLoaded("nbp-vanilla-plus");
        public boolean customGrassColor = true;

        public boolean customPaleGarden = true;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 1, max = 16)
        public int radius = 8;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 0, max = 16)
        public int scanDown = 4;
        @ConfigEntry.Gui.Tooltip
        @ConfigEntry.BoundedDiscrete(min = 0, max = 16)
        public int scanUp = 6;
        public int blocksForFullEffect = 480;
        @ConfigEntry.BoundedDiscrete(min = 8, max = 256)
        public int fogDistance = 28;
        @ConfigEntry.BoundedDiscrete(min = 8, max = 256)
        public int nightFogDistance = 20;

        public boolean nightGreyMode = true;
    }

    public static ModConfig get() {
        return AutoConfig.getConfigHolder(ModConfig.class).getConfig();
    }
}
