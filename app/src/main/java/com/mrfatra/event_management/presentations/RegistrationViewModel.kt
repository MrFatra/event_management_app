package com.mrfatra.event_management.presentations

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.mrfatra.event_management.models.Paginated
import com.mrfatra.event_management.models.registration.CountRegistrationResponse
import com.mrfatra.event_management.models.registration.Registration
import com.mrfatra.event_management.repositories.RegistrationRepository
import com.mrfatra.event_management.utils.Resource
import com.mrfatra.event_management.utils.RegistrationFilter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RegistrationViewModel(
    private val repository: RegistrationRepository
) : ViewModel() {

    private val _state =
        MutableStateFlow<Resource<Paginated<Registration>>>(Resource.Idle)
    val state: StateFlow<Resource<Paginated<Registration>>> = _state.asStateFlow()

    private val _registrationsList = MutableStateFlow<List<Registration>>(emptyList())
    val registrationsList: StateFlow<List<Registration>> = _registrationsList.asStateFlow()

    private var nextCursor: String? = null

    private val _isLoadingMore = MutableStateFlow(false)
    val isLoadingMore: StateFlow<Boolean> = _isLoadingMore.asStateFlow()

    private val _counts = MutableStateFlow<Resource<CountRegistrationResponse>>(Resource.Idle)

    val counts: StateFlow<Resource<CountRegistrationResponse>> = _counts

    fun loadRegistrations(filter: RegistrationFilter, isRefresh: Boolean = true) {
        if (isRefresh) {
            nextCursor = null
            _registrationsList.value = emptyList()
        }

        if (!isRefresh && nextCursor == null) return
        if (_isLoadingMore.value) return

        viewModelScope.launch {
            try {
                if (isRefresh) {
                    _state.value = Resource.Loading
                } else {
                    _isLoadingMore.value = true
                }

                // Jika filter.apiValue null (untuk status ALL), kita bisa sesuaikan logic API atau kirim string kosong
                // Berdasarkan ApiService: status adalah @Query("status") status: String
                val statusValue = filter.apiValue ?: ""
                val result = repository.getRegistrationsByQuery(statusValue, nextCursor)

                if (result is Resource.Success) {
                    val paginated = result.data
                    _registrationsList.value =
                        if (isRefresh) paginated.data else _registrationsList.value + paginated.data
                    nextCursor = extractCursor(paginated.next_cursor)
                    _state.value = result
                } else if (result is Resource.Error) {
                    _state.value = result
                }
            } catch (e: Exception) {
                _state.value = Resource.Error(e.message ?: "Unknown Error")
            } finally {
                _isLoadingMore.value = false
            }
        }
    }

    private fun extractCursor(url: String?): String? {
        if (url == null) return null
        return try {
            Uri.parse(url).getQueryParameter("cursor")
        } catch (e: Exception) {
            null
        }
    }

    fun countRegistrations() {
        viewModelScope.launch {
            try {
                val result = repository.countRegistratins()

                if (result is Resource.Success) {
                    _counts.value = result
                } else if (result is Resource.Error) {
                    _counts.value = result
                }
            } catch (e: Exception) {
                _counts.value = Resource.Error(e.message ?: "Unknown Error")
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
                val repository = RegistrationRepository(application.applicationContext)
                return RegistrationViewModel(repository) as T
            }
        }
    }
}
