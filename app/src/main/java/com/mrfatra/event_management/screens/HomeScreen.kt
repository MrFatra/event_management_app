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
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.mrfatra.event_management.components.HeroEventProps
import com.mrfatra.event_management.components.core.BaseText
import com.mrfatra.event_management.components.core.TextHead
import com.mrfatra.event_management.models.User
import com.mrfatra.event_management.presentations.AuthViewModel
import com.mrfatra.event_management.routes.Route
import com.mrfatra.event_management.ui.theme.Dimens
import com.mrfatra.event_management.utils.EventFilter
import com.mrfatra.event_management.utils.Resource
import com.mrfatra.event_management.presentations.EventViewModel
import com.mrfatra.event_management.store.TokenDataStore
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

    LaunchedEffect(Unit) {
        user = tokenDataStore.userData.first()
    }

    val scrollState = rememberScrollState()

    var selectedFilter by remember {
        mutableStateOf(EventFilter.ALL)
    }

    val onFilterSelected = { filter: EventFilter ->
        selectedFilter = filter
    }

    LaunchedEffect(Unit) {
        eventViewModel.loadEvents()
    }

    LaunchedEffect(selectedFilter) {
        eventViewModel.loadEventsByQuery(selectedFilter)
    }

    LaunchedEffect(logoutState) {
        if (logoutState is Resource.Success) {
            navController.navigate(Route.LOGIN) {
                popUpTo(Route.HOME) { inclusive = true }
                launchSingleTop = true
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(vertical = Dimens.S20)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = Dimens.S20),
        ) {
            HeaderUser(
                name = user?.name ?: "Guest",
                loading = logoutState is Resource.Loading,
                logoutAction = {
                    authViewModel.logout()
                })
            Spacer(modifier = Modifier.height(Dimens.S45))
        }

        when (val resource = state) {
            is Resource.Idle -> {}

            is Resource.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is Resource.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(Dimens.S20),
                    contentAlignment = Alignment.Center
                ) {
                    BaseText(text = resource.message!!)
                }
            }

            is Resource.Success -> {
                val data = resource.data

                Column(
                    modifier = Modifier.padding(horizontal = Dimens.S20),
                ) {
                    TextHead("Event Terbaru")
                }

                Spacer(modifier = Modifier.height(Dimens.S20))

                data.upcoming?.let { upcoming ->
                    Box(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        HeroEvent(
                            event = HeroEventProps(
                                type = EventFilter.fromApi(upcoming.event_type),
                                title = upcoming.title,
                                location = upcoming.location ?: "Online",
                                date = upcoming.start_date,
                                time = upcoming.start_time,
                                description = upcoming.description,
                                onClick = {
                                    navController.navigate(Route.EVENT_DETAIL + upcoming.id)
                                }
                            ),
                            modifier = Modifier.align(Alignment.TopEnd)
                        )
                    }
                } ?: run {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.S20),
                        contentAlignment = Alignment.Center
                    ) {
                        BaseText(text = "Tidak ada event terbaru untuk saat ini 😪")
                    }
                }

                Spacer(modifier = Modifier.height(Dimens.S45))

            }
        }
        // Bottom Content: Explore Events
        Column(
            modifier = Modifier.padding(horizontal = Dimens.S20),
            verticalArrangement = Arrangement.spacedBy(Dimens.S20)
        ) {
            TextHead("Jelajahi Event Lainnya")

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(Dimens.S10),
            ) {
                items(EventFilter.entries) { filter ->
                    FilterChip(
                        text = filter.label,
                        selected = selectedFilter == filter,
                        onClick = { onFilterSelected(filter) }
                    )
                }
            }
            when (val resource = filteredState) {
                is Resource.Idle -> {}

                is Resource.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(200.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                is Resource.Error -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(Dimens.S20),
                        contentAlignment = Alignment.Center
                    ) {
                        BaseText(text = resource.message!!)
                    }
                }

                is Resource.Success -> {
                    val data = resource.data
                    if (data.events.data.isEmpty()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(Dimens.S20),
                            contentAlignment = Alignment.Center
                        ) {
                            BaseText(text = "Tidak ada data")
                        }
                    } else {
                        data.events.data.forEach { event ->
                            CardX(
                                event = event,
                                modifier = Modifier.clickable {
                                    navController.navigate(Route.EVENT_DETAIL + event.id)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
