package com.metrolist.android.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.unit.dp
import com.metrolist.shared.ui.utils.toPolygonShape

internal fun ColorScheme.withExpressiveOpacity(
    backgroundOpacity: Float,
    cardOpacity: Float,
): ColorScheme =
    copy(
        background = background.copy(alpha = backgroundOpacity),
        surface = surface.copy(alpha = backgroundOpacity),
        surfaceDim = surfaceDim.copy(alpha = backgroundOpacity),
        surfaceBright = surfaceBright.copy(alpha = backgroundOpacity),
        surfaceContainerLowest = surfaceContainerLowest.copy(alpha = cardOpacity),
        surfaceContainerLow = surfaceContainerLow.copy(alpha = cardOpacity),
        surfaceContainer = surfaceContainer.copy(alpha = cardOpacity),
        surfaceContainerHigh = surfaceContainerHigh.copy(alpha = cardOpacity),
        surfaceContainerHighest = surfaceContainerHighest.copy(alpha = cardOpacity),
        surfaceVariant = surfaceVariant.copy(alpha = cardOpacity),
    )

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
internal fun ExpressiveBackdrop(
    colors: ColorScheme,
    content: @Composable () -> Unit,
) {
    // Only the decorative layer is blurred; text, controls and hit targets stay sharp.
    Box(Modifier.fillMaxSize().background(colors.background).clipToBounds()) {
        Box(Modifier.matchParentSize().blur(40.dp)) {
            Box(
                Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = 90.dp, y = (-60).dp)
                    .size(360.dp)
                    .background(colors.primary.copy(alpha = 0.35f), MaterialShapes.Cookie9Sided.toPolygonShape()),
            )
            Box(
                Modifier
                    .align(Alignment.CenterStart)
                    .offset(x = (-120).dp)
                    .size(320.dp)
                    .background(colors.tertiary.copy(alpha = 0.28f), MaterialShapes.Clover4Leaf.toPolygonShape()),
            )
            Box(
                Modifier
                    .align(Alignment.BottomEnd)
                    .offset(x = 70.dp, y = 90.dp)
                    .size(400.dp)
                    .background(colors.secondary.copy(alpha = 0.3f), MaterialShapes.SoftBurst.toPolygonShape()),
            )
        }
        content()
    }
}
