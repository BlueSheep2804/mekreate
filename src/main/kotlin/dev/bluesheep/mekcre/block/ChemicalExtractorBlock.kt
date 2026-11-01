package dev.bluesheep.mekcre.block

import com.simibubi.create.content.kinetics.base.KineticBlock
import com.simibubi.create.content.kinetics.simpleRelays.ICogWheel
import com.simibubi.create.foundation.block.IBE
import dev.bluesheep.mekcre.blockentity.ChemicalExtractorBlockEntity
import dev.bluesheep.mekcre.registry.MekCreBlockEntities
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.entity.Entity
import net.minecraft.world.entity.item.ItemEntity
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.phys.shapes.CollisionContext
import net.minecraft.world.phys.shapes.Shapes
import net.minecraft.world.phys.shapes.VoxelShape
import net.neoforged.neoforge.capabilities.Capabilities

class ChemicalExtractorBlock(properties: Properties) : KineticBlock(properties), IBE<ChemicalExtractorBlockEntity>, ICogWheel {
    companion object {
        val SHAPE: VoxelShape = Shapes.or(
            box(0.0, 0.0, 0.0, 16.0, 6.0, 16.0),
            box(2.0, 6.0, 2.0, 14.0, 16.0, 14.0),
        )
    }

    override fun getShape(state: BlockState, level: BlockGetter, pos: BlockPos, context: CollisionContext): VoxelShape {
        return SHAPE
    }

    override fun updateEntityAfterFallOn(level: BlockGetter, entity: Entity) {
        super.updateEntityAfterFallOn(level, entity)

        if (entity.level().isClientSide) return
        if (entity !is ItemEntity) return
        if (!entity.isAlive) return

        val extractor = getBlockEntity(level, entity.blockPosition())
            ?: getBlockEntity(level, entity.blockPosition().below())
            ?: return

        extractor.level?.getCapability(Capabilities.ItemHandler.BLOCK, extractor.blockPos, null)
            ?.let {
                val remainder = it.insertItem(0, entity.item, false)
                if (remainder.isEmpty) entity.discard()
                if (remainder.count < entity.item.count) entity.item = remainder
            }
    }

    override fun getBlockEntityClass(): Class<ChemicalExtractorBlockEntity> {
        return ChemicalExtractorBlockEntity::class.java
    }

    override fun getBlockEntityType(): BlockEntityType<ChemicalExtractorBlockEntity> {
        return MekCreBlockEntities.CHEMICAL_EXTRACTOR.get()
    }

    override fun getRotationAxis(state: BlockState?): Direction.Axis {
        return Direction.Axis.Y
    }
}