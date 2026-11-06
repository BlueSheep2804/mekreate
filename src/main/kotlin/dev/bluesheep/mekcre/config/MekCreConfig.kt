package dev.bluesheep.mekcre.config

import dev.bluesheep.mekcre.MekCreMod
import net.neoforged.fml.ModContainer

object MekCreConfig {
    val CONFIGS = listOf(StorageConfig, UsageConfig, KineticConfig)

    fun register(modContainer: ModContainer) {
        CONFIGS.forEach {
            modContainer.registerConfig(
                it.configType,
                it.configSpec,
                "${MekCreMod.MODID}/${it.fileName}.toml"
            )
        }
    }
}