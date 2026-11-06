package dev.bluesheep.mekcre.config

import mekanism.common.config.BaseMekanismConfig
import mekanism.common.config.IConfigTranslation
import mekanism.common.config.value.CachedLongValue
import net.neoforged.fml.config.ModConfig
import net.neoforged.neoforge.common.ModConfigSpec

object UsageConfig : BaseMekanismConfig() {
    val builder = ModConfigSpec.Builder()

    override fun getFileName(): String = "machine-usage"
    override fun getTranslation(): String = "Usage Config"
    override fun getConfigSpec(): ModConfigSpec = builder.build()
    override fun getConfigType(): ModConfig.Type = ModConfig.Type.SERVER

    val mekanicalPress: CachedLongValue = define(MekCreConfigTranslations.USAGE_MEKANICAL_PRESS, "mekanicalPress", 50)
    val mekanicalMill: CachedLongValue = define(MekCreConfigTranslations.USAGE_MEKANICAL_MILL, "mekanicalMill", 50)
    val wheelCrusher: CachedLongValue = define(MekCreConfigTranslations.USAGE_WHEEL_CRUSHER, "wheelCrusher", 100)

    private fun define(comment: IConfigTranslation, path: String, defaultValue: Long): CachedLongValue {
        return CachedLongValue.definePositive(this, builder, comment, path, defaultValue)
    }
}