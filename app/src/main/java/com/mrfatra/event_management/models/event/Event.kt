package com.mrfatra.event_management.models.event

import com.mrfatra.event_management.models.registration.Registration

data class Event(
    val id: Int,
    val title: String,
    val description: String?,
    val event_type: String,
    val start_date: String,
    val end_date: String?,
    val start_time: String,
    val end_time: String?,
    val is_online: Boolean,
    val location: String?,
    val meeting_link: String?,
    val price: Int,
    val poster: String?,
    val benefits: List<String>?,
    val average_ratings: Int?,
    val ratings_count: Int?,
    val rated_by_user: Boolean,
    val is_registered: Boolean,
    val payable: Boolean,
    val registration: Registration?,
    val category: EventCategory,
    val speakers: List<EventSpeaker>,
    val ratings: List<EventRating>
)
