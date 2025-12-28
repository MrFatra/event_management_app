package com.mrfatra.event_management.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.mrfatra.event_management.R

// Set of Material typography styles to start with

val instrumentSans = FontFamily(
    Font(R.font.instrument_sans_regular, FontWeight.Normal),
    Font(R.font.instrument_sans_medium, FontWeight.Medium),
    Font(R.font.instrument_sans_semi_bold, FontWeight.SemiBold),
    Font(R.font.instrument_sans_bold, FontWeight.Bold),
    Font(R.font.instrument_sans_italic, FontWeight.Normal, FontStyle.Italic),
    Font(R.font.instrument_sans_medium_italic, FontWeight.Medium, FontStyle.Italic),
    Font(R.font.instrument_sans_semi_bold_italic, FontWeight.SemiBold, FontStyle.Italic),
    Font(R.font.instrument_sans_bold_italic, FontWeight.Bold, FontStyle.Italic),
)

val instrumentSansBase = TextStyle(
    fontFamily = instrumentSans,
    color = text
)
