package com.mrfatra.event_management.components.core

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.ui.themes.textForeground

@Composable
fun BaseTextSecondary(
    text: String,
    fontWeight: FontWeight = FontWeight.SemiBold,
    fontSize: TextUnit = 12.sp,
    textAlign: TextAlign = TextAlign.Left,
) {
    BaseText(
        text = text,
        color = textForeground,
        fontWeight = fontWeight,
        fontSize = fontSize,
        textAlign = textAlign
    )
}