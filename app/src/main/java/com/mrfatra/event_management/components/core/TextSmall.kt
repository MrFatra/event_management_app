package com.mrfatra.event_management.components.core

import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.primary

@Composable
fun TextSmall(
    text: String,
    modifier: Modifier = Modifier.padding(vertical = Dimens.S5, horizontal = Dimens.S15),
    color: Color = primary
) {
    BaseText(
        text = text,
        fontSize = 8.sp,
        color = color,
        modifier = modifier,
        fontWeight = FontWeight.SemiBold
    )
}