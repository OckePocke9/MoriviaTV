package com.morivia.tv.domain.model

enum class AppFont(val displayName: String) {
    MANROPE("Manrope"),
    INTER("Inter"),
    DM_SANS("DM Sans"),
    OPEN_SANS("Open Sans");

    companion object {
        val Default = MANROPE
    }
}
