package com.mrfatra.event_management.presentations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.mrfatra.event_management.models.event.Event
import com.mrfatra.event_management.models.event.EventListResponse
import com.mrfatra.event_management.repositories.EventRepository
import com.mrfatra.event_management.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.mrfatra.event_management.utils.EventFilter
import kotlinx.coroutines.flow.asStateFlow

class EventViewModel(
    private val repository: EventRepository
) : ViewModel() {

    private val _state =
        MutableStateFlow<Resource<EventListResponse>>(Resource.Idle)
    private val _filteredState =
        MutableStateFlow<Resource<EventListResponse>>(Resource.Idle)

    private val _event =
        MutableStateFlow<Resource<Event>>(Resource.Idle)

    val event = _event.asStateFlow()

    private val _registerEvent =
        MutableStateFlow<Resource<Event>>(Resource.Idle)

    val registerEvent = _registerEvent.asStateFlow()

    private val _unregisterEvent =
        MutableStateFlow<Resource<Event>>(Resource.Idle)

    val unregisterEvent = _unregisterEvent.asStateFlow()

    val state: StateFlow<Resource<EventListResponse>> = _state

    val filteredState: StateFlow<Resource<EventListResponse>> = _filteredState

    private var nextCursor: String? = null
    var isLoadingMore = false


//    init {
//        loadEvents()
//    }

    fun loadEvents(cursor: String? = null) {
        viewModelScope.launch {
            try {
                _state.value = Resource.Loading
                val result = repository.getEvents(cursor)
                _state.value = result
            } catch (e: Exception) {
                _state.value = Resource.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun loadEventsByQuery(eventType: EventFilter, reset: Boolean = false) {
        if (isLoadingMore) return

        viewModelScope.launch {
            try {
                if (reset) {
                    _filteredState.value = Resource.Loading
                    nextCursor = null
                } else {
                    isLoadingMore = true
                }

                val result = repository.getEventsByQuery(eventType, cursor = nextCursor)

                if (result is Resource.Success) {
                    val newData = result.data.events.data

                    // Update cursor untuk halaman berikutnya
                    nextCursor = result.data.events.next_cursor

                    _filteredState.value = if (!reset && _filteredState.value is Resource.Success) {
                        val oldData = (_filteredState.value as Resource.Success).data
                        Resource.Success(
                            oldData.copy(
                                events = oldData.events.copy(
                                    data = oldData.events.data + newData,
                                    next_cursor = nextCursor
                                )
                            )
                        )
                    } else {
                        result
                    }
                } else {
                    _filteredState.value = result
                }
            } catch (e: Exception) {
                _filteredState.value = Resource.Error(e.message ?: "Unknown Error")
            } finally {
                isLoadingMore = false
            }
        }
    }

    fun loadNextPage(eventType: EventFilter) {
        if (nextCursor != null && !isLoadingMore) {
            loadEventsByQuery(eventType, reset = false)
        }
    }

    fun loadEventById(eventId: String) {
        viewModelScope.launch {
            try {
                _event.value = Resource.Loading
                val result = repository.getEventById(eventId)
                _event.value = result
            } catch (e: Exception) {
                _event.value = Resource.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun registerToEvent(eventId: String) {
        viewModelScope.launch {
            try {
                _registerEvent.value = Resource.Loading
                val result = repository.registerEvent(eventId)
                _registerEvent.value = result
            } catch (e: Exception) {
                _registerEvent.value = Resource.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun unregisterToEvent(eventId: String) {
        viewModelScope.launch {
            try {
                _unregisterEvent.value = Resource.Loading
                val result = repository.unregisterEvent(eventId)
                _unregisterEvent.value = result
            } catch (e: Exception) {
                _unregisterEvent.value = Resource.Error(e.message ?: "Unknown Error")
            }
        }
    }

    companion object {
        val Factory: ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(
                modelClass: Class<T>,
                extras: CreationExtras
            ): T {
                val application =
                    checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])
                val repository = EventRepository(application.applicationContext)
                return EventViewModel(repository) as T
            }
        }
    }
}
