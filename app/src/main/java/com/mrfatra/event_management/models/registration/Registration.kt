package com.mrfatra.event_management.models.registration

import com.mrfatra.event_management.models.Payment
import com.mrfatra.event_management.models.event.Event

data class Registration (
    val id: Int,
    val status: String,
    val event: Event?,
    val payment: Payment,
    val created_at: String,
    val updated_at: String,
)