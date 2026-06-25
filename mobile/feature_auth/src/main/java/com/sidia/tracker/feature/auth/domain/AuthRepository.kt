package com.sidia.tracker.feature.auth.domain

import com.sidia.tracker.core.utils.Result

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
}
