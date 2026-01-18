package com.mrfatra.event_management.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.mrfatra.event_management.components.CardX
import com.mrfatra.event_management.components.FilterChip
import com.mrfatra.event_management.components.HeaderUser
import com.mrfatra.event_management.components.HeroEvent
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.models.User
import com.mrfatra.event_management.presentations.AuthViewModel
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.ui.themes.Dimens
import com.mrfatra.event_management.utils.EventFilter
import com.mrfatra.event_management.utils.Resource
import com.mrfatra.event_management.presentations.EventViewModel
import com.mrfatra.event_management.stores.TokenDataStore
import kotlinx.coroutines.flow.first

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HomeScreen(
    navController: NavController,
    eventViewModel: EventViewModel = viewModel(factory = EventViewModel.Factory),
    authViewModel: AuthViewModel = viewModel(factory = AuthViewModel.Factory)
) {
    val context = LocalContext.current
    val state by eventViewModel.state.collectAsState()
    val filteredState by eventViewModel.filteredState.collectAsState()
    val logoutState by authViewModel.logoutState.collectAsState()
    val tokenDataStore = remember { TokenDataStore(context) }
    var user by remember { mutableStateOf<User?>(null) }

    LaunchedEffect(Unit) { user = tokenDataStore.userData.first() }

    val listState = rememberLazyListState()
    var selectedFilter by remember { mutableStateOf(EventFilter.ALL) }
    val filteredData = (filteredState as? Resource.Success)?.data?.events?.data ?: emptyList()

    val onFilterSelected = { filter: EventFilter -> selectedFilter = filter }

    LaunchedEffect(listState) {
        snapshotFlow { listState.layoutInfo.visibleItemsInfo.lastOrNull()?.index }
            .collect { lastVisibleIndex ->
                val totalItems = listState.layoutInfo.totalItemsCount
                if (lastVisibleIndex != null && lastVisibleIndex >= totalItems - 3) {
                    eventViewModel.loadNextPage(selectedFilter)
                }
            }
    }

    LaunchedEffect(Unit) { eventViewModel.loadEvents() }
    LaunchedEffect(selectedFilter) {
        eventViewModel.loadEventsByQuery(
            selectedFilter,
            reset = true
        )
    }
    LaunchedEffect(logoutState) {
        if (logoutState is Resource.Success) {
            navController.navigate(Route.LOGIN) {
                popUpTo(Route.HOME) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    LazyColumn(
        state = listState,
        modifier = Modifier
            .fillMaxSize()
    ) {

        // Header User
        item {
            Box(
                modifier = Modifier
                    .padding(horizontal = Dimens.S20)
                    .padding(top = Dimens.S20, bottom = Dimens.S45)
            ) {
                HeaderUser(
                    name = user?.name ?: "Guest",
                    loading = logoutState is Resource.Loading,
                    isLoggedIn = user != null,
                    navController = navController,
                    logoutAction = { authViewModel.logout() }
                )
            }
        }

        // Event Terbaru
        when (val resource = state) {
            is Resource.Loading -> item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = Alignment.Center
                ) { CircularProgressIndicator() }
            }

            is Resource.Error -> item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.S20),
                    contentAlignment = Alignment.Center
                ) { BaseText(text = resource.message!!) }
            }

            is Resource.Success -> {
                val data = resource.data

                item {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = Dimens.S20)
                            .padding(bottom = Dimens.S20)
                    ) { TextHead("Event Terbaru") }
                }

                data.upcoming?.let { upcoming ->
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                        ) {
                            HeroEvent(
                                modifier = Modifier.align(Alignment.TopEnd),
                                event = upcoming,
                                onClick = { navController.navigate(Route.EVENT_DETAIL + upcoming.id) },
                            )
                        }
                        Spacer(modifier = Modifier.height(Dimens.S45))
                    }
                } ?: item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.S20),
                        contentAlignment = Alignment.Center
                    ) { BaseText(text = "Tidak ada event terbaru untuk saat ini 😪") }
                }
            }

            Resource.Idle -> {}
        }

        // Filter Chips
        item {
            Column(modifier = Modifier.padding(horizontal = Dimens.S20)) {
                TextHead("Jelajahi Event Lainnya")
                Spacer(modifier = Modifier.height(Dimens.S20))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(Dimens.S10)) {
                    items(EventFilter.entries) { filter ->
                        FilterChip(
                            text = filter.label,
                            selected = selectedFilter == filter,
                            onClick = { onFilterSelected(filter) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(Dimens.S20))
            }
        }

        // CardX list (filtered events)
        if (filteredData.isEmpty() && filteredState is Resource.Success) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.S20),
                    contentAlignment = Alignment.Center
                ) { BaseText(text = "Tidak ada data") }
            }
        } else {
            items(filteredData) { event ->
                CardX(
                    event = event,
                    modifier = Modifier
                        .padding(horizontal = Dimens.S20)
                        .padding(bottom = Dimens.S20)
                        .clickable { navController.navigate(Route.EVENT_DETAIL + event.id) }
                )
            }

            // Loader di bawah saat infinite scroll
            if (eventViewModel.isLoadingMore) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.S15),
                        contentAlignment = Alignment.Center
                    ) { CircularProgressIndicator() }
                }
            }
        }
    }
}
