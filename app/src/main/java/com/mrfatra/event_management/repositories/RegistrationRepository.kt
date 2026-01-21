package com.mrfatra.event_management.repositories

import android.content.Context
import com.mrfatra.event_management.models.Paginated
import com.mrfatra.event_management.models.registration.CountRegistrationResponse
import com.mrfatra.event_management.models.registration.Registration
import com.mrfatra.event_management.networks.RetrofitClient
import com.mrfatra.event_management.utils.Resource

class RegistrationRepository(context: Context) {

    private val apiService = RetrofitClient(context).apiService

    suspend fun getRegistrationsByQuery(
        status: String,
        cursor: String? = null
    ): Resource<Paginated<Registration>> {
        return try {
            val response = apiService.getRegistrationsByQuery(status, cursor)

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success) {
                    Resource.Success(body.data)
                } else {
                    Resource.Error(body?.message ?: "Something went wrong")
                }
            } else {
                Resource.Error(response.message())
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Something went wrong")
        }
    }

    suspend fun countRegistratins(): Resource<CountRegistrationResponse> {
        return try {
            val response = apiService.countRegistrations()

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success) {
                    Resource.Success(body.data)
                } else {
                    Resource.Error(body?.message ?: "Something went wrong")
                }
            } else {
                Resource.Error(response.message())
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Something went wrong")
        }
    }
}
