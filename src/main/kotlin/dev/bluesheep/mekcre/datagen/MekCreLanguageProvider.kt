package dev.bluesheep.mekcre.datagen

import com.tterrag.registrate.providers.RegistrateLangProvider
import dev.bluesheep.mekcre.MekCreLang
import dev.bluesheep.mekcre.block.attribute.AttributeDescription
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.add
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.addChemical
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.addContainer
import dev.bluesheep.mekcre.datagen.LanguageProviderExtension.addDescription
import dev.bluesheep.mekcre.registry.MekCreChemicals
import dev.bluesheep.mekcre.registry.MekCreMachines

class MekCreLanguageProvider(val provider: RegistrateLangProvider) {
    init {
        provider.add(MekCreLang.ITEM_GROUP, "Mekanism x Create")

        MekCreMachines.REGISTRY.machines.forEach { machine ->
            provider.addBlock(machine.block, format(machine.id.path))
            provider.addContainer(machine, format(machine.id.path))
            val description = machine.blockType.get(AttributeDescription::class.java)?.value
            if (description != null) {
                provider.addDescription(machine, description)
            }
        }

        provider.addChemical(MekCreChemicals.ZINC_SLURRY, "Dirty Zinc Slurry")
        provider.addChemical(MekCreChemicals.ZINC_SLURRY.cleanSlurry, "Clean Zinc Slurry")

        provider.add(MekCreLang.INFUSER_HEADER, "Mechanical Infuser Info:")
        provider.add(MekCreLang.EXTRACTOR_HEADER, "Chemical Extractor Info:")
        provider.add(MekCreLang.INFO_CHEMICAL, "Chemical: %s")

        provider.add(MekCreLang.HEAT_LEVEL_IDLE, "Idle")
        provider.add(MekCreLang.HEAT_LEVEL_HEATED, "Heated")
        provider.add(MekCreLang.HEAT_LEVEL_SUPERHEATED, "Superheated")
        provider.add(MekCreLang.HEAT_LEVEL_CURRENT, "Current heat level: %s")
        provider.add(MekCreLang.HEAT_LEVEL_CONFIGURED, "Configured heat level: %s")

        provider.add(MekCreLang.ASSEMBLY_INFUSE_CHEMICAL, "Infuse %s")

        provider.add(MekCreLang.HEATER_CAPTURE_ERROR, "It won't fit...")
    }

    private fun format(name: String): String {
        return name.split("_")
            .map { it.replaceFirstChar(Char::uppercase) }
            .joinToString(" ") { it }
    }
}