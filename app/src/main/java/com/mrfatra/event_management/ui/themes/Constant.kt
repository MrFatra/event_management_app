package com.mrfatra.event_management.ui.themes

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush

val gradientBlue = Brush.linearGradient(
    colors = listOf(primary, primaryGradient),
    start = Offset.Zero,
    end = Offset.Infinite
)