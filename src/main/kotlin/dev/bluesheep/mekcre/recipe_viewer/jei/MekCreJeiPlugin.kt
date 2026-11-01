package dev.bluesheep.mekcre.recipe_viewer.jei

import com.simibubi.create.compat.jei.ConversionRecipe
import com.simibubi.create.compat.jei.category.MysteriousItemConversionCategory
import dev.bluesheep.mekcre.registry.MekCreMachines
import dev.bluesheep.mekcre.LocationUtil
import dev.bluesheep.mekcre.registry.MekCreBlocks
import dev.bluesheep.mekcre.registry.MekCreFactoryType
import dev.bluesheep.mekcre.registry.MekCreSemiFactoryType
import mekanism.api.recipes.MekanismRecipeTypes
import mekanism.client.recipe_viewer.type.RecipeViewerRecipeType
import mezz.jei.api.IModPlugin
import mezz.jei.api.JeiPlugin
import mezz.jei.api.registration.IRecipeCatalystRegistration
import mezz.jei.api.registration.IRecipeCategoryRegistration
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.ItemStack

@JeiPlugin
class MekCreJeiPlugin : IModPlugin {
    override fun getPluginUid(): ResourceLocation {
        return ResourceLocation.fromNamespaceAndPath("mekcre", "jei")
    }

    override fun registerCategories(registration: IRecipeCategoryRegistration) {
        MysteriousItemConversionCategory.RECIPES.let { recipes ->
            if (!recipes.any { it.value.getResultItem(null).`is`(MekCreMachines.MAGMA_CUBE_HEATER.asItem()) }) {
                recipes.add(
                    ConversionRecipe.create(
                        MekCreBlocks.EMPTY_HEATER.asStack(),
                        ItemStack(MekCreMachines.MAGMA_CUBE_HEATER.block)
                    )
                )
            }
        }
    }

    override fun registerRecipeCatalysts(registration: IRecipeCatalystRegistration) {
        registration.jeiHelpers.getRecipeType(RecipeViewerRecipeType.METALLURGIC_INFUSING.id)
            .ifPresent {
                registration.addRecipeCatalyst(MekCreBlocks.MECHANICAL_INFUSER, it)
            }
        registration.jeiHelpers.getRecipeType(RecipeViewerRecipeType.CHEMICAL_CONVERSION.id)
            .ifPresent {
                registration.addRecipeCatalyst(MekCreBlocks.CHEMICAL_EXTRACTOR, it)
            }

        registration.jeiHelpers.getRecipeType(LocationUtil.rlCreate("crushing"))
            .ifPresent {
                registration.addRecipeCatalyst(MekCreMachines.WHEEL_CRUSHER, it)
                registration.addRecipeCatalysts(it, *MekCreSemiFactoryType.WHEEL_CRUSHING.factories.map { it.value }.toTypedArray())
            }

        registration.jeiHelpers.getRecipeType(LocationUtil.rlCreate("pressing"))
            .ifPresent {
                registration.addRecipeCatalyst(MekCreMachines.MEKANICAL_PRESS, it)
                registration.addRecipeCatalysts(it, *MekCreFactoryType.PRESSING.factories.map { it.value }.toTypedArray())
            }

        registration.jeiHelpers.getRecipeType(LocationUtil.rlCreate("milling"))
            .ifPresent {
                registration.addRecipeCatalyst(MekCreMachines.MEKANICAL_MILL, it)
                registration.addRecipeCatalysts(it, *MekCreFactoryType.MILLING.factories.map { it.value }.toTypedArray())
            }
    }
}
