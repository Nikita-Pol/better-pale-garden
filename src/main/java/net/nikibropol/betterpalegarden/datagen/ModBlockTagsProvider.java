package net.nikibropol.betterpalegarden.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.nikibropol.betterpalegarden.tags.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends FabricTagsProvider.BlockTagsProvider {

    public ModBlockTagsProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModTags.Blocks.PALE_FOG_SOURCES)
                .add(key(Blocks.PALE_OAK_LOG))
                .add(key(Blocks.PALE_OAK_WOOD))
                .add(key(Blocks.PALE_OAK_LEAVES))
                .add(key(Blocks.PALE_MOSS_BLOCK))
                .add(key(Blocks.PALE_MOSS_CARPET))
                .add(key(Blocks.PALE_HANGING_MOSS))
                .add(key(Blocks.OPEN_EYEBLOSSOM))
                .add(key(Blocks.CLOSED_EYEBLOSSOM))
                .add(key(Blocks.CREAKING_HEART));
    }

    private static ResourceKey<Block> key(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).orElseThrow();
    }
}
