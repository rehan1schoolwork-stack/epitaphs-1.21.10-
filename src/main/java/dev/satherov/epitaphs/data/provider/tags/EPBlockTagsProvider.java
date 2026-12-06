package dev.satherov.epitaphs.data.provider.tags;

import dev.satherov.epitaphs.Epitaphs;
import dev.satherov.epitaphs.core.EPRegistry;

import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.data.PackOutput;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;


import java.util.concurrent.CompletableFuture;

public class EPBlockTagsProvider extends BlockTagsProvider {
    
    public EPBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup, @Nullable ExistingFileHelper fileHelper) {
        super(output, lookup, Epitaphs.MOD_ID, fileHelper);
    }
    
    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        TagKey<Block> ftbInteractWhitelist = TagKey.create(
                Registries.BLOCK,
                ResourceLocation.fromNamespaceAndPath("ftbchunks", "interact_whitelist")
        );
        this.tag(ftbInteractWhitelist).add(EPRegistry.GRAVE.get());
        
        this.tag(Tags.Blocks.RELOCATION_NOT_SUPPORTED)
                .add(EPRegistry.GRAVE.get());
    }
}
