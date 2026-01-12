package com.mrfatra.event_management.models

data class Paginated<T>(
    val current_page: Int,
    val data: List<T>,
    val last_page: Int,
    val total: Int
)
