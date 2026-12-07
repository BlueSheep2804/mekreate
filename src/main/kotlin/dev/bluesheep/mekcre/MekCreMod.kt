package dev.bluesheep.mekcre

import com.mojang.logging.LogUtils
import com.simibubi.create.AllBlockEntityTypes
import com.simibubi.create.api.boiler.BoilerHeater
import com.simibubi.create.foundation.data.CreateRegistrate
import dev.bluesheep.mekcre.blockentity.ChemicalExtractorBlockEntity
import dev.bluesheep.mekcre.blockentity.MechanicalInfuserBlockEntity
import dev.bluesheep.mekcre.config.MekCreConfig
import dev.bluesheep.mekcre.registry.*
import mekanism.common.capabilities.heat.ITileHeatHandler
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.fml.common.Mod
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent
import net.neoforged.neoforge.capabilities.Capabilities
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent
import org.slf4j.Logger
import thedarkcolour.kotlinforforge.neoforge.forge.LOADING_CONTEXT
import thedarkcolour.kotlinforforge.neoforge.forge.MOD_BUS
import mekanism.common.capabilities.Capabilities as MekanismCapabilities

@Mod(MekCreMod.MODID)
@EventBusSubscriber(modid = MekCreMod.MODID)
object MekCreMod {
    const val MODID: String = "mekcre"
    val LOGGER: Logger = LogUtils.getLogger()
    val REGISTRATE: CreateRegistrate = CreateRegistrate.create(MODID)
        .defaultCreativeTab(MekCreCreativeTabs.TAB.key)

    init {
        REGISTRATE.registerEventListeners(MOD_BUS)
        MekCreBlocks.register()
        MekCreBlockEntities.register()
        MekCreItems.register()

        MekCreRecipeTypes.REGISTRY.register(MOD_BUS)
        MekCreRecipeSerializers.REGISTRY.register(MOD_BUS)

        MekCreChemicals.REGISTRY.register(MOD_BUS)
        MekCreMekanismRecipeTypes.REGISTRY.register(MOD_BUS)
        MekCreMachines.REGISTRY.register(MOD_BUS)
        MekCreCreativeTabs.REGISTRY.register(MOD_BUS)
        MekCreAttachmentTypes.REGISTRY.register(MOD_BUS)

        MekCreConfig.register(LOADING_CONTEXT.activeContainer)
    }

    @SubscribeEvent
    fun commonSetup(event: FMLCommonSetupEvent) {
        event.enqueueWork {
            BoilerHeater.REGISTRY.register(MekCreMachines.MAGMA_CUBE_HEATER.block.get(), BoilerHeater.BLAZE_BURNER)
        }
    }

    @SubscribeEvent
    fun registerCapabilities(event: RegisterCapabilitiesEvent) {
        event.registerBlockEntity(
            MekanismCapabilities.CHEMICAL.block,
            MekCreBlockEntities.MECHANICAL_INFUSER.get(),
            MechanicalInfuserBlockEntity::capabilityProvider
        )

        event.registerBlockEntity(
            Capabilities.ItemHandler.BLOCK,
            MekCreBlockEntities.CHEMICAL_EXTRACTOR.get(),
            ChemicalExtractorBlockEntity::itemCapabilityProvider
        )
        event.registerBlockEntity(
            MekanismCapabilities.CHEMICAL.block,
            MekCreBlockEntities.CHEMICAL_EXTRACTOR.get(),
            ChemicalExtractorBlockEntity::chemicalCapabilityProvider
        )

        event.registerBlockEntity(
            MekanismCapabilities.HEAT,
            AllBlockEntityTypes.HEATER.get()
        ) { blockEntity, direction ->
            return@registerBlockEntity blockEntity as ITileHeatHandler
        }
    }
}
