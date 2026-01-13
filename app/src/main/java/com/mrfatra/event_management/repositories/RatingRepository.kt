package com.mrfatra.event_management.repositories

import android.content.Context
import com.mrfatra.event_management.models.rating.EventRatingRequest
import com.mrfatra.event_management.models.rating.EventRatingResponse
import com.mrfatra.event_management.networks.RetrofitClient
import com.mrfatra.event_management.utils.Resource

class RatingRepository(context: Context) {
    private val apiService = RetrofitClient(context).apiService

    suspend fun ratingEvent(eventId: String, rating: EventRatingRequest): Resource<EventRatingResponse> {
        return try {
            val response = apiService.rateEvent(eventId, rating)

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