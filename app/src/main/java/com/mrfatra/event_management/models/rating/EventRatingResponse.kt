package com.mrfatra.event_management.models.rating

data class EventRatingResponse (
    val id: Int,
    val event_id: Int,
    val rating: Int,
    val comment: String?,
)