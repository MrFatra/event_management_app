package com.mrfatra.event_management.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.ui.theme.Dimens
import com.mrfatra.event_management.utils.getCurrentDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HeaderUser(name: String) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(Dimens.S15),
        verticalAlignment = Alignment.CenterVertically
    ) {
        InitialAvatar(name = name)
        Column(verticalArrangement = Arrangement.spacedBy(Dimens.S5)) {
            TextHead(text = "Hello, $name")
            BaseTextSecondary(getCurrentDate())
        }
    }
}