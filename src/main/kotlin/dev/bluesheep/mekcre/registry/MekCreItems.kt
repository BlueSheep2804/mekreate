package dev.bluesheep.mekcre.registry

import com.simibubi.create.content.processing.sequenced.SequencedAssemblyItem
import com.simibubi.create.foundation.data.CreateRegistrate
import com.tterrag.registrate.builders.ItemBuilder
import com.tterrag.registrate.util.entry.ItemEntry
import dev.bluesheep.mekcre.LocationUtil
import dev.bluesheep.mekcre.MekCreMod.REGISTRATE
import net.minecraft.world.item.Item

object MekCreItems {
    val OSMIUM_SHEET: ItemEntry<Item> = simpleItem("osmium_sheet")
        .tag(LocationUtil.tagItemCommon("plates"))
        .tag(LocationUtil.tagItemCommon("plates/osmium"))
        .register()

    val ZINC_SHARD = resourceItem("zinc", "shard")
    val ZINC_CRYSTAL = resourceItem("zinc", "crystal")
    val ZINC_DUST = resourceItemCommon("zinc", "dust")
    val ZINC_DIRTY_DUST = resourceItem("zinc", "dirty_dust")
    val ZINC_CLUMP = resourceItem("zinc", "clump")

    val KINETIC_CONTROL_CIRCUIT: ItemEntry<Item> = simpleItem("kinetic_control_circuit")
        .tag(LocationUtil.tagItemCommon("circuits"))
        .tag(LocationUtil.tagItemCommon("circuits/kinetic"))
        .register()
    val CONTRAPTION_CONTROL_CIRCUIT: ItemEntry<Item> = simpleItem("contraption_control_circuit")
        .tag(LocationUtil.tagItemCommon("circuits"))
        .tag(LocationUtil.tagItemCommon("circuits/contraption"))
        .register()

    val INCOMPLETE_REFINED_OBSIDIAN_INGOT: ItemEntry<SequencedAssemblyItem> =
        sequencedIngredient("incomplete_refined_obsidian_ingot")
    val INCOMPLETE_REFINED_GLOWSTONE_INGOT: ItemEntry<SequencedAssemblyItem> =
        sequencedIngredient("incomplete_refined_glowstone_ingot")
    val INCOMPLETE_CONTRAPTION_CONTROL_CIRCUIT: ItemEntry<SequencedAssemblyItem> =
        sequencedIngredient("incomplete_contraption_control_circuit")
    val INCOMPLETE_REFINED_REDSTONE_INGOT: ItemEntry<SequencedAssemblyItem> =
        sequencedIngredient("incomplete_refined_redstone_ingot")

    private fun simpleItem(name: String): ItemBuilder<Item, CreateRegistrate> {
        return REGISTRATE.item(name, ::Item)
    }

    private fun resourceItem(material: String, type: String): ItemEntry<Item> {
        return simpleItem("${material}_$type")
            .tag(LocationUtil.tagItemMekanism("${type}s"))
            .tag(LocationUtil.tagItemCommon("${type}s/$material"))
            .register()
    }

    private fun resourceItemCommon(material: String, type: String): ItemEntry<Item> {
        return simpleItem("${material}_$type")
            .tag(LocationUtil.tagItemCommon("${type}s"))
            .tag(LocationUtil.tagItemCommon("${type}s/$material"))
            .register()
    }

    private fun sequencedIngredient(name: String): ItemEntry<SequencedAssemblyItem> {
        return REGISTRATE.item(name, ::SequencedAssemblyItem)
            .removeTab(MekCreCreativeTabs.TAB.key)
            .register()
    }

    fun register() {}
}