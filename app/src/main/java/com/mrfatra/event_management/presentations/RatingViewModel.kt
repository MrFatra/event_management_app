package com.mrfatra.event_management.presentations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.mrfatra.event_management.models.rating.EventRatingRequest
import com.mrfatra.event_management.models.rating.EventRatingResponse
import com.mrfatra.event_management.repositories.EventRepository
import com.mrfatra.event_management.repositories.RatingRepository
import com.mrfatra.event_management.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RatingViewModel(
    private val repository: RatingRepository
) : ViewModel() {
    private val _rating =
        MutableStateFlow<Resource<EventRatingResponse>>(Resource.Idle)

    val rating = _rating.asStateFlow()

    fun rateEvent(eventId: String, rating: EventRatingRequest) {
        viewModelScope.launch {
            try {
                _rating.value = Resource.Loading
                val result = repository.ratingEvent(eventId, rating)
                _rating.value = result
            } catch (e: Exception) {
                _rating.value = Resource.Error(e.message ?: "Unknown Error")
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
                val repository = RatingRepository(application.applicationContext)
                return RatingViewModel(repository) as T
            }
        }
    }
}