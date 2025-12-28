package com.mrfatra.event_management.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.IconWithLabel
import com.mrfatra.event_management.components.PrimaryButton
import com.mrfatra.event_management.components.core.BaseTextSecondary
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.components.core.TextSmall
import com.mrfatra.event_management.ui.theme.Dimens
import com.mrfatra.event_management.ui.theme.gradientBlue
import com.mrfatra.event_management.ui.theme.secondary
import com.mrfatra.event_management.ui.theme.success500
import com.mrfatra.event_management.ui.theme.surface
import com.mrfatra.event_management.ui.theme.warning100
import com.mrfatra.event_management.ui.theme.warning500

@Composable
fun EventDetailScreen(
    id: String,
    navController: NavController
) {
    val scrollState = rememberScrollState()

    var favorite by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(bottom = 88.dp) // space for button
        ) {

//            TOP
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens.S20),
                contentAlignment = Alignment.Center
            ) {

                Icon(
                    painter = painterResource(R.drawable.ic_back),
                    contentDescription = "Back",
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .size(24.dp)
                        .clickable { navController.popBackStack() }
                )

                TextHead("Detail Event")
            }

//            HERO IMAGE
            Box(
                modifier = Modifier
                    .width(360.dp)
                    .height(385.dp)
                    .clip(
                        RoundedCornerShape(
                            topEnd = Dimens.S35,
                            bottomEnd = Dimens.S35
                        )
                    )
                    .background(gradientBlue)
                    .padding(Dimens.S20)
            ) {
                Surface(
                    shape = RoundedCornerShape(100),
                    color = secondary,
                    modifier = Modifier.align(Alignment.TopEnd)
                ) {
                    TextSmall(
                        "Webinar",
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }

//            CONTENT
            Column(
                modifier = Modifier.padding(Dimens.S20),
                verticalArrangement = Arrangement.spacedBy(Dimens.S20)
            ) {

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(Dimens.S5)) {
                        TextHead("Webinar AI 2025")

                        Spacer(modifier = Modifier.height(Dimens.S5))

                        IconWithLabel("Universitas Kuningan", R.drawable.ic_location)
                        IconWithLabel("14 Desember 2025", R.drawable.ic_calendar)
                        IconWithLabel("09:00 WIB", R.drawable.ic_clock)
                    }

                    Surface(
                        shape = RoundedCornerShape(100),
                        color = warning100,
                        modifier = Modifier.clickable(
                            indication = null,
                            interactionSource = remember { MutableInteractionSource() }
                        ) {
                            favorite = !favorite
                        }
                    ) {
                        Icon(
                            painter = painterResource(if (favorite) R.drawable.ic_start_checked else R.drawable.ic_star),
                            contentDescription = "Favorite",
                            tint = warning500,
                            modifier = Modifier
                                .padding(Dimens.S10)
                                .size(Dimens.iconRegularSize)
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    TextHead("Pembicara:")

                    BaseTextSecondary("1. Muhammad Ramadhan Fatra")
                    BaseTextSecondary("2. Garin Ravindra")
                    BaseTextSecondary("3. Beluga Van Deven")
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    TextHead("Deskripsi Acara:")

                    BaseTextSecondary(
                        "Pembahasan tren AI terbaru mulai dari generative AI, " +
                                "machine learning, hingga implementasi AI di dunia kerja dan startup. " +
                                "Acara ini akan membahas use case nyata, tools populer, dan insight langsung dari praktisi berpengalaman."
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    TextHead("Keuntungan:")

                    IconWithLabel("E-Certificate", R.drawable.ic_check, color = success500)
                    IconWithLabel("Koneksi", R.drawable.ic_check, color = success500)
                    IconWithLabel("Merchandise", R.drawable.ic_check, color = success500)
                    IconWithLabel("Doorprize", R.drawable.ic_check, color = success500)
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.BottomCenter
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(surface),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PrimaryButton(
                    text = "Daftar Sekarang",
                    onClick = { /* TODO */ },
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = Dimens.S20, vertical = Dimens.S15)
                )

                Spacer(modifier = Modifier.width(Dimens.S10))

                Icon(
                    painter = painterResource(R.drawable.ic_share),
                    contentDescription = "Share",
                    modifier = Modifier
                        .padding(end = Dimens.S20)
                        .size(24.dp),
                )
            }
        }
    }
}