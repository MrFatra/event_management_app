package com.mrfatra.event_management.components.core

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.ui.themes.instrumentSansBase

@Composable
fun TextHead(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = com.mrfatra.event_management.ui.themes.text,
    style: TextStyle = instrumentSansBase,
    textAlign: TextAlign = TextAlign.Start,
) {
    BaseText(
        text = text,
        modifier = modifier,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = color,
        textAlign = textAlign,
        style = style
    )
}
