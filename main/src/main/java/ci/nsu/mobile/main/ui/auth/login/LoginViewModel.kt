package ci.nsu.mobile.main.ui.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ci.nsu.mobile.main.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LoginUiState(
    val login: String = "",
    val password: String = "",
    val errorMessage: String? = null,
    val isSuccess: Boolean = false
)

class LoginViewModel(private val authRepository: AuthRepository): ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState : StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun updateLogin(login: String){
        _uiState.value = _uiState.value.copy(login = login, errorMessage = null)
    }

    fun updatePassword(password: String){
        _uiState.value = _uiState.value.copy(password = password, errorMessage = null)
    }

    fun login(){
        val currentState = _uiState.value
        if (currentState.login.isBlank() || currentState.password.isBlank()){
            _uiState.value = currentState.copy(
                errorMessage = "Заполните все поля"
            )
            return
        }
        _uiState.value = currentState.copy(errorMessage = null)


        viewModelScope.launch {
            val result = authRepository.login(currentState.login,currentState.password)

            result.onSuccess {
                _uiState.value = _uiState.value.copy(isSuccess = true)
            }.onFailure { error ->
                _uiState.value = _uiState.value.copy(errorMessage = error.message)
            }
        }
    }

}