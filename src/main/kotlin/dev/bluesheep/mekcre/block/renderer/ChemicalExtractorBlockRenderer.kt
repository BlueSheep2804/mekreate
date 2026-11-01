package dev.bluesheep.mekcre.block.renderer

import com.simibubi.create.AllPartialModels
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer
import dev.bluesheep.mekcre.blockentity.ChemicalExtractorBlockEntity
import net.createmod.catnip.render.CachedBuffers
import net.createmod.catnip.render.SuperByteBuffer
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider
import net.minecraft.world.level.block.state.BlockState

class ChemicalExtractorBlockRenderer(context: BlockEntityRendererProvider.Context?) : KineticBlockEntityRenderer<ChemicalExtractorBlockEntity>(context) {
    override fun getRotatedModel(be: ChemicalExtractorBlockEntity?, state: BlockState?): SuperByteBuffer? {
        return CachedBuffers.partial(AllPartialModels.MILLSTONE_COG, state)
    }
}