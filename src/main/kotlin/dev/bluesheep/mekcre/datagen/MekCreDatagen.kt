package dev.bluesheep.mekcre.datagen

import com.tterrag.registrate.providers.ProviderType
import dev.bluesheep.mekcre.MekCreMod
import dev.bluesheep.mekcre.MekCreMod.REGISTRATE
import dev.bluesheep.mekcre.ponder.MekCrePonderPlugin
import net.createmod.ponder.foundation.PonderIndex
import net.neoforged.bus.api.EventPriority
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.fml.common.EventBusSubscriber
import net.neoforged.neoforge.data.event.GatherDataEvent

@EventBusSubscriber(modid = MekCreMod.MODID)
object MekCreDatagen {
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    fun gatherDataHighest(event: GatherDataEvent) {
        REGISTRATE.addDataGenerator(ProviderType.BLOCK_TAGS, ::MekCreBlockTagsProvider)
        REGISTRATE.addDataGenerator(ProviderType.LANG, ::MekCreLanguageProvider)
        REGISTRATE.addDataGenerator(ProviderType.LANG) { provider ->
            PonderIndex.addPlugin(MekCrePonderPlugin())

            PonderIndex.getLangAccess().provideLang(MekCreMod.MODID, provider::add)
        }
    }

    @SubscribeEvent
    fun gatherData(event: GatherDataEvent) {
        val packOutput = event.generator.packOutput
        event.addProvider(MekCreLootTableProvider(packOutput, event.lookupProvider))
        event.addProvider(MekCreRecipeProvider(packOutput, event.lookupProvider))
        event.addProvider(MekCreDataMapProvider(packOutput, event.lookupProvider))

        event.addProvider(MekCreBlockModelProvider(packOutput, event.existingFileHelper))
        event.addProvider(MekCreItemModelProvider(packOutput, event.existingFileHelper))
        event.addProvider(MekCreJapaneseLanguageProvider(packOutput))
    }
}