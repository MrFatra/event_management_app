package com.mrfatra.event_management.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.ui.themes.instrumentSansBase
import com.mrfatra.event_management.ui.themes.primary

@Composable
fun InitialAvatar(
    name: String,
    size: Dp = 48.dp,
    fontSize: TextUnit = 18.sp,
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(primary)
    ) {
        Text(
            text = name.first().uppercase(),
            color = Color.White,
            style = instrumentSansBase.copy(
                fontSize = fontSize,
                fontWeight = FontWeight.Bold
            )
        )
    }
}