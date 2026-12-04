package com.morivia.tv.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.Dp

/**
 * The Morivia wordmark. Nuvio's supporter suffix ("Supporter", "Supporter+")
 * is no longer drawn after it.
 */
@Composable
fun MemberBrandWordmark(
    height: Dp,
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    drawableOverride: Int? = null
) {
    Row(
        modifier = modifier.height(height),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Crossfade(
            targetState = drawableOverride,
            animationSpec = tween(durationMillis = 180),
            label = "brandWordmarkCrossfade"
        ) { currentDrawable ->
            BrandWordmark(
                modifier = Modifier.height(height),
                contentDescription = contentDescription,
                contentScale = ContentScale.Fit,
                drawableOverride = currentDrawable
            )
        }
    }
}
