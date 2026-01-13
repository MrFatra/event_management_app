package com.mrfatra.event_management.models.event

import com.mrfatra.event_management.models.User

data class EventRating(
    val id: Int,
    val rating: Int,
    val comment: String?,
    val user: User
)
