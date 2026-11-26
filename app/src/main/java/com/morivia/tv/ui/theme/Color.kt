package com.morivia.tv.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color

@Immutable
data class MoriviaSurfaceColors(
    val background: Color,
    val raised: Color,
    val card: Color,
    val default: Color,
    val variant: Color,
    val panel: Color,
    val overlay: Color,
    val field: Color,
    val menu: Color,
    val modal: Color,
    val playerOverlay: Color,
    val divider: Color
)

@Immutable
data class MoriviaTextColors(
    val primary: Color,
    val secondary: Color,
    val tertiary: Color,
    val disabled: Color,
    val inverse: Color,
    val onAccent: Color,
    val onOverlay: Color,
    val metadata: Color
)

@Immutable
data class MoriviaFocusColors(
    val ring: Color,
    val background: Color,
    val content: Color,
    val accent: Color,
    val scrim: Color
)

@Immutable
data class MoriviaSelectionColors(
    val background: Color,
    val foreground: Color,
    val border: Color,
    val mutedBackground: Color,
    val mutedForeground: Color
)

@Immutable
data class MoriviaMediaColors(
    val heroScrim: Color,
    val imageScrim: Color,
    val posterFallback: Color,
    val videoControlsScrim: Color,
    val glassPanelTop: Color,
    val glassPanelMiddle: Color,
    val glassPanelBottom: Color,
    val glow: Color
)

@Immutable
data class MoriviaStatusColors(
    val rating: Color,
    val error: Color,
    val warning: Color,
    val success: Color,
    val info: Color,
    val watched: Color,
    val unwatched: Color,
    val cached: Color,
    val torrent: Color,
    val premium: Color
)

@Immutable
data class MoriviaDisabledColors(
    val container: Color,
    val content: Color,
    val border: Color,
    val overlay: Color
)

@Immutable
data class MoriviaSourceColors(
    val trakt: Color,
    val tmdb: Color,
    val imdb: Color,
    val mdblist: Color
)

@Immutable
data class MoriviaContrastPair(
    val foreground: Color,
    val background: Color
)

