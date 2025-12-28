package com.mrfatra.event_management.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.components.core.TextTitle
import com.mrfatra.event_management.ui.theme.Dimens
import com.mrfatra.event_management.ui.theme.primary
import com.mrfatra.event_management.ui.theme.secondary
import com.mrfatra.event_management.ui.theme.surface
import com.mrfatra.event_management.ui.theme.tertiary
import com.mrfatra.event_management.ui.theme.textForeground

@Composable
fun CardX() {
    Card(
        shape = RoundedCornerShape(Dimens.S20),
        colors = CardDefaults.cardColors(containerColor = surface)
    ) {
        Row(
            modifier = Modifier.height(IntrinsicSize.Min)
        ) {
            Box(
                modifier = Modifier
                    .width(120.dp)
                    .fillMaxHeight()
                    .background(primary),
                contentAlignment = Alignment.Center
            ) {
                TextHead(
                    "DES\n14",
                    color = surface,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens.S10),
                verticalArrangement = Arrangement.spacedBy(Dimens.S15)
            ) {
                IconWithLabel("Universitas Kuningan", R.drawable.ic_location)

                Column {
                    TextTitle("Webinar AI 2025")
                    BaseTextSecondary("Pembahasan tren AI terbaru")
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    BaseText("09:00 WIB")
                    BaseText("Rp. 15.000")
                }
            }
        }
    }
}