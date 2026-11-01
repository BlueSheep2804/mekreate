package dev.bluesheep.mekcre.registry

import com.simibubi.create.AllPartialModels
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual
import com.tterrag.registrate.util.entry.BlockEntityEntry
import com.tterrag.registrate.util.nullness.NonNullFunction
import dev.bluesheep.mekcre.MekCreMod.REGISTRATE
import dev.bluesheep.mekcre.block.renderer.ChemicalExtractorBlockRenderer
import dev.bluesheep.mekcre.block.renderer.MechanicalInfuserBlockRenderer
import dev.bluesheep.mekcre.block.renderer.MechanicalInfuserBlockVisual
import dev.bluesheep.mekcre.blockentity.ChemicalExtractorBlockEntity
import dev.bluesheep.mekcre.blockentity.MechanicalInfuserBlockEntity
import dev.engine_room.flywheel.lib.visualization.SimpleBlockEntityVisualizer
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider
import net.minecraft.world.level.block.entity.BlockEntity

object MekCreBlockEntities {
    val MECHANICAL_INFUSER: BlockEntityEntry<MechanicalInfuserBlockEntity> = REGISTRATE
        .blockEntity("mechanical_infuser", ::MechanicalInfuserBlockEntity)
        .visual {
            SimpleBlockEntityVisualizer.Factory { context, blockEntity, partialTick ->
                MechanicalInfuserBlockVisual(context, blockEntity, partialTick)
            }
        }
        .validBlock(MekCreBlocks.MECHANICAL_INFUSER::get)
        .renderer(rendererFunction(::MechanicalInfuserBlockRenderer))
        .register()

    val CHEMICAL_EXTRACTOR: BlockEntityEntry<ChemicalExtractorBlockEntity> = REGISTRATE
        .blockEntity("chemical_extractor", ::ChemicalExtractorBlockEntity)
        .visual(
            { SingleAxisRotatingVisual.of(AllPartialModels.MILLSTONE_COG) },
            false
        )
        .validBlock(MekCreBlocks.CHEMICAL_EXTRACTOR::get)
        .renderer(rendererFunction(::ChemicalExtractorBlockRenderer))
        .register()

    fun register() {}

    private fun <BE: BlockEntity> rendererFunction(constructor: (BlockEntityRendererProvider.Context) -> BlockEntityRenderer<BE>): () -> NonNullFunction<BlockEntityRendererProvider.Context, BlockEntityRenderer<in BE>> {
        return { NonNullFunction<BlockEntityRendererProvider.Context, BlockEntityRenderer<in BE>> { constructor.invoke(it) } }
    }
}
