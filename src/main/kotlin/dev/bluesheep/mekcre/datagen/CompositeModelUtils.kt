package dev.bluesheep.mekcre.datagen

import com.tterrag.registrate.providers.DataGenContext
import com.tterrag.registrate.providers.RegistrateItemModelProvider
import dev.bluesheep.mekcre.LocationUtil.rl
import dev.engine_room.flywheel.lib.model.baked.PartialModel
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.Item
import net.neoforged.neoforge.client.model.generators.BlockModelBuilder
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder
import net.neoforged.neoforge.client.model.generators.ModelFile
import net.neoforged.neoforge.client.model.generators.loaders.CompositeModelBuilder
import net.neoforged.neoforge.common.data.ExistingFileHelper

object CompositeModelUtils {
    fun partialModel(context: DataGenContext<Item, out Item>, provider: RegistrateItemModelProvider, partial: PartialModel) {
        val blockModel = getTempItemModel(
            context.id.withPrefix("block/").withSuffix("/block"),
            provider.existingFileHelper
        )
        val partialModel = getTempItemModel(partial.modelLocation(), provider.existingFileHelper)

        provider.withExistingParent(context.id.path, "block/block")
            .customLoader(CompositeModelBuilder<*>::begin)
            .child("block", blockModel)
            .child("parts", partialModel)
    }

    fun getTempBlockModel(modelLocation: ResourceLocation, helper: ExistingFileHelper): BlockModelBuilder {
        return BlockModelBuilder(rl("temp/composite"), helper)
            .parent(ModelFile.ExistingModelFile(modelLocation, helper))
    }

    fun getTempItemModel(modelLocation: ResourceLocation, helper: ExistingFileHelper): ItemModelBuilder {
        return ItemModelBuilder(rl("temp/composite"), helper)
            .parent(ModelFile.ExistingModelFile(modelLocation, helper))
    }
}