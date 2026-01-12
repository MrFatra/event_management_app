package com.mrfatra.event_management.models

data class BaseErrorResponse(
    val success: Boolean?,
    val message: String?,
    val errors: Map<String, List<String>>?,
    val reason: String?
)
