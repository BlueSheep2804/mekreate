package dev.bluesheep.mekcre.config

import mekanism.common.config.BaseMekanismConfig
import mekanism.common.config.IConfigTranslation
import mekanism.common.config.value.CachedLongValue
import net.neoforged.fml.config.ModConfig
import net.neoforged.neoforge.common.ModConfigSpec

object StorageConfig : BaseMekanismConfig() {
    val builder = ModConfigSpec.Builder()

    override fun getFileName(): String = "machine-storage"
    override fun getTranslation(): String = "Storage Config"
    override fun getConfigSpec(): ModConfigSpec = builder.build()
    override fun getConfigType(): ModConfig.Type = ModConfig.Type.SERVER

    val mekanicalPress: CachedLongValue = defineMinOne(MekCreConfigTranslations.STORAGE_MEKANICAL_PRESS, "mekanicalPress", 20_000)
    val mekanicalMill: CachedLongValue = defineMinOne(MekCreConfigTranslations.STORAGE_MEKANICAL_MILL, "mekanicalMill", 20_000)
    val wheelCrusher: CachedLongValue = defineMinOne(MekCreConfigTranslations.STORAGE_WHEEL_CRUSHER, "wheelCrusher", 40_000)

    private fun defineMinOne(comment: IConfigTranslation, path: String, defaultValue: Long): CachedLongValue {
        return CachedLongValue.definedMin(this, builder, comment, path, defaultValue, 1)
    }
}