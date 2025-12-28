package com.mrfatra.event_management.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.CardX
import com.mrfatra.event_management.components.ChipColors
import com.mrfatra.event_management.components.FilterChip
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.ui.theme.Dimens
import com.mrfatra.event_management.utils.RegistrationFilter

@Composable
fun TicketScreen(navController: NavController) {

    val scrollState = rememberScrollState()

    var selectedFilter by remember { mutableStateOf(RegistrationFilter.ALL) }

    val onFilterSelected = { filter: RegistrationFilter ->
        selectedFilter = filter
    }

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
                        .clickable { navController.popBackStack() })

                TextHead("Tiket Anda")
            }

            Column(
                modifier = Modifier.padding(Dimens.S20),
                verticalArrangement = Arrangement.spacedBy(Dimens.S20)
            ) {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(Dimens.S10)
                ) {
                    items(RegistrationFilter.values()) { filter ->
                        FilterChip(
                            text = filter.label,
                            selected = selectedFilter == filter,
                            onClick = { onFilterSelected(filter) },
                            colors = ChipColors(
                                selectedBackground = filter.background,
                                selectedBorder = filter.border,
                                selectedTextColor = filter.textColor
                            )
                        )
                    }
                }

//            LIST OF CARDS
                Column(verticalArrangement = Arrangement.spacedBy(Dimens.S20)) {
                    CardX()
                    CardX()
                    CardX()
                    CardX()
                    CardX()
                    CardX()
                    CardX()
                    CardX()
                }
            }
        }
    }
}