package ci.nsu.mobile.main.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DepositStep1ViewModel : ViewModel() {
    private val _initialAmount = MutableStateFlow("")
    val initialAmount: StateFlow<String> = _initialAmount

    private val _periodMonths = MutableStateFlow("")
    val periodMonths: StateFlow<String> = _periodMonths

    private val _isValid = MutableStateFlow(false)
    val isValid: StateFlow<Boolean> = _isValid

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun updateInitialAmount(value: String) {
        _initialAmount.value = value
        validateInputs()
    }

    fun updatePeriodMonths(value: String) {
        _periodMonths.value = value
        validateInputs()
    }

    private fun validateInputs() {
        val initial = _initialAmount.value.toDoubleOrNull()
        val period = _periodMonths.value.toIntOrNull()

        if (initial == null || initial <= 0) {
            _errorMessage.value = "Стартовый взнос должен быть положительным числом"
            _isValid.value = false
            return
        }

        if (period == null || period <= 0) {
            _errorMessage.value = "Срок должен быть положительным целым числом"
            _isValid.value = false
            return
        }

        _errorMessage.value = null
        _isValid.value = true
    }
}