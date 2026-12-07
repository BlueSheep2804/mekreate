package dev.bluesheep.mekcre.datagen

import com.takenokoshi.mekaddonlib.registration.MachineRegistryObject
import com.tterrag.registrate.util.entry.BlockEntry
import com.tterrag.registrate.util.entry.ItemEntry
import dev.bluesheep.mekcre.MekCreLang
import dev.bluesheep.mekcre.MekCreMod
import dev.bluesheep.mekcre.block.attribute.AttributeDescription
import dev.bluesheep.mekcre.block.attribute.AttributeFactory
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.add
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.addChemical
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.addContainer
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.addDescription
import dev.bluesheep.mekcre.ponder.MekCrePonderLang
import dev.bluesheep.mekcre.registry.MekCreBlocks
import dev.bluesheep.mekcre.registry.MekCreChemicals
import dev.bluesheep.mekcre.registry.MekCreFactoryType
import dev.bluesheep.mekcre.registry.MekCreItems
import dev.bluesheep.mekcre.registry.MekCreMachines
import dev.bluesheep.mekcre.registry.MekCreSemiFactoryType
import fr.iglee42.evolvedmekanism.tiers.EMFactoryTier
import mekanism.common.block.attribute.AttributeTier
import mekanism.common.tier.FactoryTier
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
        val BLOCK = mapOf(
            MekCreBlocks.MECHANICAL_INFUSER to "メカニカルインフューザー",
            MekCreBlocks.CHEMICAL_EXTRACTOR to "ガス抽出機",
            MekCreBlocks.OSMIUM_CASING to "オスミウムケーシング",
            MekCreBlocks.EMPTY_HEATER to "空のヒーター"
        ).mapKeys(::descriptionIdBlock)
        val ITEM = mapOf(
            MekCreItems.OSMIUM_SHEET to "オスミウムの板",
            MekCreItems.KINETIC_CONTROL_CIRCUIT to "機巧制御回路",
            MekCreItems.CONTRAPTION_CONTROL_CIRCUIT to "絡繰制御回路",
            MekCreItems.ZINC_CRYSTAL to "亜鉛の結晶",
            MekCreItems.ZINC_SHARD to "亜鉛の欠片",
            MekCreItems.ZINC_CLUMP to "亜鉛の凝塊",
            MekCreItems.ZINC_DIRTY_DUST to "汚れた亜鉛の粉",
            MekCreItems.ZINC_DUST to "亜鉛の粉",
            MekCreItems.INCOMPLETE_REFINED_OBSIDIAN_INGOT to "未完成の精製黒曜石インゴット",
            MekCreItems.INCOMPLETE_REFINED_GLOWSTONE_INGOT to "未完成の精製グロウストーンインゴット",
            MekCreItems.INCOMPLETE_CONTRAPTION_CONTROL_CIRCUIT to "未完成の絡繰制御回路",
            MekCreItems.INCOMPLETE_REFINED_REDSTONE_INGOT to "未完成の精製レッドストーンインゴット"
        ).mapKeys(::descriptionIdItem)

        private fun descriptionIdBlock(entry: Map.Entry<BlockEntry<out Block>, String>): String {
            return entry.key.get().descriptionId
        }

        private fun descriptionIdItem(entry: Map.Entry<ItemEntry<out Item>, String>): String {
            return entry.key.get().descriptionId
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

        BLOCK.forEach(::add)
        ITEM.forEach(::add)

        addChemical(MekCreChemicals.ZINC_SLURRY, "汚れた亜鉛の懸濁液")
        addChemical(MekCreChemicals.ZINC_SLURRY.cleanSlurry, "純粋な亜鉛の懸濁液")

        add(MekCreLang.INFUSER_HEADER, "メカニカルインフューザーの情報:")
        add(MekCreLang.EXTRACTOR_HEADER, "ガス抽出機の情報:")
        add(MekCreLang.INFO_CHEMICAL, "化学物質: %s")

        add(MekCreLang.HEAT_LEVEL_IDLE, "待機中")
        add(MekCreLang.HEAT_LEVEL_HEATED, "加熱")
        add(MekCreLang.HEAT_LEVEL_SUPERHEATED, "超加熱")
        add(MekCreLang.HEAT_LEVEL_CURRENT, "現在の熱レベル: %s")
        add(MekCreLang.HEAT_LEVEL_CONFIGURED, "設定中の熱レベル: %s")

        add(MekCreLang.ASSEMBLY_INFUSE_CHEMICAL, "%sを注入")

        add(MekCreLang.HEATER_CAPTURE_ERROR, "入りきらない...")

        MekCrePonderLang.otherJP.forEach(::add)
        MekCrePonderLang.entries.forEach { entry ->
            add("${entry.base}.header", entry.headerJP)
            entry.mapJP.forEach(::add)
        }
    }
}