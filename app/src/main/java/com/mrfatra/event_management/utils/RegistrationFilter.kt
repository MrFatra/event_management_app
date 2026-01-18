package com.mrfatra.event_management.utils

import androidx.compose.ui.graphics.Color
import com.mrfatra.event_management.ui.themes.error100
import com.mrfatra.event_management.ui.themes.error500
import com.mrfatra.event_management.ui.themes.error900
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.secondary
import com.mrfatra.event_management.ui.themes.success100
import com.mrfatra.event_management.ui.themes.success500
import com.mrfatra.event_management.ui.themes.success900
import com.mrfatra.event_management.ui.themes.warning100
import com.mrfatra.event_management.ui.themes.warning500
import com.mrfatra.event_management.ui.themes.warning900

enum class RegistrationFilter(
    val label: String,
    val apiValue: String?,
    val background: Color,
    val textColor: Color,
    val border: Color,
) {
    ALL("Semua", null, background = secondary, textColor = primary, border = primary),
    PENDING("Menunggu", "pending", background = warning100, textColor = warning900, border = warning500),
    REGISTERED("Terdaftar", "registered", background = secondary, textColor = primary, border = primary),
    ATTENDED("Diikuti", "attended", background = success100, textColor = success900, border = success500);
//    CANCELLED("Dibatalkan", "cancelled", background = error100, textColor = error900, border = error500);

    companion object {
        fun fromApi(value: String?): RegistrationFilter {
            return values().find { it.apiValue == value } ?: ALL
        }
    }
}