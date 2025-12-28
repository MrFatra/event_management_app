package com.mrfatra.event_management.components.core

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun TextTitle(text: String) {
    BaseText(
        text = text,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold
    )
}