package com.morivia.tv.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import com.morivia.tv.domain.model.AppTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FocusRingStyleTest {
    @Test
    fun standardThemeUsesItsSolidFocusColor() {
        val style = createFocusRingStyle(ThemeColors.Ocean)

        assertEquals(Color(0xFF42A5F5), style.solidColor)
        assertTrue(style.brush() is SolidColor)
    }

    @Test
    fun moriviaThemeUsesTheLogoGradient() {
        val palette = ThemeColors.getColorPalette(AppTheme.MORIVIA)
        val style = createFocusRingStyle(palette)

        assertEquals(
            listOf(
                MoriviaPrimitives.moriviaViolet,
                MoriviaPrimitives.moriviaIndigo,
                MoriviaPrimitives.moriviaCyan
            ),
            palette.accentGradient
        )
        assertEquals(MoriviaPrimitives.moriviaCyanLight, style.solidColor)
        assertFalse(style.brush() is SolidColor)
    }
}
