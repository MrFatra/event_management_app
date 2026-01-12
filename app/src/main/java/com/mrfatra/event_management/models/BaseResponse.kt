package com.mrfatra.event_management.models

data class BaseResponse<T>(
    val success: Boolean,
    val message: String,
    val data: T
)

