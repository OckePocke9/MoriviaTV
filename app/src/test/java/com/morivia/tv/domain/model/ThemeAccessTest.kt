package com.morivia.tv.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeAccessTest {
    @Test
    fun moriviaIsTheDefaultThemeAndFirstInTheList() {
        val themes = availableAppThemes()

        assertEquals(AppTheme.MORIVIA, AppTheme.Default)
        assertEquals(AppTheme.MORIVIA, themes.first())
        assertEquals(AppTheme.MORIVIA, resolveAppTheme(null))
        assertEquals(themes.size, themes.distinct().size)
    }

    @Test
    fun everyThemeIsOpenToEveryone() {
        assertEquals(AppTheme.entries.toList(), availableAppThemes())
        AppTheme.entries.forEach { theme ->
            assertEquals(theme, resolveAppTheme(theme))
        }
    }
}
