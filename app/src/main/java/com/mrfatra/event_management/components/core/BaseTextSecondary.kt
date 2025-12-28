package com.mrfatra.event_management.components.core

import androidx.compose.runtime.Composable
import com.mrfatra.event_management.ui.theme.textForeground

@Composable
fun BaseTextSecondary(text: String) {
    BaseText(
        text = text,
        color = textForeground,
    )
}