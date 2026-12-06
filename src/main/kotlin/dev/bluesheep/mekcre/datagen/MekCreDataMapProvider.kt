package dev.bluesheep.mekcre.datagen

import dev.bluesheep.mekcre.LocationUtil.tagItemCommon
import dev.bluesheep.mekcre.registry.MekCreChemicals
import mekanism.api.datamaps.chemical.ChemicalSolidTag
import mekanism.common.registries.MekanismDataMapTypes
import net.minecraft.core.HolderLookup
import net.minecraft.data.PackOutput
import net.neoforged.neoforge.common.data.DataMapProvider
import java.util.concurrent.CompletableFuture

class MekCreDataMapProvider(
    packOutput: PackOutput,
    lookupProvider: CompletableFuture<HolderLookup.Provider>
) : DataMapProvider(packOutput, lookupProvider) {
    override fun gather(provider: HolderLookup.Provider) {
        builder(MekanismDataMapTypes.INSTANCE.chemicalSolidTag())
            .add(MekCreChemicals.ZINC_SLURRY.cleanSlurry, ChemicalSolidTag(tagItemCommon("ores/zinc")), false)
            .build()
    }
}