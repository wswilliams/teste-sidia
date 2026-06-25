package com.sidia.tracker.core.security

import android.content.Context

class SecureStorage(context: Context) {
    private val preferences = context.getSharedPreferences("secure_storage", Context.MODE_PRIVATE)

    fun saveString(key: String, value: String) {
        preferences.edit().putString(key, value).apply()
    }

    fun getString(key: String): String? = preferences.getString(key, null)

    fun remove(key: String) {
        preferences.edit().remove(key).apply()
    }
}
