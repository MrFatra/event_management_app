package com.mrfatra.event_management.utils

import androidx.compose.ui.graphics.Color
import com.mrfatra.event_management.ui.theme.background
import com.mrfatra.event_management.ui.theme.error100
import com.mrfatra.event_management.ui.theme.error500
import com.mrfatra.event_management.ui.theme.error900
import com.mrfatra.event_management.ui.theme.primary
import com.mrfatra.event_management.ui.theme.secondary
import com.mrfatra.event_management.ui.theme.success100
import com.mrfatra.event_management.ui.theme.success500
import com.mrfatra.event_management.ui.theme.success900
import com.mrfatra.event_management.ui.theme.warning100
import com.mrfatra.event_management.ui.theme.warning500
import com.mrfatra.event_management.ui.theme.warning900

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
    ATTENDED("Diikuti", "attended", background = success100, textColor = success900, border = success500),
    CANCELLED("Dibatalkan", "cancelled", background = error100, textColor = error900, border = error500);

    companion object {
        fun fromApi(value: String?): RegistrationFilter {
            return values().find { it.apiValue == value } ?: ALL
        }
    }
}