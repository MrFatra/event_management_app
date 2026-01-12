package com.mrfatra.event_management.models.login

import com.mrfatra.event_management.models.User

data class LoginResponse (
    val user : User,
    val token: String,
)
