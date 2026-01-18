package com.mrfatra.event_management.models

data class Payment(
    val id: Int,
    val order_id: String,
    val amount: Int,
    val status: String,
)