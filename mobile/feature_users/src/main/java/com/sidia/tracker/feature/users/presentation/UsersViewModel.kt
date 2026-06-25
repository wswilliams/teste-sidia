package com.sidia.tracker.feature.users.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sidia.tracker.core.utils.Result
import com.sidia.tracker.feature.users.domain.GetUsersUseCase
import com.sidia.tracker.feature.users.domain.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class UsersUiState(
    val users: List<User> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null
)

class UsersViewModel(private val getUsersUseCase: GetUsersUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(UsersUiState())
    val uiState: StateFlow<UsersUiState> = _uiState.asStateFlow()

    init {
        loadUsers()
    }

    fun loadUsers() {
        viewModelScope.launch {
            _uiState.update { it.copy(loading = true, error = null) }
            when (val result = getUsersUseCase()) {
                is Result.Success -> _uiState.update { it.copy(loading = false, users = result.data) }
                is Result.Error -> _uiState.update {
                    it.copy(loading = false, error = result.exception.message ?: "Falha ao buscar usuários")
                }
                Result.Loading -> Unit
            }
        }
    }
}
