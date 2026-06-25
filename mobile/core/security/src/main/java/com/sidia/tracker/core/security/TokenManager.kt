package com.sidia.tracker.core.security

class TokenManager(private val secureStorage: SecureStorage) {
    fun saveToken(token: String) {
        secureStorage.saveString(KEY_ACCESS_TOKEN, token)
    }

    fun getToken(): String? = secureStorage.getString(KEY_ACCESS_TOKEN)

    fun clearToken() {
        secureStorage.remove(KEY_ACCESS_TOKEN)
    }

    companion object {
        private const val KEY_ACCESS_TOKEN = "access_token"
    }
}
