package dev.bluesheep.mekcre.config

import dev.bluesheep.mekcre.LocationUtil.rl
import mekanism.common.config.IConfigTranslation
import mekanism.common.config.TranslationPreset
import net.minecraft.Util

enum class MekCreConfigTranslations(path: String, val title: String, val tooltip: String) : IConfigTranslation {
    USAGE_MEKANICAL_PRESS(TranslationPreset.ENERGY_USAGE, "Mekanical Press"),
    USAGE_MEKANICAL_MILL(TranslationPreset.ENERGY_USAGE, "Mekanical Mill"),
    USAGE_WHEEL_CRUSHER(TranslationPreset.ENERGY_USAGE, "Wheel Crusher"),
    STORAGE_MEKANICAL_PRESS(TranslationPreset.ENERGY_STORAGE, "Mekanical Press"),
    STORAGE_MEKANICAL_MILL(TranslationPreset.ENERGY_STORAGE, "Mekanical Mill"),
    STORAGE_WHEEL_CRUSHER(TranslationPreset.ENERGY_STORAGE, "Wheel Crusher"),
    IMPACT_MECHANICAL_INFUSER(MekCreTranslationPreset.IMPACT, "Mechanical Infuser"),
    IMPACT_CHEMICAL_EXTRACTOR(MekCreTranslationPreset.IMPACT, "Chemical Extractor"),;

    constructor(preset: TranslationPreset, type: String) : this(
        preset.path(type), preset.title(type), preset.tooltip(type)
    )

    constructor(preset: MekCreTranslationPreset, type: String) : this(
        preset.path(type), preset.title(type), preset.tooltip(type)
    )

    private val key = Util.makeDescriptionId("configuration", rl(path))

    override fun title(): String = title
    override fun tooltip(): String = tooltip
    override fun getTranslationKey(): String = key
}