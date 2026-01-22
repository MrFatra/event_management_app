package com.mrfatra.event_management.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.mrfatra.event_management.components.CardX
import com.mrfatra.event_management.components.FilterChip
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.presentations.EventViewModel
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.utils.EventFilter
import com.mrfatra.event_management.utils.Resource

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ExploreScreen(
    navController: NavController,
    viewModel: EventViewModel = viewModel(factory = EventViewModel.Factory)
) {
    val state by viewModel.filteredState.collectAsState()
    var selectedFilter by remember { mutableStateOf(EventFilter.ALL) }
    val listState = rememberLazyListState()

    // Load initial data or when filter changes
    LaunchedEffect(selectedFilter) {
        viewModel.loadEventsByQuery(selectedFilter, reset = true)
    }

    // Pagination: detect if we are near the end of the list
    val shouldLoadMore = remember {
        derivedStateOf {
            val totalItemsCount = listState.layoutInfo.totalItemsCount
            val lastVisibleItemIndex = listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: 0
            lastVisibleItemIndex >= totalItemsCount - 2 && totalItemsCount > 0
        }
    }

    LaunchedEffect(shouldLoadMore.value) {
        if (shouldLoadMore.value) {
            viewModel.loadNextPage(selectedFilter)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = Dimens.S20)
    ) {
        TextHead(
            text = "Eksplor Event",
            modifier = Modifier.padding(horizontal = Dimens.S20)
        )

        // Filter Bar
        LazyRow(
            contentPadding = PaddingValues(horizontal = Dimens.S20, vertical = Dimens.S15),
            horizontalArrangement = Arrangement.spacedBy(Dimens.S10)
        ) {
            items(EventFilter.values()) { filter ->
                FilterChip(
                    text = filter.label,
                    selected = selectedFilter == filter,
                    onClick = { selectedFilter = filter }
                )
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            when (state) {
                is Resource.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                is Resource.Error -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        BaseText(text = (state as Resource.Error).message ?: "Terjadi kesalahan")
                    }
                }

                is Resource.Success -> {
                    val events = (state as Resource.Success).data.events.data
                    if (events.isEmpty()) {
                        BaseText(
                            text = "Tidak ada event ditemukan",
                            modifier = Modifier.align(Alignment.Center)
                        )
                    } else {
                        LazyColumn(
                            state = listState,
                            contentPadding = PaddingValues(
                                start = Dimens.S20,
                                end = Dimens.S20,
                                bottom = Dimens.S20
                            ),
                            verticalArrangement = Arrangement.spacedBy(Dimens.S15)
                        ) {
                            items(events) { event ->
                                CardX(
                                    event = event,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            navController.navigate("${Route.EVENT_DETAIL}${event.id}")
                                        }
                                )
                            }

                            if (viewModel.isLoadingMore) {
                                item {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(Dimens.S10),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        CircularProgressIndicator(modifier = Modifier.padding(16.dp))
                                    }
                                }
                            }
                        }
                    }
                }

                else -> {}
            }
        }
    }
}
