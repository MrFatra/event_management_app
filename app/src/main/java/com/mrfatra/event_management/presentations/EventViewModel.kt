package com.mrfatra.event_management.presentations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.mrfatra.event_management.models.event.EventListResponse
import com.mrfatra.event_management.repositories.EventRepository
import com.mrfatra.event_management.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.mrfatra.event_management.utils.EventFilter

class EventViewModel(
    private val repository: EventRepository
) : ViewModel() {

    private val _state =
        MutableStateFlow<Resource<EventListResponse>>(Resource.Idle)
    private val _filteredState =
        MutableStateFlow<Resource<EventListResponse>>(Resource.Idle)


    val state: StateFlow<Resource<EventListResponse>> = _state

    val filteredState: StateFlow<Resource<EventListResponse>> = _filteredState

//    init {
//        loadEvents()
//    }

    fun loadEvents() {
        viewModelScope.launch {
            try {
                _state.value = Resource.Loading
                val result = repository.getEvents()
                _state.value = result
            } catch (e: Exception) {
                _state.value = Resource.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun loadEventsByQuery(eventType: EventFilter) {
        viewModelScope.launch {
            try {
                _filteredState.value = Resource.Loading
                val result = repository.getEventsByQuery(eventType)
                _filteredState.value = result
            } catch (e: Exception) {
                _filteredState.value = Resource.Error(e.message ?: "Unknown Error")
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
                val application = checkNotNull(extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY])
                val repository = EventRepository(application.applicationContext)
                return EventViewModel(repository) as T
            }
        }
    }
}
