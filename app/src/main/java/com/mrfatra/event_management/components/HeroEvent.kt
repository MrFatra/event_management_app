package com.mrfatra.event_management.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.components.core.TextSmall
import com.mrfatra.event_management.models.event.Event
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.gradientBlue
import com.mrfatra.event_management.ui.themes.secondary
import com.mrfatra.event_management.ui.themes.surface
import com.mrfatra.event_management.ui.themes.tertiary
import com.mrfatra.event_management.utils.EventFilter
import com.mrfatra.event_management.utils.dateFormat
import com.mrfatra.event_management.utils.timeFormat
import com.mrfatra.event_management.utils.titlecase

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HeroEvent(
    event: Event,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .width(360.dp)
            .height(385.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(topStart = Dimens.S35, bottomStart = Dimens.S35),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Box(
            modifier = Modifier
                .background(gradientBlue)
                .fillMaxSize()
                .padding(Dimens.S20)
        ) {
            Column(
                modifier = Modifier.align(Alignment.TopStart)
            ) {
                Surface(
                    shape = RoundedCornerShape(100),
                    color = secondary,
                ) {
                    TextSmall(event.event_type.titlecase())
                }
            }

            Column(
                verticalArrangement = Arrangement.spacedBy(Dimens.S10),
                modifier = Modifier
                    .align(Alignment.BottomStart)
            ) {
                TextHead(event.title, color = surface)
                BaseText(event.description ?: "", color = tertiary)

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S5)) {
                    IconWithLabel(
                        if (event.is_online && event.location.isNullOrEmpty()) "Online" else event.location
                            ?: "Unknown", R.drawable.ic_location, color = tertiary
                    )

                    IconWithLabel(
                        dateFormat(event.start_date),
                        R.drawable.ic_calendar,
                        color = tertiary
                    )

                    IconWithLabel(
                        timeFormat(event.start_time),
                        R.drawable.ic_clock,
                        color = tertiary
                    )
                }

                PrimaryButton(
                    enabled = !event.is_registered,
                    text = if (event.is_registered) "Terdaftar" else "Daftar",
                    onClick = onClick,
                    modifier = Modifier.width(Dimens.buttonWidth)
                )
            }
        }
    }
}
