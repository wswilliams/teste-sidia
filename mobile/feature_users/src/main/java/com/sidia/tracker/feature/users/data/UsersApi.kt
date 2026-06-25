package com.sidia.tracker.feature.users.data

import retrofit2.http.GET

interface UsersApi {
    @GET("users")
    suspend fun getUsers(): List<UserDto>
}

data class UserDto(
    val id: String,
    val name: String,
    val email: String
)
