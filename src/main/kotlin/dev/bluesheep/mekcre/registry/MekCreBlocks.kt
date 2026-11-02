package dev.bluesheep.mekcre.registry

import com.simibubi.create.AllPartialModels
import com.simibubi.create.content.decoration.encasing.CasingBlock
import com.simibubi.create.content.processing.AssemblyOperatorBlockItem
import com.simibubi.create.foundation.block.connected.AllCTTypes
import com.simibubi.create.foundation.block.connected.CTSpriteShifter
import com.simibubi.create.foundation.data.AssetLookup
import com.simibubi.create.foundation.data.BlockStateGen
import com.simibubi.create.foundation.data.BuilderTransformers
import com.simibubi.create.foundation.data.CreateRegistrate
import com.simibubi.create.foundation.data.ModelGen.customItemModel
import com.simibubi.create.foundation.data.TagGen.axeOrPickaxe
import com.tterrag.registrate.util.entry.BlockEntry
import dev.bluesheep.mekcre.LocationUtil
import dev.bluesheep.mekcre.MekCreMod.REGISTRATE
import dev.bluesheep.mekcre.block.ChemicalExtractorBlock
import dev.bluesheep.mekcre.block.EmptyBurnerBlock
import dev.bluesheep.mekcre.block.MechanicalInfuserBlock
import dev.bluesheep.mekcre.datagen.CompositeModelUtils
import dev.bluesheep.mekcre.datagen.MekCreJapaneseLanguageProvider.Companion.addJPLangBlock
import dev.bluesheep.mekcre.item.EmptyHeaterBlockItem
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.material.MapColor
import net.neoforged.neoforge.client.model.generators.ModelFile

object MekCreBlocks {
    // .transformの型引数は省略するとエラー吐く
    val MECHANICAL_INFUSER: BlockEntry<MechanicalInfuserBlock> = REGISTRATE.block(
        "mechanical_infuser",
        ::MechanicalInfuserBlock
    )
        .transform(addJPLangBlock<MechanicalInfuserBlock, CreateRegistrate>("メカニカルインフューザー"))
        .initialProperties { Blocks.ANDESITE }
        .properties { it.noOcclusion() }
        .transform(axeOrPickaxe<MechanicalInfuserBlock, CreateRegistrate>())
        .blockstate(BlockStateGen.horizontalBlockProvider(true))
        .item(::AssemblyOperatorBlockItem)
        .transform(customItemModel())
        .register()

    val CHEMICAL_EXTRACTOR: BlockEntry<ChemicalExtractorBlock> = REGISTRATE.block(
        "chemical_extractor",
        ::ChemicalExtractorBlock
    )
        .transform(addJPLangBlock<ChemicalExtractorBlock, CreateRegistrate>("ガス抽出機"))
        .initialProperties { Blocks.ANDESITE }
        .properties { it.noOcclusion() }
        .transform(axeOrPickaxe<ChemicalExtractorBlock, CreateRegistrate>())
        .blockstate { context, provider ->
            provider.simpleBlock(
                context.entry,
                AssetLookup.partialBaseModel(context, provider)
            )
        }
        .item(::AssemblyOperatorBlockItem)
        .model { context, provider -> CompositeModelUtils.partialModel(context, provider, AllPartialModels.MILLSTONE_COG) }
        .build()
        .register()

    val OSMIUM_CASING: BlockEntry<CasingBlock> = REGISTRATE.block(
        "osmium_casing",
        ::CasingBlock
    )
        .transform(addJPLangBlock<CasingBlock, CreateRegistrate>("オスミウムケーシング"))
        .properties { it.mapColor(MapColor.WOOD) }
        .transform(BuilderTransformers.casing<CasingBlock> {
            CTSpriteShifter.getCT(
                AllCTTypes.OMNIDIRECTIONAL,
                LocationUtil.rl("block/osmium_casing"),
                LocationUtil.rl("block/osmium_casing_connected")
            )
        })
        .register()

    val EMPTY_HEATER: BlockEntry<EmptyBurnerBlock> = REGISTRATE.block(
        "empty_heater",
        ::EmptyBurnerBlock
    )
        .transform(addJPLangBlock<EmptyBurnerBlock, CreateRegistrate>("空のヒーター"))
        .properties { it.noOcclusion() }
        .blockstate { context, provider ->
            provider.simpleBlock(
                context.entry,
                ModelFile.UncheckedModelFile(LocationUtil.rl("block/magma_cube_heater"))
            )
        }
        .item(::EmptyHeaterBlockItem)
        .model { context, provider ->
            provider.getBuilder("item/empty_heater")
                .parent(ModelFile.UncheckedModelFile(LocationUtil.rl("block/magma_cube_heater")))
        }
        .build()
        .register()

    fun register() {}
}