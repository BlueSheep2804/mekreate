package dev.bluesheep.mekcre.ponder

import dev.bluesheep.mekcre.LocationUtil.rl
import dev.bluesheep.mekcre.MekCreMod
import dev.bluesheep.mekcre.registry.MekCreBlocks
import dev.bluesheep.mekcre.registry.MekCreMachines
import net.createmod.ponder.api.registration.PonderPlugin
import net.createmod.ponder.api.registration.PonderSceneRegistrationHelper
import net.createmod.ponder.api.registration.PonderTagRegistrationHelper
import net.minecraft.resources.ResourceLocation

class MekCrePonderPlugin : PonderPlugin {
    companion object {
        val MAIN = rl("main")
    }

    override fun getModId(): String {
        return MekCreMod.MODID
    }

    override fun registerScenes(helper: PonderSceneRegistrationHelper<ResourceLocation?>) {
        helper.addStoryBoard(
            MekCreBlocks.MECHANICAL_INFUSER.id,
            "mechanical_infuser",
            MekCrePonderScenes::mechanicalInfuser
        )
        helper.addStoryBoard(
            MekCreBlocks.CHEMICAL_EXTRACTOR.id,
            "chemical_extractor",
            MekCrePonderScenes::chemicalExtractor
        )
    }

    override fun registerTags(helper: PonderTagRegistrationHelper<ResourceLocation?>) {
        helper.registerTag(MAIN)
            .addToIndex()
            .title(MekCrePonderLang.TAG_TITLE)
            .item(MekCreBlocks.MECHANICAL_INFUSER, true, false)
            .description(MekCrePonderLang.TAG_DESCRIPTION)
            .register()

        helper.addToTag(MAIN)
            .add(MekCreBlocks.MECHANICAL_INFUSER.id)
            .add(MekCreBlocks.CHEMICAL_EXTRACTOR.id)
            .add(MekCreMachines.MAGMA_CUBE_HEATER.id)
    }
}