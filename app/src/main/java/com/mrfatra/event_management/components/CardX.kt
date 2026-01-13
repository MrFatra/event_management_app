package com.mrfatra.event_management.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.components.core.TextTitle
import com.mrfatra.event_management.models.event.Event
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.ui.themes.primary
import com.mrfatra.event_management.ui.themes.surface
import com.mrfatra.event_management.utils.formatIDR
import com.mrfatra.event_management.utils.timeFormat
import com.mrfatra.event_management.utils.titlecase
import com.mrfatra.event_management.utils.yearDateFormat

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun CardX(
    event: Event,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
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
                    yearDateFormat(event.start_date),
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
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconWithLabel(event.location ?: "Online", R.drawable.ic_location)
                    BaseTextSecondary(event.event_type.titlecase())
                }

                Column {
                    TextTitle(event.title)
                    BaseTextSecondary(event.description ?: "")
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconWithLabel(timeFormat(event.start_time), R.drawable.ic_clock)
                    val priceLabel = if (event.price == 0) "Gratis" else {
                        formatIDR(event.price.toLong())
                    }
                    BaseText(priceLabel)
                }
            }
        }
    }
}
