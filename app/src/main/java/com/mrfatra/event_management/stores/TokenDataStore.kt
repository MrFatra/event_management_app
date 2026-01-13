package com.mrfatra.event_management.stores

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.google.gson.Gson
import com.mrfatra.event_management.models.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("auth_prefs")

class TokenDataStore(private val context: Context) {

    private val gson = Gson()

    companion object {
        private val TOKEN_KEY = stringPreferencesKey("access_token")
        private val USER_DATA_KEY = stringPreferencesKey("user_data")
    }

    val token: Flow<String?> = context.dataStore.data.map { preferences ->
        preferences[TOKEN_KEY]
    }

    val userData: Flow<User?> = context.dataStore.data.map { preferences ->
        preferences[USER_DATA_KEY].let { json ->
            gson.fromJson(json, User::class.java)
        }
    }

    suspend fun saveUserData(user: User) {
        context.dataStore.edit { preferences ->
            val json = gson.toJson(user)
            preferences[USER_DATA_KEY] = json
        }
    }

    suspend fun clearUserData() {
        context.dataStore.edit { preferences ->
            preferences.remove(USER_DATA_KEY)
        }
    }

    suspend fun saveToken(token: String) {
        context.dataStore.edit { preferences ->
            preferences[TOKEN_KEY] = token
        }
    }

    suspend fun clearToken() {
        context.dataStore.edit { preferences ->
            preferences.remove(TOKEN_KEY)
        }
    }
}