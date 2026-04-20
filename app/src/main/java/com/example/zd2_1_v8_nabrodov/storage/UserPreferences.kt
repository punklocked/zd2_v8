package com.example.zd2_1_v8_nabrodov.storage

import android.content.Context
import com.google.gson.Gson

class UserPreferences(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveUser(userProfile: UserProfile) {
        prefs.edit().putString(KEY_USER_JSON, gson.toJson(userProfile)).apply()
    }

    fun getUser(): UserProfile {
        val json = prefs.getString(KEY_USER_JSON, null) ?: return UserProfile()
        return gson.fromJson(json, UserProfile::class.java)
    }

    companion object {
        private const val PREFS_NAME = "food_watch_preferences"
        private const val KEY_USER_JSON = "user_json"
    }
}
