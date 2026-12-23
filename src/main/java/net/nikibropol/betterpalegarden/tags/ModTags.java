package net.nikibropol.betterpalegarden.tags;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.nikibropol.betterpalegarden.BetterPaleGarden;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> PALE_FOG_SOURCES = createTag("pale_fog_sources");

        private static TagKey<Block> createTag(String name) {
            return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(BetterPaleGarden.MOD_ID, name));
        }
    }
}
