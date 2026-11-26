package com.morivia.tv.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Immutable
data class MoriviaRadiusTokens(
    val none: Dp,
    val xxs: Dp,
    val xs: Dp,
    val sm: Dp,
    val md: Dp,
    val lg: Dp,
    val xl: Dp,
    val xxl: Dp,
    val panel: Dp,
    val full: Dp
)

@Immutable
data class MoriviaShapeTokens(
    val posterCard: Shape,
    val backdropCard: Shape,
    val collectionCard: Shape,
    val button: Shape,
    val iconButton: Shape,
    val chip: Shape,
    val badge: Shape,
    val dialog: Shape,
    val sidePanel: Shape,
    val sidebar: Shape,
    val navItem: Shape,
    val progress: Shape,
    val slider: Shape,
    val field: Shape,
    val menu: Shape,
    val circle: Shape
)

object MoriviaRadii {
    val tokens = MoriviaRadiusTokens(
        none = 0.dp,
        xxs = 2.dp,
        xs = 4.dp,
        sm = 8.dp,
        md = 12.dp,
        lg = 14.dp,
        xl = 16.dp,
        xxl = 20.dp,
        panel = 28.dp,
        full = 999.dp
    )
}

object MoriviaShapes {
    val tokens = MoriviaShapeTokens(
        posterCard = RoundedCornerShape(MoriviaRadii.tokens.md),
        backdropCard = RoundedCornerShape(MoriviaRadii.tokens.xl),
        collectionCard = RoundedCornerShape(MoriviaRadii.tokens.xl),
        button = RoundedCornerShape(MoriviaRadii.tokens.md),
        iconButton = RoundedCornerShape(MoriviaRadii.tokens.md),
        chip = RoundedCornerShape(MoriviaRadii.tokens.full),
        badge = RoundedCornerShape(MoriviaRadii.tokens.xs),
        dialog = RoundedCornerShape(MoriviaRadii.tokens.xl),
        sidePanel = RoundedCornerShape(MoriviaRadii.tokens.xxl),
        sidebar = RoundedCornerShape(30.dp),
        navItem = RoundedCornerShape(MoriviaRadii.tokens.full),
        progress = RoundedCornerShape(MoriviaRadii.tokens.xxs),
        slider = RoundedCornerShape(MoriviaRadii.tokens.full),
        field = RoundedCornerShape(MoriviaRadii.tokens.md),
        menu = RoundedCornerShape(MoriviaRadii.tokens.lg),
        circle = CircleShape
    )
}
