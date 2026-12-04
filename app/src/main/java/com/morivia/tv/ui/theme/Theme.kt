package com.morivia.tv.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.darkColorScheme
import com.morivia.tv.domain.model.AppFont
import com.morivia.tv.domain.model.AppTheme
import com.morivia.tv.domain.model.CustomThemeColors
import com.morivia.tv.domain.model.SettingsUiStyle

data class MoriviaExtendedColors(
    val backgroundElevated: Color,
    val backgroundCard: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val focusRing: Color,
    val focusBackground: Color,
    val rating: Color
)

val LocalMoriviaColors = staticCompositionLocalOf {
    MoriviaColorScheme(ThemeColors.Morivia)
}

val LocalMoriviaExtendedColors = staticCompositionLocalOf {
    MoriviaExtendedColors(
        backgroundElevated = ThemeColors.Morivia.backgroundElevated,
        backgroundCard = ThemeColors.Morivia.backgroundCard,
        textSecondary = MoriviaPrimitives.neutral400,
        textTertiary = MoriviaPrimitives.neutral600,
        focusRing = ThemeColors.Morivia.focusRing,
        focusBackground = ThemeColors.Morivia.focusBackground,
        rating = MoriviaPrimitives.rating
    )
}

val LocalMoriviaTextStyles = staticCompositionLocalOf { MoriviaTextStyles }

val LocalAppTheme = staticCompositionLocalOf { AppTheme.Default }

val LocalThemePalette = staticCompositionLocalOf { ThemeColors.Morivia }

val LocalSettingsUiStyle = staticCompositionLocalOf { SettingsUiStyle.CLASSIC }

val LocalMoriviaFocusRingStyle = staticCompositionLocalOf {
    createFocusRingStyle(ThemeColors.Morivia)
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun MoriviaTheme(
    appTheme: AppTheme = AppTheme.Default,
    appFont: AppFont = AppFont.Default,
    amoledMode: Boolean = false,
    amoledSurfacesMode: Boolean = false,
    settingsUiStyle: SettingsUiStyle = SettingsUiStyle.CLASSIC,
    customThemeColors: CustomThemeColors = CustomThemeColors.Default,
    content: @Composable () -> Unit
) {
    val palette = androidx.compose.runtime.remember(appTheme, customThemeColors) {
        ThemeColors.getColorPalette(appTheme, customThemeColors)
    }
    val focusRingStyle = createFocusRingStyle(palette)
    val colorScheme = MoriviaColorScheme(
        palette = palette,
        amoledMode = amoledMode,
        amoledSurfacesMode = amoledSurfacesMode
    )
    val typography = buildMoriviaTypography(getFontFamily(appFont))
    val textStyles = buildMoriviaTextStyles(typography)

    val materialColorScheme = darkColorScheme(
        primary = colorScheme.Primary,
        onPrimary = colorScheme.OnPrimary,
        secondary = colorScheme.Secondary,
        onSecondary = colorScheme.OnSecondary,
        background = colorScheme.Background,
        surface = colorScheme.Surface,
        surfaceVariant = colorScheme.SurfaceVariant,
        onBackground = colorScheme.TextPrimary,
        onSurface = colorScheme.TextPrimary,
        onSurfaceVariant = colorScheme.TextSecondary,
        error = colorScheme.Error
    )

    val extendedColors = MoriviaExtendedColors(
        backgroundElevated = colorScheme.BackgroundElevated,
        backgroundCard = colorScheme.BackgroundCard,
        textSecondary = colorScheme.TextSecondary,
        textTertiary = colorScheme.TextTertiary,
        focusRing = colorScheme.FocusRing,
        focusBackground = colorScheme.FocusBackground,
        rating = colorScheme.Rating
    )

    CompositionLocalProvider(
        LocalMoriviaColors provides colorScheme,
        LocalMoriviaExtendedColors provides extendedColors,
        LocalMoriviaTextStyles provides textStyles,
        LocalAppTheme provides appTheme,
        LocalThemePalette provides palette,
        LocalSettingsUiStyle provides settingsUiStyle,
        LocalMoriviaFocusRingStyle provides focusRingStyle
    ) {
        MaterialTheme(
            colorScheme = materialColorScheme,
            typography = typography,
            content = content
        )
    }
}

object MoriviaTheme {
    val palette: ThemeColorPalette
        @Composable
        @ReadOnlyComposable
        get() = LocalThemePalette.current

    val colors: MoriviaColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalMoriviaColors.current

    val extendedColors: MoriviaExtendedColors
        @Composable
        @ReadOnlyComposable
        get() = LocalMoriviaExtendedColors.current

    val textStyles: MoriviaTextStyleTokens
        @Composable
        @ReadOnlyComposable
        get() = LocalMoriviaTextStyles.current

    val spacing: MoriviaSpacingTokens
        get() = MoriviaSpacing.tokens

    val radii: MoriviaRadiusTokens
        get() = MoriviaRadii.tokens

    val shapes: MoriviaShapeTokens
        get() = MoriviaShapes.tokens

    val sizes: MoriviaSizeTokens
        get() = MoriviaSizes.tokens

    val strokes: MoriviaStrokeTokens
        get() = MoriviaStrokes.tokens

    val elevations: MoriviaElevationTokens
        get() = MoriviaElevations.tokens

    val effects: MoriviaEffectTokens
        get() = MoriviaEffects.tokens

    val motion: MoriviaMotionTokens
        get() = MoriviaMotion.tokens

    val focus: MoriviaFocusTokens
        get() = MoriviaFocus.tokens

    val focusRing: MoriviaFocusRingStyle
        @Composable
        @ReadOnlyComposable
        get() = LocalMoriviaFocusRingStyle.current

    val layout: MoriviaLayoutTokens
        get() = MoriviaLayout.tokens

    val media: MoriviaMediaTokens
        get() = MoriviaMedia.tokens

    val components: MoriviaComponentTokens
        get() = MoriviaComponents.tokens

    val currentTheme: AppTheme
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTheme.current

    val settingsUiStyle: SettingsUiStyle
        @Composable
        @ReadOnlyComposable
        get() = LocalSettingsUiStyle.current
}
