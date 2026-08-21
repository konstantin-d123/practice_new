package ci.nsu.mobile.main.ui.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ci.nsu.mobile.main.data.model.UserDto
import ci.nsu.mobile.main.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MainUiState(
    val users: List<UserDto> = emptyList(),
    val errorMessage: String? = null,
    val isLoading: Boolean = false
)

class MainViewModel( val authRepository: AuthRepository): ViewModel() {
    private val _uiState = MutableStateFlow(MainUiState())
    val uiState : StateFlow<MainUiState> = _uiState.asStateFlow()


    fun loadUsers(){
        _uiState.value = _uiState.value.copy(isLoading = true)
        val result = authRepository.getUsers()
        _uiState.value = _uiState.value.copy(isLoading = false)
        result.onSuccess { users ->
            _uiState.value = _uiState.value.copy(users = users)
        }.onFailure { error ->
            _uiState.value = _uiState.value.copy(errorMessage = error.message)
        }
    }

    fun logout(authRepository: AuthRepository){
        authRepository.logout()
    }
}