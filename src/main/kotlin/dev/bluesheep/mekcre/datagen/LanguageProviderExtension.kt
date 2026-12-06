package dev.bluesheep.mekcre.datagen

import com.takenokoshi.mekaddonlib.registration.MachineRegistryObject
import mekanism.api.chemical.Chemical
import mekanism.api.text.ILangEntry
import net.neoforged.neoforge.common.data.LanguageProvider
import net.neoforged.neoforge.registries.DeferredHolder

object LanguageProviderExtension {
    fun LanguageProvider.addDescription(machine: MachineRegistryObject<*, *, *, *>, value: String) {
        add(machine.descriptionEntry.translationKey, value)
    }

    fun LanguageProvider.addContainer(machine: MachineRegistryObject<*, *, *, *>, value: String) {
        add(machine.id.toLanguageKey("container"), value)
    }

    fun LanguageProvider.add(key: ILangEntry, value: String) {
        add(key.translationKey, value)
    }

    fun LanguageProvider.addChemical(key: DeferredHolder<Chemical, out Chemical>, value: String) {
        add(key.id.toLanguageKey("chemical"), value)
    }
}