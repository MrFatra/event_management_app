package com.mrfatra.event_management.models.register

data class RegisterRequest(
    val email: String,
    val name: String,
    val password: String,
)