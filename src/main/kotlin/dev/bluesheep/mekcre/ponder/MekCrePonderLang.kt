package dev.bluesheep.mekcre.ponder

import dev.bluesheep.mekcre.MekCreMod

enum class MekCrePonderLang(val header: String, val entries: List<String>, val headerJP: String, val entriesJP: List<String>) {
    MECHANICAL_INFUSER(
        "Processing Items with the Mechanical Infuser",
        listOf(
            "The Mechanical Infuser can process items by infusing them with gas",
            "The Input items can be placed on a Depot under the Infuser",
            "Processing begins when a gas is available for infusion",
            "When items are provided on a belt...",
            "The Infuser will hold and process them automatically"
        ),
        "メカニカルインフューザーによるアイテム加工",
        listOf(
            "メカニカルインフューザーは、アイテムにガスを注入し加工する装置です",
            "加工するアイテムは下に落としたり、インフューザーの下にあるデポに置いたりしてください",
            "注入できるガスがあれば、加工が始まります",
            "アイテムがベルトで供給されると...",
            "...インフューザーが自動でアイテムを止め、加工します"
        )
    ),
    CHEMICAL_EXTRACTOR(
        "Using the Chemical Extractor",
        listOf(
            "Chemical Extractors process items by extracting gases from them.",
            "They can be powered from the side using cogwheels",
            "Throw or Insert items at the top",
            "After some time, the gas can be extracted via Right-click with a Gauge Dropper or Chemical Tank",
            "The gas can also be automatically extracted from the bottom, allowing for automation."
        ),
        "ガス抽出機の使い方",
        listOf(
            "ガス抽出機はアイテムからガスを抽出する機械です",
            "歯車を使って、側面から回転力を供給できます",
            "上からアイテムを投げ入れてアイテムを搬入できます",
            "しばらく待った後、計量スポイトか化学タンクで右クリックでガスを取り出せます",
            "ガスは下部から自動搬出されるので、自動化することもできます"
        )
    ),;

    companion object {
        const val KEY_BASE = "${MekCreMod.MODID}.ponder.tag"
        const val TAG_TITLE = "Mekanism x Create"
        const val TAG_DESCRIPTION = "Straight from Mekanism"
        val other = mapOf(
            "$KEY_BASE.main" to TAG_TITLE,
            "$KEY_BASE.main.description" to TAG_DESCRIPTION
        )
        val otherJP = mapOf(
            "$KEY_BASE.main" to TAG_TITLE,
            "$KEY_BASE.main.description" to "Mekanismからやってきた"
        )
    }

    val base = "${MekCreMod.MODID}.ponder.${name.lowercase()}"
    val map = makeMap(entries)
    val mapJP = makeMap(entriesJP)

    private fun makeMap(list: List<String>): Map<String, String> {
        return list.mapIndexed { index, value ->
            "$base.text_${index + 1}" to value
        }.toMap()
    }
}