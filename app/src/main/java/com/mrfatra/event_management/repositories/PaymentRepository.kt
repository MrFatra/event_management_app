package com.mrfatra.event_management.repositories

import android.content.Context
import android.util.Log
import com.mrfatra.event_management.models.payment.PaymentRequest
import com.mrfatra.event_management.models.payment.PaymentResponse
import com.mrfatra.event_management.networks.RetrofitClient
import com.mrfatra.event_management.utils.Resource

private const val TAG = "PaymentRepository"

class PaymentRepository(context: Context) {
    private val apiService = RetrofitClient(context).apiService

    suspend fun getPaymentToken(registrationId: String): Resource<PaymentResponse> {
        Log.d(TAG, "getPaymentToken called with registrationId: $registrationId")

        return try {
            Log.d(TAG, "Calling payment API...")
            val response = apiService.payment(PaymentRequest(registrationId))

            Log.d(TAG, "API response received. isSuccessful=${response.isSuccessful}")

            if (response.isSuccessful) {
                val body = response.body()
                Log.d(TAG, "Response body: $body")

                if (body != null && body.success) {
                    Log.d(TAG, "Payment token success")
                    Resource.Success(body.data)
                } else {
                    val errorMessage = body?.message ?: "Something went wrong"
                    Log.e(TAG, "Payment token failed: $errorMessage")
                    Resource.Error(errorMessage)
                }
            } else {
                Log.e(
                    TAG,
                    "API error. Code=${response.code()}, Message=${response.message()}"
                )
                Resource.Error(response.message())
            }
        } catch (e: Exception) {
            Log.e(TAG, "Exception while getting payment token", e)
            Resource.Error(e.message ?: "Something went wrong")
        }
    }

}