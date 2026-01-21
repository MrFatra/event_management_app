package com.mrfatra.event_management.networks

import com.mrfatra.event_management.models.BaseResponse
import com.mrfatra.event_management.models.Paginated
import com.mrfatra.event_management.models.User
import com.mrfatra.event_management.models.event.Event
import com.mrfatra.event_management.models.event.EventListResponse
import com.mrfatra.event_management.models.login.LoginRequest
import com.mrfatra.event_management.models.login.LoginResponse
import com.mrfatra.event_management.models.payment.PaymentRequest
import com.mrfatra.event_management.models.payment.PaymentResponse
import com.mrfatra.event_management.models.rating.EventRatingRequest
import com.mrfatra.event_management.models.rating.EventRatingResponse
import com.mrfatra.event_management.models.register.RegisterRequest
import com.mrfatra.event_management.models.register.RegisterResponse
import com.mrfatra.event_management.models.registration.CountRegistrationResponse
import com.mrfatra.event_management.models.registration.Registration
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("events")
    suspend fun getEvents(
        @Query("cursor") cursor: String? = null
    ): Response<BaseResponse<EventListResponse>>

    @GET("registrations/counts")
    suspend fun countRegistrations(): Response<BaseResponse<CountRegistrationResponse>>

    @GET("events/{id}")
    suspend fun getEventById(
        @Path("id") eventId: String
    ): Response<BaseResponse<Event>>

    @POST("events/{id}/register")
    suspend fun registerEvent(
        @Path("id") eventId: String
    ): Response<BaseResponse<Event>>

    @POST("payments")
    suspend fun payment(
        @Body request: PaymentRequest
    ): Response<BaseResponse<PaymentResponse>>

    @POST("events/{id}/unregister")
    suspend fun unregisterEvent(
        @Path("id") eventId: String
    ): Response<BaseResponse<Event>>

    @POST("events/{id}/rate")
    suspend fun rateEvent(
        @Path("id") eventId: String, @Body request: EventRatingRequest
    ): Response<BaseResponse<EventRatingResponse>>

    @GET("events")
    suspend fun getEventsByQuery(
        @Query("event_type") eventType: String,
        @Query("cursor") cursor: String? = null
    ): Response<BaseResponse<EventListResponse>>

    @GET("registrations")
    suspend fun getRegistrationsByQuery(
        @Query("status") status: String,
        @Query("cursor") cursor: String? = null
    ): Response<BaseResponse<Paginated<Registration>>>

    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<BaseResponse<LoginResponse>>

    @POST("auth/register")
    suspend fun register(@Body request: RegisterRequest): Response<BaseResponse<RegisterResponse>>

    @POST("auth/logout")
    suspend fun logout(): Response<BaseResponse<User>>
}
