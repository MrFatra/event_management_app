package com.mrfatra.event_management.models

data class Paginated<T>(
    val data: List<T>,
    val next_cursor: String?,
    val prev_cursor: String?,
)
