package com.sidia.tracker.feature.users.domain

import com.sidia.tracker.core.utils.Result

interface UsersRepository {
    suspend fun getUsers(): Result<List<User>>
}
