package com.morivia.tv.domain.model

/**
 * Morivia's theme list. MORIVIA is the signature theme and the default.
 * Removed Nuvio themes (Gold, Jade, Rose Gold, Arctic Blue, Graphite, Amber, Rose)
 * resolve to MORIVIA when read from storage, because their stored names no longer match.
 */
enum class AppTheme(val displayName: String) {
    MORIVIA("Morivia"),
    CUSTOM("Custom"),
    OCEAN("Ocean"),
    VIOLET("Violet"),
    EMERALD("Emerald"),
    CRIMSON("Crimson"),
    WHITE("White");

    companion object {
        val Default = MORIVIA
    }
}
