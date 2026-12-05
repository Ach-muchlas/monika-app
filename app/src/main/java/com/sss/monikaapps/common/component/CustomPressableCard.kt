package com.sss.monikaapps.common.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp
import com.sss.monikaapps.common.exention.UiExtension.singleClick

@Composable
fun CustomPressableCard(
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    shape: Shape = RoundedCornerShape(16.dp),
    backgroundBrush: Brush = Brush.verticalGradient(
        colors = listOf(
            Color.White.copy(alpha = 0.25f),
            Color.Transparent
        )
    ),
    borderBrush: Brush? = null,
    onClick: () -> Unit,
    content: @Composable BoxScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed && enabled) 0.95f else 1f,
        label = "card_scale"
    )

    val alpha by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.5f,
        label = "card_alpha"
    )

    // Warna bayangan cokelat-abu gelap yang kontras di atas 0xFFF7EFEA
    val dropShadowColor = Color(0xFF3E2B1E)

    Box(
        modifier = modifier
            .scale(scale)
            .alpha(alpha)
            // 1. Custom Directional Drop Shadow (digeser ke bawah agar efek timbulnya nyata)
            .drawBehind {
                val shadowOffsetY = if (isPressed) 1.dp.toPx() else 2.dp.toPx()
                val shadowRadius =
                    (size.maxDimension / 2f) + if (isPressed) 1.5.dp.toPx() else 3.5.dp.toPx()
                val shadowCenter = Offset(x = center.x, y = center.y + shadowOffsetY)

                drawCircle(
                    brush = Brush.radialGradient(
                        0.0f to dropShadowColor.copy(alpha = if (isPressed) 0.12f else 0.20f),
                        0.72f to dropShadowColor.copy(alpha = if (isPressed) 0.06f else 0.11f),
                        1.0f to Color.Transparent,
                        center = shadowCenter,
                        radius = shadowRadius
                    ),
                    radius = shadowRadius,
                    center = shadowCenter
                )
            }
            // 2. Elevation shadow bawaan untuk halusinasi tepi
            .shadow(
                elevation = if (isPressed) 2.dp else 6.dp,
                shape = shape,
                ambientColor = dropShadowColor.copy(alpha = 0.25f),
                spotColor = dropShadowColor.copy(alpha = 0.35f)
            )
            .clip(shape)
            .background(backgroundBrush)
            .then(
                if (borderBrush != null) {
                    Modifier.border(width = 0.7.dp, brush = borderBrush, shape = shape)
                } else {
                    Modifier
                }
            )
            .singleClick(
                enabled = enabled,
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}