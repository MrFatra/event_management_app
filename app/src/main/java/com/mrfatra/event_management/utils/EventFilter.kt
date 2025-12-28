package com.mrfatra.event_management.utils

enum class EventFilter(
    val label: String,
    val apiValue: String?,
) {
    ALL("Semua", null),
    WORKSHOP("Workshop", "workshop"),
    SEMINAR("Seminar", "seminar"),
    WEBINAR("Webinar", "webinar");

    companion object {
        fun fromApi(value: String?): EventFilter {
            return values().find { it.apiValue == value } ?: ALL
        }
    }
}
