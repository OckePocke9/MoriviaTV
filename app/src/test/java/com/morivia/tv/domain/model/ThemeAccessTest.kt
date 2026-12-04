package com.morivia.tv.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeAccessTest {
    @Test
    fun moriviaIsTheDefaultThemeAndFirstInTheList() {
        val themes = availableAppThemes(CosmeticEntitlements.None)

        assertEquals(AppTheme.MORIVIA, AppTheme.Default)
        assertEquals(AppTheme.MORIVIA, themes.first())
        assertEquals(AppTheme.MORIVIA, resolveAppTheme(null, CosmeticEntitlements.None))
        assertEquals(themes.size, themes.distinct().size)
    }

    @Test
    fun everyThemeIsOpenToEveryone() {
        assertEquals(AppTheme.entries.toList(), availableAppThemes(CosmeticEntitlements.None))
        AppTheme.entries.forEach { theme ->
            assertEquals(theme, resolveAppTheme(theme, CosmeticEntitlements.None))
        }
    }

    @Test
    fun customGradientsAreKeptWithoutMembership() {
        val gradient = CustomThemeColors(0xFF0000, 0x00FF00, 0x0000FF)

        assertEquals(gradient, resolveCustomThemeColors(gradient, null))
        MemberTier.entries.forEach { tier ->
            assertEquals(gradient, resolveCustomThemeColors(gradient, tier))
        }
    }
}
