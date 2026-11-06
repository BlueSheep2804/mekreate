package dev.bluesheep.mekcre.config

import java.util.*

enum class MekCreTranslationPreset(private val path: (String) -> String, val title: (String) -> String, val tooltip: (String) -> String) {
    IMPACT(
        { type -> "impact.$type" },
        { type -> "$type Impact" },
        { type -> "Kinetic Stress Impact: $type" }
    );

    fun path(type: String): String {
        return path.invoke(type.lowercase(Locale.US).replace(' ', '_'))
    }
}