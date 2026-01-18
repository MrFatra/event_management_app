package com.mrfatra.event_management.repositories

import android.content.Context
import com.mrfatra.event_management.models.event.Event
import com.mrfatra.event_management.models.event.EventListResponse
import com.mrfatra.event_management.networks.RetrofitClient
import com.mrfatra.event_management.utils.EventFilter
import com.mrfatra.event_management.utils.Resource

class EventRepository(context: Context) {

    private val apiService = RetrofitClient(context).apiService

    suspend fun getEvents(cursor: String? = null): Resource<EventListResponse> {
        return try {
            val response = apiService.getEvents(cursor)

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

    suspend fun getEventsByQuery(eventType: EventFilter, cursor: String? = null): Resource<EventListResponse> {
        return try {
            val response = apiService.getEventsByQuery(eventType.apiValue, cursor)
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

    suspend fun getEventById(eventId: String): Resource<Event> {
        return try {
            val response = apiService.getEventById(eventId)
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

    suspend fun registerEvent(eventId: String): Resource<Event> {
        return try {
            val response = apiService.registerEvent(eventId)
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

    suspend fun unregisterEvent(eventId: String): Resource<Event> {
        return try {
            val response = apiService.unregisterEvent(eventId)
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