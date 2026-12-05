package com.sss.monikaapps.common.component

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.sss.monikaapps.common.exention.UiExtension.singleClick
import com.sss.monikaapps.common.theme.Dimens


@Composable
fun CustomRoundedIconContainer(
    modifier: Modifier = Modifier,
    size: Dp = 44.dp,
    onClick: () -> Unit,
    content: @Composable BoxScope.() -> Unit
) {
    CustomPressableCard(
        modifier = modifier.size(size),
        shape = CircleShape,
        backgroundBrush = Brush.verticalGradient(
            listOf(Color.White, Color(0xFFFCFAF8))
        ),
        borderBrush = Brush.verticalGradient(
            listOf(Color(0xFFF0E6DF), Color(0xFFDCD0C7))
        ),
        onClick = onClick
    ) {
        content()
    }
}
