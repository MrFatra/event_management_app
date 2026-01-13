package com.mrfatra.event_management.models.event

data class EventSpeaker(
    val id: Int,
    val name: String,
    val bio: String?,
    val photo: String?,
)