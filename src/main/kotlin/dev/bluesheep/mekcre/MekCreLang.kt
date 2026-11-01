package dev.bluesheep.mekcre

import mekanism.api.text.ILangEntry
import net.minecraft.network.chat.Component

enum class MekCreLang(private val translationKey: String) : ILangEntry {
    ITEM_GROUP("itemGroup.${MekCreMod.MODID}"),
    HEAT_LEVEL_IDLE("gui", "heat_level.idle"),
    HEAT_LEVEL_HEATED("gui", "heat_level.heated"),
    HEAT_LEVEL_SUPERHEATED("gui", "heat_level.superheated"),
    HEAT_LEVEL_CURRENT("gui", "heat_level.current"),
    HEAT_LEVEL_CONFIGURED("gui", "heat_level.configured"),
    INFUSER_HEADER("gui", "goggles.infuser.header"),
    EXTRACTOR_HEADER("gui", "goggles.extractor.header"),
    INFO_CHEMICAL("gui", "goggles.chemical"),
    ASSEMBLY_INFUSE_CHEMICAL("recipe", "assembly.infuse_chemical"),
    HEATER_CAPTURE_ERROR("block", "empty_heater.capture_error"),;

    constructor(type: String, path: String) : this("$type.${MekCreMod.MODID}.$path")

    override fun getTranslationKey(): String {
        return translationKey
    }

    fun forGoggles(tooltip: MutableList<in Component>, vararg args: Any) {
        forGoggles(tooltip, 0, *args)
    }

    fun forGoggles(tooltip: MutableList<in Component>, indents: Int, vararg args: Any) {
        tooltip.add(
            Component.literal(" ".repeat(4 + indents))
                .append(this.translate(*args))
        )
    }
}