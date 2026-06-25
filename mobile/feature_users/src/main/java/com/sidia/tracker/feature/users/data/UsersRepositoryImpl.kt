package com.sidia.tracker.feature.users.data

import com.sidia.tracker.core.utils.Result
import com.sidia.tracker.core.utils.runSafely
import com.sidia.tracker.feature.users.domain.User
import com.sidia.tracker.feature.users.domain.UsersRepository

class UsersRepositoryImpl(private val api: UsersApi) : UsersRepository {
    override suspend fun getUsers(): Result<List<User>> = runSafely {
        api.getUsers().map { it.toDomain() }
    }
}

private fun UserDto.toDomain() = User(
    id = id,
    name = name,
    email = email
)
