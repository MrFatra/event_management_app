package com.mrfatra.event_management.utils

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun getCurrentDate(): String {
    val today = LocalDate.now()
    val formatter = DateTimeFormatter.ofPattern(
        "MMM dd, yyyy",
        Locale("id", "ID")
    )
    return today.format(formatter)
}

@RequiresApi(Build.VERSION_CODES.O)
fun yearDateFormat(date: String): String {
    val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    val outputFormatter = DateTimeFormatter.ofPattern(
        "MMM\ndd",
        Locale("id", "ID")
    )

    val localDate = LocalDate.parse(date, inputFormatter)

    return localDate.format(outputFormatter).uppercase()
}

@RequiresApi(Build.VERSION_CODES.O)
fun dateFormat(date: String): String {
    val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    val outputFormatter = DateTimeFormatter.ofPattern(
        "dd MMMM yyyy",
        Locale("id", "ID")
    )

    val localDate = LocalDate.parse(date, inputFormatter)

    return localDate.format(outputFormatter)
}


@RequiresApi(Build.VERSION_CODES.O)
fun timeFormat(time: String): String {
    val inputFormatter = DateTimeFormatter.ofPattern("HH:mm:ss")
    val outputFormatter = DateTimeFormatter.ofPattern("HH:mm")

    val localTime = LocalTime.parse(time, inputFormatter)
    return localTime.format(outputFormatter)
}