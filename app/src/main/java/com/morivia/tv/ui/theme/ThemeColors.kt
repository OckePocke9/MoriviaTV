package com.morivia.tv.ui.theme

import androidx.compose.ui.graphics.Color
import com.morivia.tv.domain.model.AppTheme
import com.morivia.tv.domain.model.CustomThemeColors

data class ThemeColorPalette(
    val secondary: Color,
    val secondaryVariant: Color,
    val onSecondary: Color = MoriviaPrimitives.white,
    val onSecondaryVariant: Color = MoriviaPrimitives.white,
    val accentGradient: List<Color> = listOf(secondary),
    val focusRing: Color,
    val focusRingGradient: List<Color> = listOf(focusRing),
    val focusBackground: Color,
    val background: Color = MoriviaPrimitives.neutral950,
    val backgroundElevated: Color = MoriviaPrimitives.neutral900,
    val backgroundCard: Color = MoriviaPrimitives.neutral825,
    val surface: Color = MoriviaPrimitives.neutral875,
    val surfaceVariant: Color = MoriviaPrimitives.neutral800,
    val panel: Color = MoriviaPrimitives.neutral900,
    val overlay: Color = Color(0xD9000000),
    val field: Color = MoriviaPrimitives.neutral850,
    val menu: Color = MoriviaPrimitives.neutral875,
    val modal: Color = MoriviaPrimitives.neutral900,
    val playerOverlay: Color = Color(0xCC000000)
)

object ThemeColors {
    /** Morivia's signature theme: the logo gradient on blue-black surfaces. */
    val Morivia = ThemeColorPalette(
        secondary = MoriviaPrimitives.moriviaIndigo,
        secondaryVariant = MoriviaPrimitives.moriviaViolet,
        accentGradient = listOf(
            MoriviaPrimitives.moriviaViolet,
            MoriviaPrimitives.moriviaIndigo,
            MoriviaPrimitives.moriviaCyan
        ),
        focusRing = MoriviaPrimitives.moriviaCyanLight,
        focusRingGradient = listOf(
            MoriviaPrimitives.moriviaVioletLight,
            MoriviaPrimitives.moriviaCyanLight
        ),
        focusBackground = MoriviaPrimitives.moriviaFocusBackground,
        background = MoriviaPrimitives.moriviaNight950,
        backgroundElevated = MoriviaPrimitives.moriviaNight900,
        backgroundCard = MoriviaPrimitives.moriviaNight825,
        surface = MoriviaPrimitives.moriviaNight875,
        surfaceVariant = MoriviaPrimitives.moriviaNight800,
        panel = MoriviaPrimitives.moriviaNight900,
        overlay = Color(0xD907080F),
        field = MoriviaPrimitives.moriviaNight850,
        menu = MoriviaPrimitives.moriviaNight875,
        modal = MoriviaPrimitives.moriviaNight900,
        playerOverlay = Color(0xCC07080F)
    )

    val Crimson = ThemeColorPalette(
        secondary = MoriviaPrimitives.red500,
        secondaryVariant = MoriviaPrimitives.red600,
        focusRing = MoriviaPrimitives.red300,
        focusBackground = Color(0xFF3D1A1A),
        backgroundCard = Color(0xFF241A1A)
    )

    val Ocean = ThemeColorPalette(
        secondary = MoriviaPrimitives.blue500,
        secondaryVariant = MoriviaPrimitives.blue700,
        focusRing = MoriviaPrimitives.blue300,
        focusBackground = Color(0xFF1A2D3D),
        background = Color(0xFF0D0D0F),
        backgroundElevated = Color(0xFF1A1A1E),
        backgroundCard = Color(0xFF1A1F24)
    )

    val Violet = ThemeColorPalette(
        secondary = MoriviaPrimitives.violet500,
        secondaryVariant = MoriviaPrimitives.violet700,
        focusRing = MoriviaPrimitives.violet300,
        focusBackground = Color(0xFF2D1A3D),
        background = Color(0xFF0D0D0F),
        backgroundElevated = Color(0xFF1A1A1E),
        backgroundCard = Color(0xFF1F1A24)
    )

    val Emerald = ThemeColorPalette(
        secondary = MoriviaPrimitives.green500,
        secondaryVariant = MoriviaPrimitives.green700,
        focusRing = MoriviaPrimitives.green300,
        focusBackground = Color(0xFF1A3D1E),
        backgroundCard = Color(0xFF1A241A)
    )



    val White = ThemeColorPalette(
        secondary = MoriviaPrimitives.neutral100,
        secondaryVariant = MoriviaPrimitives.neutral200,
        onSecondary = MoriviaPrimitives.neutral925,
        onSecondaryVariant = MoriviaPrimitives.neutral925,
        focusRing = MoriviaPrimitives.white,
        focusBackground = Color(0xFF303030),
        backgroundCard = MoriviaPrimitives.neutral850
    )

    fun getColorPalette(
        theme: AppTheme,
        customColors: CustomThemeColors = CustomThemeColors.Default
    ): ThemeColorPalette {
        return when (theme) {
            AppTheme.MORIVIA -> Morivia
            AppTheme.CUSTOM -> customColors.toColorPalette()
            AppTheme.OCEAN -> Ocean
            AppTheme.VIOLET -> Violet
            AppTheme.EMERALD -> Emerald
            AppTheme.CRIMSON -> Crimson
            AppTheme.WHITE -> White
        }
    }
}
