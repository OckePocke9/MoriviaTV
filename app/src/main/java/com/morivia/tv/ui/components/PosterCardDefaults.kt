package com.morivia.tv.ui.components

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.Dp
import com.morivia.tv.ui.theme.MoriviaComponents

val LocalLandscapePosterMode = staticCompositionLocalOf { false }
val LocalAlwaysBackdropWithLogo = staticCompositionLocalOf { false }

@Immutable
data class PosterCardStyle(
    val width: Dp = MoriviaComponents.tokens.posterCard.width,
    val height: Dp = MoriviaComponents.tokens.posterCard.height,
    val cornerRadius: Dp = MoriviaComponents.tokens.posterCard.cornerRadius,
    val focusedBorderWidth: Dp = MoriviaComponents.tokens.posterCard.focusedBorderWidth,
    val focusedScale: Float = MoriviaComponents.tokens.posterCard.focusedScale
) {
    val aspectRatio: Float
        get() = width.value / height.value
}

object PosterCardDefaults {
    val Style = PosterCardStyle()
}
