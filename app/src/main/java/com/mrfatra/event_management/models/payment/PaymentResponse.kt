package com.mrfatra.event_management.models.payment

data class PaymentResponse(
    val snap_token: String,
    val payment: PaymentData
)

data class PaymentData(
    val id: Int,
    val registration_id: String,
    val order_id: String,
    val amount: Int,
    val created_at: String,
    val updated_at: String
)
