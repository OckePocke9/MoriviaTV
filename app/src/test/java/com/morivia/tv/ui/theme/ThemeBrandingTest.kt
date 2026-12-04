package com.morivia.tv.ui.theme

import com.morivia.tv.R
import com.morivia.tv.domain.model.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Test

class ThemeBrandingTest {
    @Test
    fun everyThemeUsesTheMoriviaWordmark() {
        AppTheme.entries.forEach { theme ->
            assertEquals(R.drawable.app_logo_wordmark, theme.brandWordmarkResource)
        }
    }
}
