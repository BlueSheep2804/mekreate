package dev.bluesheep.mekcre.blockentity

import com.simibubi.create.content.kinetics.base.KineticBlockEntity
import com.simibubi.create.content.kinetics.belt.behaviour.DirectBeltInputBehaviour
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour
import com.simibubi.create.foundation.item.ItemHelper
import dev.bluesheep.mekcre.MekCreLang
import dev.bluesheep.mekcre.config.KineticConfig
import mekanism.api.Action
import mekanism.api.AutomationType
import mekanism.api.chemical.*
import mekanism.api.recipes.ItemStackToChemicalRecipe
import mekanism.common.capabilities.Capabilities
import mekanism.common.recipe.MekanismRecipeType
import net.createmod.catnip.math.VecHelper
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.HolderLookup
import net.minecraft.core.particles.ItemParticleOption
import net.minecraft.core.particles.ParticleTypes
import net.minecraft.nbt.CompoundTag
import net.minecraft.network.chat.Component
import net.minecraft.util.Mth
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.crafting.RecipeHolder
import net.minecraft.world.item.crafting.SingleRecipeInput
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.Vec3
import net.neoforged.neoforge.items.IItemHandler
import net.neoforged.neoforge.items.ItemStackHandler
import java.util.*
import kotlin.jvm.optionals.getOrNull
import kotlin.math.abs

class ChemicalExtractorBlockEntity(
    type: BlockEntityType<*>,
    pos: BlockPos,
    state: BlockState
) : KineticBlockEntity(
    type,
    pos,
    state
), IChemicalCreateMachine {
    companion object {
        fun itemCapabilityProvider(blockEntity: ChemicalExtractorBlockEntity, direction: Direction?): IItemHandler? {
            return blockEntity.inventory
        }

        fun chemicalCapabilityProvider(blockEntity: ChemicalExtractorBlockEntity, direction: Direction?): IChemicalHandler? {
            return blockEntity
        }
    }

    var processingTicks = -1
    val inventory = ItemStackHandler()
    override val chemicalTank: IChemicalTank = BasicChemicalTank.output(2000, this::setChanged)

    override fun addBehaviours(behaviours: MutableList<BlockEntityBehaviour>) {
        behaviours.add(DirectBeltInputBehaviour(this))
        super.addBehaviours(behaviours)
    }

    override fun write(compound: CompoundTag, registries: HolderLookup.Provider, clientPacket: Boolean) {
        compound.putInt("processing_ticks", processingTicks)
        compound.put("input_item", inventory.serializeNBT(registries))
        compound.put("output_chemical", chemicalTank.serializeNBT(registries))

        super.write(compound, registries, clientPacket)
    }

    override fun read(compound: CompoundTag, registries: HolderLookup.Provider, clientPacket: Boolean) {
        super.read(compound, registries, clientPacket)

        processingTicks = compound.getInt("processing_ticks")
        inventory.deserializeNBT(registries, compound.getCompound("input_item"))
        chemicalTank.setStackUnchecked(ChemicalStack.EMPTY)
        chemicalTank.deserializeNBT(registries, compound.getCompound("output_chemical"))
    }

    override fun invalidate() {
        super.invalidate()
        invalidateCapabilities()
    }

    override fun destroy() {
        super.destroy()
        ItemHelper.dropContents(level, worldPosition, inventory)
    }

    override fun calculateStressApplied(): Float {
        return KineticConfig.chemicalExtractor.get().toFloat()
    }

    override fun tick() {
        super.tick()

        if (getSpeed() != 0f) {
            if (canProcessRecipe()) {
                if (processingTicks < 0) {
                    processingTicks = 100
                }

                if (level?.isClientSide ?: false) {
                    spawnParticles()
                }

                processingTicks -= calculateProcessingSpeed()
                if (processingTicks < 0) {
                    process()
                }
            } else {
                processingTicks = -1
            }
        }

        if (!chemicalTank.isEmpty) {
            autoExtract()
        }

        sendData()
    }

    private fun spawnParticles() {
        val level = level ?: return
        val stackInSlot: ItemStack = inventory.getStackInSlot(0)
        if (stackInSlot.isEmpty) return

        val data = ItemParticleOption(ParticleTypes.ITEM, stackInSlot)
        val angle = level.random.nextFloat() * 360
        var offset = Vec3(0.0, 0.0, 0.5)
        offset = VecHelper.rotate(offset, angle.toDouble(), Direction.Axis.Y)
        var target = VecHelper.rotate(offset, (if (getSpeed() > 0) 25 else -25).toDouble(), Direction.Axis.Y)

        val center = offset.add(VecHelper.getCenterOf(worldPosition))
        target = VecHelper.offsetRandomly(target.subtract(offset), level.random, 1 / 128f)
        level.addParticle(data, center.x, center.y, center.z, target.x, target.y, target.z)
    }

    private fun process() {
        val recipe = getRecipe()
        if (recipe.isEmpty) return

        val output = recipe.get().value().getOutput(inventory.getStackInSlot(0))
        val simulate = chemicalTank.insert(output, Action.SIMULATE, AutomationType.INTERNAL)

        if (simulate.isEmpty) {
            chemicalTank.insert(output, Action.EXECUTE, AutomationType.INTERNAL)
            inventory.getStackInSlot(0).shrink(1)
        }
        setChanged()
    }

    override fun addToGoggleTooltip(tooltip: MutableList<Component>, isPlayerSneaking: Boolean): Boolean {
        MekCreLang.EXTRACTOR_HEADER.forGoggles(tooltip)
        addTooltipChemicalInfo(tooltip)

        val headerIndex = tooltip.size
        super.addToGoggleTooltip(tooltip, isPlayerSneaking)
        tooltip.removeAt(headerIndex)

        return true
    }

    private fun autoExtract() {
        val target = level?.getCapability(Capabilities.CHEMICAL.block, blockPos.below(), Direction.UP) ?: return

        val remaining = target.insertChemical(chemicalTank.stack, Action.EXECUTE)
        chemicalTank.stack = remaining
    }

    private fun calculateProcessingSpeed(): Int {
        return Mth.clamp(abs(speed / 16f).toInt(), 1, 512);
    }

    private fun getRecipe(): Optional<RecipeHolder<ItemStackToChemicalRecipe>> {
        val level = level ?: return Optional.empty()
        return level.recipeManager.getRecipeFor(
            MekanismRecipeType.CHEMICAL_CONVERSION.get(),
            SingleRecipeInput(inventory.getStackInSlot(0)),
            level
        )
    }

    private fun canProcessRecipe(): Boolean {
        val recipe = getRecipe().map(RecipeHolder<ItemStackToChemicalRecipe>::value).getOrNull() ?: return false
        if (chemicalTank.isEmpty) return true
        val output = recipe.getOutput(inventory.getStackInSlot(0))
        return chemicalTank.insert(output, Action.SIMULATE, AutomationType.INTERNAL).isEmpty
    }
}