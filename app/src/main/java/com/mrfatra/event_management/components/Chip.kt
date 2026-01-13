package com.mrfatra.event_management.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.border
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.secondary
import com.mrfatra.event_management.ui.themes.surface

data class ChipColors(
    val background: Color = surface,
    val border: Color = com.mrfatra.event_management.ui.themes.border,
    val selectedBackground: Color,
    val selectedBorder: Color,
    val selectedTextColor: Color = primary,
    val text: Color = primary
)

@Composable
fun FilterChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    colors: ChipColors? = null,
) {
    val resolvedColors = colors ?: ChipColors(
        background = surface,
        border = border,
        selectedBackground = secondary,
        selectedBorder = primary,
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (selected) resolvedColors.selectedBackground else resolvedColors.background)
            .border(
                width = 1.dp,
                color = if (selected) resolvedColors.selectedBorder else resolvedColors.border,
                shape = RoundedCornerShape(20.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = Dimens.S30, vertical = Dimens.S10),
        contentAlignment = Alignment.Center
    ) {
        BaseText(
            text = text,
            color = if (selected) resolvedColors.selectedTextColor else resolvedColors.text,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