class MoriviaColorScheme(
    palette: ThemeColorPalette,
    amoledMode: Boolean = false,
    amoledSurfacesMode: Boolean = false
) {
    private val pureBlack = MoriviaPrimitives.black
    private val pureBlackSurfaces = amoledMode && amoledSurfacesMode

    val Background = if (amoledMode) pureBlack else palette.background
    val BackgroundElevated = if (pureBlackSurfaces) pureBlack else palette.backgroundElevated
    val BackgroundCard = if (pureBlackSurfaces) pureBlack else palette.backgroundCard
    val Surface = if (pureBlackSurfaces) pureBlack else palette.surface
    val SurfaceVariant = if (pureBlackSurfaces) pureBlack else palette.surfaceVariant
    val Panel = if (pureBlackSurfaces) pureBlack else palette.panel
    val Overlay = palette.overlay
    val Field = if (pureBlackSurfaces) pureBlack else palette.field
    val Menu = if (pureBlackSurfaces) pureBlack else palette.menu
    val Modal = if (pureBlackSurfaces) pureBlack else palette.modal
    val PlayerOverlay = palette.playerOverlay
    val Divider = MoriviaPrimitives.neutral750

    val Primary = MoriviaPrimitives.neutral500
    val PrimaryVariant = MoriviaPrimitives.neutral650
    val OnPrimary = MoriviaPrimitives.white
    val Secondary = palette.secondary
    val SecondaryVariant = palette.secondaryVariant
    val OnSecondary = palette.onSecondary
    val OnSecondaryVariant = palette.onSecondaryVariant

    val TextPrimary = MoriviaPrimitives.white
    val TextSecondary = MoriviaPrimitives.neutral400
    val TextTertiary = MoriviaPrimitives.neutral600
    val TextDisabled = MoriviaPrimitives.neutral700
    val TextInverse = MoriviaPrimitives.neutral925

    val FocusRing = palette.focusRing
    val FocusBackground = palette.focusBackground
    val FocusContent = MoriviaPrimitives.white
    val FocusScrim = MoriviaPrimitives.black.copy(alpha = 0.32f)

    val Rating = MoriviaPrimitives.rating
    val Error = MoriviaPrimitives.error
    val Warning = MoriviaPrimitives.warning
    val Success = MoriviaPrimitives.success
    val Info = MoriviaPrimitives.info
    val Watched = MoriviaPrimitives.success
    val Unwatched = MoriviaPrimitives.neutral600
    val Cached = MoriviaPrimitives.blue300
    val Torrent = MoriviaPrimitives.torrent
    val Premium = MoriviaPrimitives.premium

    val Border = MoriviaPrimitives.neutral750
    val BorderFocused = FocusRing
    val BorderMuted = MoriviaPrimitives.neutral750.copy(alpha = 0.58f)

    val Scrim = MoriviaPrimitives.black.copy(alpha = 0.62f)
    val ImageScrim = MoriviaPrimitives.black.copy(alpha = 0.58f)
    val VideoControlsScrim = MoriviaPrimitives.black.copy(alpha = 0.72f)
    val PosterFallback = BackgroundCard

    val DisabledContainer = SurfaceVariant.copy(alpha = 0.42f)
    val DisabledContent = TextDisabled
    val DisabledBorder = Border.copy(alpha = 0.48f)
    val DisabledOverlay = MoriviaPrimitives.black.copy(alpha = 0.42f)

    val surfaces = MoriviaSurfaceColors(
        background = Background,
        raised = BackgroundElevated,
        card = BackgroundCard,
        default = Surface,
        variant = SurfaceVariant,
        panel = Panel,
        overlay = Overlay,
        field = Field,
        menu = Menu,
        modal = Modal,
        playerOverlay = PlayerOverlay,
        divider = Divider
    )

    val text = MoriviaTextColors(
        primary = TextPrimary,
        secondary = TextSecondary,
        tertiary = TextTertiary,
        disabled = TextDisabled,
        inverse = TextInverse,
        onAccent = OnSecondary,
        onOverlay = MoriviaPrimitives.white,
        metadata = TextSecondary
    )

    val focus = MoriviaFocusColors(
        ring = FocusRing,
        background = FocusBackground,
        content = FocusContent,
        accent = Secondary,
        scrim = FocusScrim
    )

    val selection = MoriviaSelectionColors(
        background = Secondary,
        foreground = OnSecondary,
        border = SecondaryVariant,
        mutedBackground = FocusBackground,
        mutedForeground = TextPrimary
    )

    val media = MoriviaMediaColors(
        heroScrim = Scrim,
        imageScrim = ImageScrim,
        posterFallback = PosterFallback,
        videoControlsScrim = VideoControlsScrim,
        glassPanelTop = Color(0xD64A4F59),
        glassPanelMiddle = Color(0xCC3F454F),
        glassPanelBottom = Color(0xC640474F),
        glow = FocusRing.copy(alpha = 0.32f)
    )

    val status = MoriviaStatusColors(
        rating = Rating,
        error = Error,
        warning = Warning,
        success = Success,
        info = Info,
        watched = Watched,
        unwatched = Unwatched,
        cached = Cached,
        torrent = Torrent,
        premium = Premium
    )

    val disabled = MoriviaDisabledColors(
        container = DisabledContainer,
        content = DisabledContent,
        border = DisabledBorder,
        overlay = DisabledOverlay
    )

    val source = MoriviaSourceColors(
        trakt = MoriviaPrimitives.trakt,
        tmdb = MoriviaPrimitives.tmdb,
        imdb = MoriviaPrimitives.imdb,
        mdblist = MoriviaPrimitives.mdblist
    )

    val contrastPairs = listOf(
        MoriviaContrastPair(TextPrimary, Background),
        MoriviaContrastPair(TextPrimary, BackgroundCard),
        MoriviaContrastPair(TextSecondary, Background),
        MoriviaContrastPair(OnSecondary, Secondary),
        MoriviaContrastPair(FocusContent, FocusBackground),
        MoriviaContrastPair(MoriviaPrimitives.white, PlayerOverlay)
    )
}

object MoriviaColors {
    val Background: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.Background

    val BackgroundElevated: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.BackgroundElevated

    val BackgroundCard: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.BackgroundCard

    val Surface: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.Surface

    val SurfaceVariant: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.SurfaceVariant

    val Primary = MoriviaPrimitives.neutral500
    val PrimaryVariant = MoriviaPrimitives.neutral650
    val OnPrimary = MoriviaPrimitives.white
    val TextPrimary = MoriviaPrimitives.white
    val TextSecondary = MoriviaPrimitives.neutral400
    val TextTertiary = MoriviaPrimitives.neutral600
    val TextDisabled = MoriviaPrimitives.neutral700
    val Rating = MoriviaPrimitives.rating
    val Error = MoriviaPrimitives.error
    val Success = MoriviaPrimitives.success
    val Warning = MoriviaPrimitives.warning
    val Info = MoriviaPrimitives.info
    val Border = MoriviaPrimitives.neutral750

    val Secondary: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.Secondary

    val SecondaryVariant: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.SecondaryVariant

    val OnSecondary: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.OnSecondary

    val OnSecondaryVariant: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.OnSecondaryVariant

    val FocusRing: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.FocusRing

    val FocusBackground: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.FocusBackground

    val BorderFocused: Color
        @Composable
        @ReadOnlyComposable
        get() = MoriviaTheme.colors.BorderFocused
}
