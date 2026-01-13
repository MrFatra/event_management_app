package com.mrfatra.event_management.components.core

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.ui.themes.instrumentSansBase

@Composable
fun BaseText(
    text: String,
    modifier: Modifier = Modifier,
    fontSize: TextUnit = 10.sp,
    color: Color = com.mrfatra.event_management.ui.themes.text,
    fontWeight: FontWeight = FontWeight.SemiBold,
    textAlign: TextAlign = TextAlign.Start,
    style: TextStyle = instrumentSansBase,
) {
    Text(
        text = text,
        modifier = modifier,
        style = style.copy(
            color = color,
            fontSize = fontSize,
            fontWeight = fontWeight,
            textAlign = textAlign
        )
    )
}
