package dev.bluesheep.mekcre.config

import mekanism.common.config.BaseMekanismConfig
import mekanism.common.config.IConfigTranslation
import mekanism.common.config.value.CachedDoubleValue
import net.neoforged.fml.config.ModConfig
import net.neoforged.neoforge.common.ModConfigSpec

object KineticConfig : BaseMekanismConfig() {
    val builder = ModConfigSpec.Builder()

    override fun getFileName(): String = "kinetic"
    override fun getTranslation(): String = "Kinetic Config"
    override fun getConfigSpec(): ModConfigSpec = builder.build()
    override fun getConfigType(): ModConfig.Type = ModConfig.Type.SERVER

    val mechanicalInfuser = definedMin(MekCreConfigTranslations.IMPACT_MECHANICAL_INFUSER, "mechanicalInfuser", 8.0)
    val chemicalExtractor = definedMin(MekCreConfigTranslations.IMPACT_CHEMICAL_EXTRACTOR, "chemicalExtractor", 8.0)

    private fun definedMin(comment: IConfigTranslation, path: String, default: Double): CachedDoubleValue {
        return CachedDoubleValue.wrap(
            this,
            comment.applyToBuilder(builder).defineInRange(
                path,
                default,
                0.0,
                Float.MAX_VALUE.toDouble()
            )
        )
    }
}