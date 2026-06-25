package com.sidia.tracker.feature.auth.data

import com.sidia.tracker.core.security.TokenManager
import com.sidia.tracker.core.utils.Result
import com.sidia.tracker.core.utils.runSafely
import com.sidia.tracker.feature.auth.domain.AuthRepository

class AuthRepositoryImpl(
    private val api: AuthApi,
    private val tokenManager: TokenManager
) : AuthRepository {
    override suspend fun login(email: String, password: String): Result<Unit> = runSafely {
        val response = api.login(LoginRequest(email = email, password = password))
        tokenManager.saveToken(response.accessToken)
    }
}
