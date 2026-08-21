package ci.nsu.mobile.main.ui.auth.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import ci.nsu.mobile.main.data.model.GroupDto
import ci.nsu.mobile.main.data.model.PersonDto
import ci.nsu.mobile.main.data.model.RegisterRequest
import ci.nsu.mobile.main.data.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class RegisterUiState(
    val firstName: String = "",
    val lastName: String = "",
    val middleName: String = "",
    val birthDate: String = "",
    val gender: String = "",
    val groupId: Int? = null,
    val login: String = "",
    val password: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val roleId: Int? = null,
    val errorMessage: String? = null,
    val isSuccess: Boolean = false,
    val isLoading: Boolean = false,
    val groups: List<GroupDto> = emptyList()
)

class RegisterViewModel(private val authRepository: AuthRepository): ViewModel() {
    private val _uiState = MutableStateFlow(RegisterUiState())
    val uiState : StateFlow<RegisterUiState> = _uiState.asStateFlow()

    init {
        loadGroups()
    }

    fun updateField(field: String, value: String){
        _uiState.value = when(field){
            "firstName" -> _uiState.value.copy(firstName = value)
            "lastName" -> _uiState.value.copy(lastName = value)
            "middleName" -> _uiState.value.copy(middleName = value)
            "birthDate" -> _uiState.value.copy(birthDate = value)
            "gender" -> _uiState.value.copy(gender = value)
            "login" -> _uiState.value.copy(login = value)
            "password" -> _uiState.value.copy(password = value)
            "email" -> _uiState.value.copy(email = value)
            "phoneNumber" -> _uiState.value.copy(phoneNumber = value)
            else -> _uiState.value
        }
    }

    fun selectGroup(groupId: Int){
        _uiState.value = _uiState.value.copy(groupId=groupId)
    }

    fun loadGroups(){
        _uiState.value = _uiState.value.copy(isLoading = true)
        val result = authRepository.getGroups()
        _uiState.value = _uiState.value.copy(isLoading = false)
        result.onSuccess { groups ->
            _uiState.value = _uiState.value.copy(groups = groups)
        }.onFailure { error ->
            _uiState.value = _uiState.value.copy(errorMessage = error.message)
        }
    }


    private fun validateFields(state: RegisterUiState): String?{
        return when{
            state.firstName.isBlank() -> "Введите имя"
            state.lastName.isBlank() -> "Введите фамилию"
            state.birthDate.isBlank() -> "Введите дату рождения"

            else -> null
        }
    }

    fun register(){
        val currentState = _uiState.value

        val validationError = validateFields(currentState)
        if(validationError != null){
            _uiState.value = currentState.copy(errorMessage = validationError)
            return
        }


        viewModelScope.launch {

            val person = PersonDto(
                firstName = currentState.firstName,
                lastName = currentState.lastName,
                middleName = currentState.middleName,
                birthDate = currentState.birthDate,
                gender = currentState.gender,
                groupId = currentState.groupId!!
            )


            val request = RegisterRequest(
                login = currentState.login,
                password = currentState.password,
                email = currentState.email,
                phoneNumber = currentState.phoneNumber,
                person = person
            )

            val result = authRepository.register(request)

            result.onSuccess {
                _uiState.value = _uiState.value.copy(isSuccess = true)
            }.onFailure { error ->
                _uiState.value = _uiState.value.copy(errorMessage = error.message)
            }
        }
    }

}