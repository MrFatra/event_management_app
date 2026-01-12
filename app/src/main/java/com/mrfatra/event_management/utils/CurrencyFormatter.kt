package com.mrfatra.event_management.utils

import java.text.NumberFormat
import java.util.Locale

fun formatIDR(amount: Number): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
    formatter.maximumFractionDigits = 0
    return formatter.format(amount.toLong()).replace("Rp", "Rp. ")
}