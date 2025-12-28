package com.mrfatra.event_management.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.mrfatra.event_management.components.CardX
import com.mrfatra.event_management.components.FilterChip
import com.mrfatra.event_management.components.HeaderUser
import com.mrfatra.event_management.components.HeroEvent
import com.mrfatra.event_management.components.HeroEventProps
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.ui.theme.Dimens
import com.mrfatra.event_management.utils.EventFilter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(navController: NavController) {

    val scrollState = rememberScrollState()

    var selectedFilter by remember {
        mutableStateOf(EventFilter.ALL)
    }

    val onFilterSelected = { filter: EventFilter ->
        selectedFilter = filter
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
//            .padding(innerPadding)
            .verticalScroll(scrollState)
            .padding(vertical = Dimens.S20)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = Dimens.S20),
        ) {
            HeaderUser("Ramadhan Fatra")
            Spacer(modifier = Modifier.height(Dimens.S45))
            TextHead("Event Terbaru")
        }

        Spacer(modifier = Modifier.height(Dimens.S20))

        Box(
            modifier = Modifier.fillMaxWidth()  // Box dengan lebar penuh
        ) {
            HeroEvent(
                event = HeroEventProps(
                    type = EventFilter.WORKSHOP,
                    title = "Workshop Android Kotlin",
                    location = "Universitas Kuningan",
                    date = "10 Desember 2025",
                    time = "10:00 WIB",
                    onClick = {}
                ),
                modifier = Modifier.align(Alignment.TopEnd) // posisikan ke kanan
            )
        }

        Spacer(modifier = Modifier.height(Dimens.S45))

        Column(
            modifier = Modifier.padding(horizontal = Dimens.S20),
            verticalArrangement = Arrangement.spacedBy(Dimens.S20)
        ) {
            TextHead("Jelajahi Event Lainnya")

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(Dimens.S10),
            ) {
                items(EventFilter.values()) { filter ->
                    FilterChip(
                        text = filter.label,
                        selected = selectedFilter == filter,
                        onClick = { onFilterSelected(filter) }
                    )
                }
            }

            Box(
                modifier = Modifier.clickable {
                    navController.navigate(Route.EVENT_DETAIL + "1")
                }
            ) {
                CardX()
            }
        }
    }
}