package dev.bluesheep.mekcre.registry

import dev.bluesheep.mekcre.MekCreMod
import mekanism.api.chemical.Chemical
import mekanism.common.registration.impl.ChemicalDeferredRegister
import mekanism.common.registration.impl.SlurryRegistryObject

object MekCreChemicals {
    val REGISTRY = ChemicalDeferredRegister(MekCreMod.MODID)

    val ZINC_SLURRY: SlurryRegistryObject<Chemical, Chemical> = REGISTRY.registerSlurry("zinc") { it.tint(14483414) }
}