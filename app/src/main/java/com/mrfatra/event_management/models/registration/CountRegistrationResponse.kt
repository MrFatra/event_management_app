package com.mrfatra.event_management.models.registration

data class CountRegistrationResponse (
    val pending: Int,
    val registered: Int,
    val attended: Int,
)