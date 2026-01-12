package com.mrfatra.event_management.presentations

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.mrfatra.event_management.models.login.LoginRequest
import com.mrfatra.event_management.models.login.LoginResponse
import com.mrfatra.event_management.models.register.RegisterRequest
import com.mrfatra.event_management.models.register.RegisterResponse
import com.mrfatra.event_management.repositories.AuthRepository
import com.mrfatra.event_management.utils.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState =
        MutableStateFlow<Resource<LoginResponse>>(Resource.Idle)

    val loginState: StateFlow<Resource<LoginResponse>> = _loginState.asStateFlow()

    private val _registerState =
        MutableStateFlow<Resource<RegisterResponse>>(Resource.Idle)

    val registerState: StateFlow<Resource<RegisterResponse>> = _registerState.asStateFlow()

    val _logoutState = MutableStateFlow<Resource<String?>>(Resource.Idle)

    val logoutState: StateFlow<Resource<String?>> = _logoutState.asStateFlow()

    fun login(data: LoginRequest) {
        viewModelScope.launch {
            _loginState.value = Resource.Loading
            val result = authRepository.login(data)
            _loginState.value = result
        }
    }

    fun register(data: RegisterRequest) {
        viewModelScope.launch {
            _registerState.value = Resource.Loading
            val result = authRepository.register(data)
            _registerState.value = result
        }
    }

    fun logout() {
        viewModelScope.launch {
            _logoutState.value = Resource.Loading
            val result = authRepository.logout()
            _logoutState.value = result
        }
    }

    fun resetLogoutState() {
        _logoutState.value = Resource.Idle
    }

    fun resetAllState() {
        _loginState.value = Resource.Idle
        _registerState.value = Resource.Idle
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
                val repository = AuthRepository(application.applicationContext)
                return AuthViewModel(repository) as T
            }
        }
    }
}
