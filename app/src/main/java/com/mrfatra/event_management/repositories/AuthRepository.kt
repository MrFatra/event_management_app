package com.mrfatra.event_management.repositories

import android.content.Context
import android.util.Log
import com.mrfatra.event_management.models.login.LoginRequest
import com.mrfatra.event_management.models.login.LoginResponse
import com.mrfatra.event_management.networks.RetrofitClient
import com.mrfatra.event_management.stores.TokenDataStore
import com.mrfatra.event_management.utils.Resource
import com.google.gson.Gson
import com.mrfatra.event_management.models.BaseErrorResponse
import com.mrfatra.event_management.models.register.RegisterRequest
import com.mrfatra.event_management.models.register.RegisterResponse

class AuthRepository(context: Context) {

    private val apiService = RetrofitClient(context).apiService
    private val tokenDataStore = TokenDataStore(context)

    suspend fun login(data: LoginRequest): Resource<LoginResponse> {
        return try {
            val response = apiService.login(data)

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success) {
                    tokenDataStore.saveToken(body.data.token)
                    tokenDataStore.saveUserData(body.data.user)
                    Log.e("LoginRepository", "Data: ${body.data}")
                    Resource.Success(body.data)
                } else {
                    Resource.Error(message = body?.message ?: "Something went wrong")
                }
            } else {
                val body = response.errorBody()
                val apiError = try {
                    Gson().fromJson(body?.string(), BaseErrorResponse::class.java)
                } catch (e: Exception) {
                    null
                }
                Resource.Error(
                    message = apiError?.message ?: "Something went wrong",
                    errors = apiError?.errors ?: mapOf()
                )
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Something went wrong")
        }
    }

    suspend fun register(data: RegisterRequest): Resource<RegisterResponse> {
        return try {
            val response = apiService.register(data)

            if (response.isSuccessful) {
                val body = response.body()

                if (body != null && body.success) {
                    Log.e("RegisterRepository", "Data: ${body.data}")
                    Resource.Success(body.data)
                } else {
                    Resource.Error(message = body?.message ?: "Something went wrong")
                }
            } else {
                val body = response.errorBody()
                val apiError = try {
                    Gson().fromJson(body?.string(), BaseErrorResponse::class.java)
                } catch (e: Exception) {
                    null
                }
                Resource.Error(
                    message = apiError?.message ?: "Something went wrong",
                    errors = apiError?.errors ?: mapOf()
                )
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Something went wrong")
        }
    }

    suspend fun logout(): Resource<String?> {
        return try {
            val response = apiService.logout()

            val body = response.body()

            if (response.isSuccessful) {
                tokenDataStore.clearToken()
                tokenDataStore.clearUserData()
                Resource.Success(body?.message)
            } else {
                Resource.Error(
                    message = body?.message ?: "Something went wrong",
                )
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Something went wrong")
        }
    }
}