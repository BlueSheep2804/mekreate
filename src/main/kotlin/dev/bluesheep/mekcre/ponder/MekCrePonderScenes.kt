package dev.bluesheep.mekcre.ponder

import com.simibubi.create.foundation.ponder.CreateSceneBuilder
import dev.bluesheep.mekcre.blockentity.ChemicalExtractorBlockEntity
import dev.bluesheep.mekcre.blockentity.MechanicalInfuserBlockEntity
import mekanism.api.Action
import mekanism.api.AutomationType
import mekanism.common.registries.MekanismBlocks
import mekanism.common.registries.MekanismChemicals
import mekanism.common.registries.MekanismItems
import net.createmod.catnip.math.Pointing
import net.createmod.ponder.api.PonderPalette
import net.createmod.ponder.api.scene.SceneBuilder
import net.createmod.ponder.api.scene.SceneBuildingUtil
import net.minecraft.core.Direction
import net.minecraft.world.entity.Entity
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items

object MekCrePonderScenes {
    fun mechanicalInfuser(builder: SceneBuilder, util: SceneBuildingUtil) {
        val scene = CreateSceneBuilder(builder)
        val iterator = MekCrePonderLang.MECHANICAL_INFUSER.entries.iterator()
        scene.title("mechanical_infuser", MekCrePonderLang.MECHANICAL_INFUSER.header)
        scene.configureBasePlate(0, 0, 5)
        scene.setSceneOffsetY(-0.5f)
        scene.world().showSection(util.select().layer(0), Direction.UP)
        scene.idle(5)

        val depot = scene.world().showIndependentSection(util.select().position(2, 1, 1), Direction.DOWN)
        scene.world().moveSection(depot, util.vector().of(0.0, 0.0, 1.0), 0)
        scene.idle(10)

        val infuser = util.select().position(2, 3, 2)
        val infuserPos = util.grid().at(2, 3, 2)
        val depotPos = util.grid().at(2, 1, 1)
        scene.world().setKineticSpeed(infuser, 0f)
        scene.world().showSection(infuser, Direction.DOWN)
        scene.idle(10)

        scene.world().showSection(util.select().position(2, 1, 5), Direction.EAST)
        scene.idle(3)
        scene.world().showSection(util.select().fromTo(2, 1, 4, 2, 3, 4), Direction.EAST)
        scene.idle(3)
        scene.world().showSection(util.select().position(2, 3, 3), Direction.EAST)
        scene.world().setKineticSpeed(infuser, -32f)
        scene.world().setKineticSpeed(util.select().position(3, 0, 5), -32f)
        scene.effects().indicateSuccess(infuserPos)
        scene.idle(10)

        val infuserSide = util.vector().blockSurface(infuserPos, Direction.WEST)
        scene.overlay().showText(60)
            .pointAt(infuserSide)
            .placeNearTarget()
            .attachKeyFrame()
            .text(iterator.next())
        scene.idle(70)
        scene.overlay().showText(60)
            .pointAt(infuserSide.subtract(0.0, 2.0, 0.0))
            .placeNearTarget()
            .text(iterator.next())
        scene.idle(50)
        val copper = ItemStack(Items.COPPER_INGOT)
        scene.world().createItemOnBeltLike(depotPos, Direction.NORTH, copper)
        val depotCenter = util.vector().centerOf(depotPos.south())
        scene.overlay().showControls(depotCenter, Pointing.UP, 30).withItem(copper)
        scene.idle(30)

        scene.overlay().showText(60)
            .attachKeyFrame()
            .pointAt(infuserSide.subtract(0.0, 2.0, 0.0))
            .placeNearTarget()
            .text(iterator.next())

        scene.idle(30)
        scene.world().showSection(util.select().fromTo(2, 4, 2, 2, 4, 3), Direction.NORTH)
        scene.idle(40)

        val type = MechanicalInfuserBlockEntity::class.java
        scene.world().modifyBlockEntity(
            infuserPos,
            type
        ) { be ->
            be.chemicalTank.insert(MekanismChemicals.REDSTONE.asStack(80), Action.EXECUTE, AutomationType.EXTERNAL)
            be.processingTicks = 80
        }
        scene.idle(80)
        scene.world().removeItemsFromBelt(depotPos)
        val alloy = MekanismItems.INFUSED_ALLOY.asStack()
        scene.world().createItemOnBeltLike(depotPos, Direction.UP, alloy)
        scene.idle(10)
        scene.overlay().showControls(depotCenter, Pointing.UP, 50).withItem(alloy)
        scene.idle(60)

        scene.world().hideIndependentSection(depot, Direction.NORTH)
        scene.idle(5)
        scene.world().showSection(util.select().position(2, 1, 3), Direction.SOUTH)
        scene.idle(5)
        scene.world().showSection(util.select().fromTo(0, 1, 3, 0, 2, 3), Direction.DOWN)
        scene.idle(10)
        scene.world().showSection(util.select().fromTo(4, 1, 2, 0, 2, 2), Direction.SOUTH)
        scene.idle(20)
        val beltPos = util.grid().at(0, 1, 2)
        scene.overlay().showText(40)
            .pointAt(util.vector().blockSurface(beltPos, Direction.WEST))
            .placeNearTarget()
            .attachKeyFrame()
            .text(iterator.next())
        scene.idle(30)

        var ingot = scene.world().createItemOnBelt(beltPos, Direction.SOUTH, copper)
        scene.idle(15)
        var ingot2 = scene.world().createItemOnBelt(beltPos, Direction.SOUTH, copper)
        scene.idle(15)
        scene.world().stallBeltItem(ingot, true)

        scene.overlay().showText(50)
            .pointAt(infuserSide)
            .placeNearTarget()
            .attachKeyFrame()
            .text(iterator.next())

        scene.world().modifyBlockEntity(infuserPos, type) { be -> be.processingTicks = 80 }
        scene.idle(80)
        scene.world().removeItemsFromBelt(infuserPos.below(2))
        ingot = scene.world().createItemOnBelt(infuserPos.below(2), Direction.UP, alloy)
        scene.world().stallBeltItem(ingot, true)
        scene.idle(15)
        scene.world().stallBeltItem(ingot, false)
        scene.idle(15)
        scene.world().stallBeltItem(ingot2, true)

        scene.world().modifyBlockEntity(infuserPos, type) { be -> be.processingTicks = 80 }
        scene.idle(80)
        scene.world().removeItemsFromBelt(infuserPos.below(2))
        ingot2 = scene.world().createItemOnBelt(infuserPos.below(2), Direction.UP, alloy)
        scene.world().stallBeltItem(ingot2, true)
        scene.idle(15)
        scene.world().stallBeltItem(ingot2, false)
    }

