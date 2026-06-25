package com.sidia.tracker.feature.users.domain

class GetUsersUseCase(private val repository: UsersRepository) {
    suspend operator fun invoke() = repository.getUsers()
}
