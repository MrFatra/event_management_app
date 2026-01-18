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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.mrfatra.event_management.R
import com.mrfatra.event_management.components.CardX
import com.mrfatra.event_management.components.ChipColors
import com.mrfatra.event_management.components.FilterChip
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.presentations.RegistrationViewModel
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.utils.RegistrationFilter
import com.mrfatra.event_management.utils.Resource

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TicketScreen(
    navController: NavController,
    viewModel: RegistrationViewModel = viewModel(factory = RegistrationViewModel.Factory)
) {
    val state by viewModel.state.collectAsState()
    val registrationsList by viewModel.registrationsList.collectAsState()
    val isLoadingMore by viewModel.isLoadingMore.collectAsState()

    val listState = rememberLazyListState()
    var selectedFilter by remember { mutableStateOf(RegistrationFilter.ALL) }

    val onFilterSelected = { filter: RegistrationFilter ->
        selectedFilter = filter
    }

    LaunchedEffect(selectedFilter) {
        viewModel.loadRegistrations(selectedFilter, isRefresh = true)
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 88.dp) // space for bottom navigation if any
        ) {
            // TOP HEADER
            item {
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
            }

            // FILTER SECTION
            item {
                Column(
                    modifier = Modifier.padding(horizontal = Dimens.S20),
                    verticalArrangement = Arrangement.spacedBy(Dimens.S20)
                ) {
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(Dimens.S10)
                    ) {
                        items(RegistrationFilter.entries.toTypedArray()) { filter ->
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
                    Spacer(modifier = Modifier.height(0.dp))
                }
            }

            // LOADING/ERROR INITIAL STATE
            if (state is Resource.Loading && registrationsList.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            } else if (state is Resource.Error && registrationsList.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.S20),
                        contentAlignment = Alignment.Center
                    ) {
                        BaseText(text = (state as Resource.Error).message!!)
                    }
                }
            } else if (registrationsList.isEmpty() && state is Resource.Success) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.S20),
                        contentAlignment = Alignment.Center
                    ) {
                        BaseText(text = "Belum ada tiket")
                    }
                }
            } else {
                // LIST OF TICKETS
                itemsIndexed(registrationsList) { index, registration ->
                    // Infinite Scroll Trigger
                    if (index >= registrationsList.size - 1 && !isLoadingMore) {
                        LaunchedEffect(Unit) {
                            viewModel.loadRegistrations(selectedFilter, isRefresh = false)
                        }
                    }

                    Box(
                        modifier = Modifier.padding(horizontal = Dimens.S20, vertical = Dimens.S10)
                            .clickable {
                                navController.navigate(Route.EVENT_DETAIL + registration.event?.id)
                            }
                    ) {
                        CardX(
                            event = registration.event!!
                        )
                    }
                }
            }

            // LOADING MORE INDICATOR
            if (isLoadingMore) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.S20),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
        }
    }
}
