package com.mrfatra.event_management.models.event

import com.mrfatra.event_management.models.Paginated

data class EventListResponse(
    val upcoming: Event?,
    val events: Paginated<Event>
)
