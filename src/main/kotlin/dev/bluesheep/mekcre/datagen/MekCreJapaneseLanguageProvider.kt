package dev.bluesheep.mekcre.datagen

import com.takenokoshi.mekaddonlib.registration.MachineRegistryObject
import com.tterrag.registrate.builders.BlockBuilder
import com.tterrag.registrate.builders.ItemBuilder
import dev.bluesheep.mekcre.MekCreLang
import dev.bluesheep.mekcre.MekCreMod
import dev.bluesheep.mekcre.block.attribute.AttributeDescription
import dev.bluesheep.mekcre.block.attribute.AttributeFactory
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.add
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.addContainer
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.addDescription
import dev.bluesheep.mekcre.registry.MekCreFactoryType
import dev.bluesheep.mekcre.registry.MekCreMachines
import dev.bluesheep.mekcre.registry.MekCreSemiFactoryType
import fr.iglee42.evolvedmekanism.tiers.EMFactoryTier
import mekanism.common.block.attribute.AttributeTier
import mekanism.common.tier.FactoryTier
import net.minecraft.core.registries.Registries
import net.minecraft.data.PackOutput
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Block
import net.neoforged.neoforge.common.data.LanguageProvider

class MekCreJapaneseLanguageProvider(output: PackOutput) : LanguageProvider(output, MekCreMod.MODID, "ja_jp") {
    companion object {
        const val UNKNOWN = "不明"
        const val FACTORY = "ファクトリー"
        val TIER = mapOf(
            FactoryTier.BASIC to "基本",
            FactoryTier.ADVANCED to "発展",
            FactoryTier.ELITE to "精鋭",
            FactoryTier.ULTIMATE to "究極",
            EMFactoryTier.OVERCLOCKED to "超速",
            EMFactoryTier.QUANTUM to "量子",
            EMFactoryTier.DENSE to "高密",
            EMFactoryTier.MULTIVERSAL to "多元",
            EMFactoryTier.CREATIVE to "クリエイティブ"
        )
        val FACTORIES = mapOf(
            MekCreFactoryType.PRESSING to "圧延",
            MekCreFactoryType.MILLING to "製粉",
            MekCreSemiFactoryType.WHEEL_CRUSHING to "破砕"
        )
        val MACHINE = mapOf<MachineRegistryObject<*, *, *, *>, String>(
            MekCreMachines.MEKANICAL_PRESS to "機巧圧延機",
            MekCreMachines.MEKANICAL_MILL to "回転式製粉機",
            MekCreMachines.WHEEL_CRUSHER to "機巧破砕機",
            MekCreMachines.MAGMA_CUBE_HEATER to "マグマキューブヒーター"
        )

        private val REGISTRATE_ENTRIES = mutableMapOf<() -> String, String>()

        fun <I : Item, P> addJPLang(translate: String): (ItemBuilder<I, P>) -> ItemBuilder<I, P> {
            return {
                REGISTRATE_ENTRIES[{ it.get().value().descriptionId }] = translate
                it
            }
        }

        fun <B : Block, P> addJPLangBlock(translate: String): (BlockBuilder<B, P>) -> BlockBuilder<B, P> {
            return {
                REGISTRATE_ENTRIES[{ it.get().value().descriptionId }] = translate
                it
            }
        }
    }

    override fun addTranslations() {
        add(MekCreLang.ITEM_GROUP, "Mekanism x Create")

        MekCreMachines.REGISTRY.machines.forEach { machine ->
            val name = MACHINE.getOrElse(machine) {
                val type = machine.blockType.get(AttributeFactory::class.java)?.type
                val factoryName = FACTORIES[type] ?: return@getOrElse UNKNOWN
                val tier = TIER[machine.blockType.get(AttributeTier::class.java)?.tier] ?: UNKNOWN
                "$tier$factoryName$FACTORY"
            }
            addBlock(machine.block, name)
            addContainer(machine, name)
            val description = machine.blockType.get(AttributeDescription::class.java)?.valueJP
            if (description != null) {
                addDescription(machine, description)
            }
        }

        REGISTRATE_ENTRIES.forEach { (descriptionId, translate) ->
            add(descriptionId, translate)
        }

        add(MekCreLang.INFUSER_INFO, "メカニカルインフューザーの情報:")
        add(MekCreLang.INFUSER_INFO_CHEMICAL, "化学物質: %s")

        add(MekCreLang.HEAT_LEVEL_IDLE, "待機中")
        add(MekCreLang.HEAT_LEVEL_HEATED, "加熱")
        add(MekCreLang.HEAT_LEVEL_SUPERHEATED, "超加熱")
        add(MekCreLang.HEAT_LEVEL_CURRENT, "現在の熱レベル: %s")
        add(MekCreLang.HEAT_LEVEL_CONFIGURED, "設定中の熱レベル: %s")

        add(MekCreLang.ASSEMBLY_INFUSE_CHEMICAL, "%sを注入")

        add(MekCreLang.HEATER_CAPTURE_ERROR, "入りきらない...")
    }
}