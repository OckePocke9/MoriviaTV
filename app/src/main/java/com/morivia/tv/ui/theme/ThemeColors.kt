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

    val Amber = ThemeColorPalette(
        secondary = MoriviaPrimitives.amber500,
        secondaryVariant = MoriviaPrimitives.amber700,
        focusRing = MoriviaPrimitives.amber300,
        focusBackground = Color(0xFF3D2D1A),
        background = Color(0xFF0F0D0D),
        backgroundElevated = Color(0xFF1E1A1A),
        backgroundCard = Color(0xFF24201A)
    )

    val Rose = ThemeColorPalette(
        secondary = MoriviaPrimitives.rose500,
        secondaryVariant = MoriviaPrimitives.rose700,
        focusRing = MoriviaPrimitives.rose300,
        focusBackground = Color(0xFF3D1A2D),
        backgroundCard = Color(0xFF241A1F)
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
            AppTheme.CUSTOM -> customColors.toColorPalette()
            AppTheme.GOLD -> SupporterThemeColors.Gold
            AppTheme.JADE -> SupporterThemeColors.Jade
            AppTheme.ROSE_GOLD -> SupporterThemeColors.RoseGold
            AppTheme.ARCTIC_BLUE -> SupporterThemeColors.ArcticBlue
            AppTheme.GRAPHITE -> SupporterThemeColors.Graphite
            AppTheme.CRIMSON -> Crimson
            AppTheme.OCEAN -> Ocean
            AppTheme.VIOLET -> Violet
            AppTheme.EMERALD -> Emerald
            AppTheme.AMBER -> Amber
            AppTheme.ROSE -> Rose
            AppTheme.WHITE -> White
        }
    }
}
