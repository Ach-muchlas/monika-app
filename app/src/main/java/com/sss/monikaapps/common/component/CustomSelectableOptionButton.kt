package com.sss.monikaapps.common.component

import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CustomSelectableOptionButton(
    text: String,
    isSelected: Boolean,
    modifier: Modifier = Modifier,
    selectedColors: List<Color> = listOf(
        Color(0xFF5ED293),
        Color(0xFF27AE60),
        Color(0xFF1E8449)
    ),
    onClick: () -> Unit,
) {
    if (isSelected) {
        CustomPrimaryButton(
            modifier = modifier.height(48.dp),
            text = text,
            contentColor = Color.White,
            colors = selectedColors,
            onClick = onClick
        )
    } else {
        CustomOutlineButton(
            modifier = modifier.height(48.dp),
            text = text,
            contentColor = Color(0xFF4A4A4A),
            borderColor = Color(0xFFD5C4B8),
            backgroundColor = Color.White,
            onClick = onClick
        )
    }
}