    fun chemicalExtractor(builder: SceneBuilder, util: SceneBuildingUtil) {
        val scene = CreateSceneBuilder(builder)
        val iterator = MekCrePonderLang.CHEMICAL_EXTRACTOR.entries.iterator()
        scene.title("chemical_extractor", MekCrePonderLang.CHEMICAL_EXTRACTOR.header)
        scene.configureBasePlate(0, 0, 5)

        scene.world().showSection(util.select().layer(0), Direction.UP)

        val extractor = util.grid().at(2, 2, 2)
        val extractorSelect = util.select().position(2, 2, 2)
        val cogs = util.select().fromTo(3, 1, 2, 3, 2, 2)
        scene.world().setKineticSpeed(extractorSelect, 0f)

        scene.idle(5)
        scene.world().showSection(util.select().position(4, 1, 3), Direction.DOWN)
        scene.world().showSection(util.select().position(2, 1, 2), Direction.DOWN)
        scene.idle(10)
        scene.world().showSection(util.select().position(extractor), Direction.DOWN)
        scene.idle(10)
        val extractorTop = util.vector().topOf(extractor)
        scene.overlay().showText(60)
            .attachKeyFrame()
            .text(iterator.next())
            .pointAt(extractorTop)
            .placeNearTarget()
        scene.idle(70)

        scene.world().showSection(cogs, Direction.DOWN)
        scene.idle(10)
        scene.world().setKineticSpeed(extractorSelect, 32f)
        scene.effects().indicateSuccess(extractor)
        scene.idle(10)

        scene.overlay().showText(60)
            .attachKeyFrame()
            .colored(PonderPalette.GREEN)
            .text(iterator.next())
            .pointAt(util.vector().topOf(extractor.east()))
            .placeNearTarget()
        scene.idle(70)

        val enriched = MekanismItems.ENRICHED_REDSTONE.asStack()
        val entitySpawn = util.vector().topOf(extractor.above(3))
        val itemEntity = scene.world().createItemEntity(entitySpawn, util.vector().of(0.0, 0.2, 0.0), enriched)
        scene.idle(18)
        scene.world().modifyEntity(itemEntity, Entity::discard)
        scene.world().modifyBlockEntity(
            extractor,
            ChemicalExtractorBlockEntity::class.java
        ) { be ->
            be.inventory.setStackInSlot(0, enriched)
            be.processingTicks = 100
        }
        scene.idle(10)
        scene.overlay().showControls(extractorTop, Pointing.DOWN, 30)
            .withItem(enriched)
        scene.idle(7)

        scene.overlay().showText(40)
            .attachKeyFrame()
            .text(iterator.next())
            .pointAt(extractorTop)
            .placeNearTarget()
        scene.idle(60)

        scene.overlay().showText(50)
            .text(iterator.next())
            .pointAt(util.vector().blockSurface(extractor, Direction.WEST))
            .placeNearTarget()
        scene.idle(60)

        scene.overlay().showControls(util.vector().blockSurface(extractor, Direction.NORTH), Pointing.RIGHT, 40)
            .rightClick()
            .withItem(MekanismItems.GAUGE_DROPPER.asStack())
        scene.idle(50)

        scene.addKeyframe()
        scene.world().replaceBlocks(util.select().position(2, 1, 2), MekanismBlocks.BASIC_CHEMICAL_TANK.value().defaultBlockState(), true)
        scene.idle(15)

        scene.overlay().showText(50)
            .text(iterator.next())
            .pointAt(
                util.vector().blockSurface(extractor, Direction.WEST)
                    .add(-.5, .4, 0.0)
            )
            .placeNearTarget()
        scene.idle(60)
    }
}