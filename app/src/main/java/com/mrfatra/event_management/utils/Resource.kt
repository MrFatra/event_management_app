package com.mrfatra.event_management.utils

sealed class Resource<out T> {

    data class Success<T>(
        val data: T
    ) : Resource<T>()

    data class Error(
        val message: String?,
        val errors: Map<String, List<String>>? = null,
        val reason: String? = null
    ) : Resource<Nothing>()

    object Loading : Resource<Nothing>()

    object Idle : Resource<Nothing>()
}
