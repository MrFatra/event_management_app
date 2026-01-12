package com.mrfatra.event_management.networks

import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val tokenProvider: () -> String?
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()
        val token = runBlocking { tokenProvider() }

        val request = requestBuilder.apply {
            token?.let {
                addHeader("Authorization", "Bearer $it")
            }
        }

        return chain.proceed(request.build())
    }
}
