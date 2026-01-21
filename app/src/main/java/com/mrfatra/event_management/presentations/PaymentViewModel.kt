package com.mrfatra.event_management.presentations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.mrfatra.event_management.models.payment.PaymentResponse
import com.mrfatra.event_management.repositories.PaymentRepository
import com.mrfatra.event_management.repositories.RatingRepository
import com.mrfatra.event_management.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PaymentViewModel(
    private val repository: PaymentRepository
) : ViewModel() {

    private val _paymentState =
        MutableStateFlow<Resource<PaymentResponse>>(Resource.Idle)

    val paymentState: StateFlow<Resource<PaymentResponse>> = _paymentState.asStateFlow()

    fun getPaymentToken(registrationId: String) {
        viewModelScope.launch {
            try {
                _paymentState.value = Resource.Loading
                val result = repository.getPaymentToken(registrationId)
                _paymentState.value = result
            } catch (e: Exception) {
                _paymentState.value = Resource.Error(e.message ?: "Unknown Error")
            }
        }
    }

    fun resetPaymentState() {
        _paymentState.value = Resource.Idle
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
                val repository = PaymentRepository(application.applicationContext)
                return PaymentViewModel(repository) as T
            }
        }
    }
}