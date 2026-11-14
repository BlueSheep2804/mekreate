package dev.bluesheep.mekcre.blockentity

import dev.bluesheep.mekcre.MekCreLang
import dev.bluesheep.mekcre.MekCreMod
import mekanism.api.Action
import mekanism.api.chemical.ChemicalStack
import mekanism.api.chemical.IChemicalTank
import mekanism.api.chemical.IMekanismChemicalHandler
import mekanism.common.MekanismLang
import mekanism.common.util.text.TextUtils
import net.createmod.catnip.lang.LangBuilder
import net.minecraft.ChatFormatting
import net.minecraft.core.Direction
import net.minecraft.network.chat.Component

interface IChemicalCreateMachine : IMekanismChemicalHandler {
    val chemicalTank: IChemicalTank

    fun addTooltipChemicalInfo(tooltip: MutableList<Component>) {
        MekCreLang.INFO_CHEMICAL.forGoggles(tooltip, chemicalTank.stack.textComponent)
        LangBuilder(MekCreMod.MODID)
            .text(ChatFormatting.YELLOW, TextUtils.format(chemicalTank.stored))
            .text(ChatFormatting.GRAY, " / ")
            .add(
                MekanismLang.GENERIC_MB.translate(
                    TextUtils.format(chemicalTank.capacity)
                ).withStyle(ChatFormatting.DARK_GRAY)
            )
            .forGoggles(tooltip, 1)
        tooltip.add(Component.empty())
    }

    override fun getChemicalTanks(side: Direction?): List<IChemicalTank?> {
        return listOf(chemicalTank)
    }

    override fun onContentsChanged() {
        chemicalTank.onContentsChanged()
    }

    override fun insertChemical(stack: ChemicalStack, side: Direction?, action: Action): ChemicalStack {
        return stack
    }

    override fun insertChemical(stack: ChemicalStack, action: Action): ChemicalStack {
        return stack
    }

    override fun insertChemical(tank: Int, stack: ChemicalStack, action: Action): ChemicalStack {
        return stack
    }

    override fun insertChemical(tank: Int, stack: ChemicalStack, side: Direction?, action: Action): ChemicalStack {
        return stack
    }
}