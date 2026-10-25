package dev.bluesheep.mekcre.registry

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem
import com.simibubi.create.foundation.data.CreateRegistrate
import com.tterrag.registrate.util.entry.ItemEntry
import dev.bluesheep.mekcre.LocationUtil
import dev.bluesheep.mekcre.MekCreMod.REGISTRATE
import dev.bluesheep.mekcre.datagen.MekCreJapaneseLanguageProvider.Companion.addJPLang
import net.minecraft.world.item.Item

object MekCreItems {
    val OSMIUM_SHEET: ItemEntry<Item> = REGISTRATE.item(
        "osmium_sheet", ::Item
    )
        .transform(addJPLang<Item, CreateRegistrate>("オスミウムの板"))
        .tag(LocationUtil.tagItemCommon("plates"))
        .tag(LocationUtil.tagItemCommon("plates/osmium"))
        .register()

    val KINETIC_CONTROL_CIRCUIT: ItemEntry<Item> = REGISTRATE.item("kinetic_control_circuit", ::Item)
        .transform(addJPLang<Item, CreateRegistrate>("機巧制御回路"))
        .tag(LocationUtil.tagItemCommon("circuits"))
        .tag(LocationUtil.tagItemCommon("circuits/kinetic"))
        .register()
    val CONTRAPTION_CONTROL_CIRCUIT: ItemEntry<Item> = REGISTRATE.item("contraption_control_circuit", ::Item)
        .transform(addJPLang<Item, CreateRegistrate>("絡繰制御回路"))
        .tag(LocationUtil.tagItemCommon("circuits"))
        .tag(LocationUtil.tagItemCommon("circuits/contraption"))
        .register()

    val INCOMPLETE_REFINED_OBSIDIAN_INGOT: ItemEntry<SequencedAssemblyItem> =
        sequencedIngredient("incomplete_refined_obsidian_ingot", "未完成の精製黒曜石インゴット")
    val INCOMPLETE_REFINED_GLOWSTONE_INGOT: ItemEntry<SequencedAssemblyItem> =
        sequencedIngredient("incomplete_refined_glowstone_ingot", "未完成の精製グロウストーンインゴット")
    val INCOMPLETE_CONTRAPTION_CONTROL_CIRCUIT: ItemEntry<SequencedAssemblyItem> =
        sequencedIngredient("incomplete_contraption_control_circuit", "未完成の絡繰制御回路")

    private fun sequencedIngredient(name: String, jpTranslate: String): ItemEntry<SequencedAssemblyItem> {
        return REGISTRATE.item(name, ::SequencedAssemblyItem)
            .removeTab(MekCreCreativeTabs.TAB.key)
            .transform(addJPLang<SequencedAssemblyItem, CreateRegistrate>(jpTranslate))
            .register()
    }

    fun register() {}
}