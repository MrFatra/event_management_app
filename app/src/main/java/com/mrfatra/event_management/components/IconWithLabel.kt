package com.mrfatra.event_management.components

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.textForeground

@Composable
fun IconWithLabel(label: String, icon: Int, color: Color = textForeground) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(id = icon),
            contentDescription = label,
            tint = color,
            modifier = Modifier.size(Dimens.S15)
        )
        Spacer(modifier = Modifier.width(Dimens.S5))
        BaseText(text = label, color = color)
    }
}