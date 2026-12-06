package dev.satherov.epitaphs.data.provider;

import dev.satherov.epitaphs.Epitaphs;
import dev.satherov.epitaphs.core.EPRegistry;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.renderer.block.model.Variant;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.data.PackOutput;

public class EPModelProvider extends ModelProvider {
    public EPModelProvider(PackOutput output) {
        super(output, Epitaphs.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        ResourceLocation model = ResourceLocation.fromNamespaceAndPath(Epitaphs.MOD_ID, "block/grave");
        blockModels.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(EPRegistry.GRAVE.get(),
                        BlockModelGenerators.variant(Variant.variant().with(
                                net.minecraft.client.renderer.block.model.VariantMutator.MODEL, model
                        )))
        );
    }
}
